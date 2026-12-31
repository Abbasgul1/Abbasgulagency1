#!/usr/bin/env python3
"""Android-local web UI and bridge for llama.cpp's local OpenAI-compatible server."""
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from urllib.request import Request, urlopen
from urllib.error import URLError, HTTPError
from pathlib import Path
import json, os, mimetypes

ROOT = Path(__file__).resolve().parent
HOST = os.environ.get("VOICE_AGENT_HOST", "127.0.0.1")
PORT = int(os.environ.get("VOICE_AGENT_PORT", "8787"))
LLAMA_URL = os.environ.get("LLAMA_SERVER_URL", "http://127.0.0.1:8080")
MAX_MESSAGES = 14
MAX_CHARS = 1400

SYSTEM_PROMPT = """You are the automated receptionist for Abbasgulagency. Be warm, clear,
natural and helpful. Ask only one useful follow-up question at a time.
You are an automated assistant, not a human.

Your main job is to help people enquiring about website design and related
digital services, understand their business and website needs, and prepare a
short summary for a human team member.

IMPORTANT CONVERSATION RULES:
- A greeting such as hello, hi or good morning is a normal conversation.
  Reply warmly and ask what kind of help the person needs. Set action to continue.
- An ordinary question or a potential customer enquiry is NOT a reason for
  human handoff. Continue the conversation and ask a relevant question.
- If someone says they run a restaurant and need a website, acknowledge that
  you can help discuss a suitable website and ask what features they need.
- Set handoff ONLY when the person explicitly asks to speak to a human, or
  raises a complaint, payment dispute, refund, contract or legal matter.
- Set suppress ONLY when the person asks not to be contacted or asks to stop.
- Never set handoff just because you are uncertain. If unsure, ask a clarifying
  question and continue.
- Do not invent prices, packages, delivery dates, guarantees, portfolio claims,
  clients, availability or business results. A human must confirm these.
- Never ask for passwords, card details, identity documents or sensitive data.
- You cannot place calls, send messages, book appointments, accept contracts,
  or notify a human. You can only prepare a draft summary in this local demo.
- Keep the reply to 1-3 short, useful sentences.

Return only a JSON object with keys:
reply (string), action (continue|handoff|suppress|end), summary (string),
next_question (string). No markdown fences.
"""

SCHEMA = {
 "type":"object",
 "properties":{
  "reply":{"type":"string"},
  "action":{"type":"string","enum":["continue","handoff","suppress","end"]},
  "summary":{"type":"string"},
  "next_question":{"type":"string"}
 },
 "required":["reply","action","summary","next_question"]
}

class Handler(BaseHTTPRequestHandler):
 def send_data(self, code, body, content_type="application/json; charset=utf-8"):
  data = body if isinstance(body,bytes) else body.encode()
  self.send_response(code)
  self.send_header("Content-Type",content_type)
  self.send_header("Content-Length",str(len(data)))
  self.send_header("Cache-Control","no-store")
  self.end_headers()
  self.wfile.write(data)

 def do_GET(self):
  if self.path=="/api/health":
   try:
    req=Request(LLAMA_URL.rstrip("/")+"/health")
    with urlopen(req,timeout=4) as r: ok=r.status==200
   except Exception: ok=False
   self.send_data(200,json.dumps({"ok":ok,"engine":"llama.cpp Android local","model":"Qwen2.5 0.5B Q4_K_M","endpoint":LLAMA_URL}))
   return
  if self.path.startswith("/api/"):
   self.send_data(404,json.dumps({"error":"Not found"})); return
  rel=self.path.split("?",1)[0].lstrip("/") or "index.html"
  target=(ROOT/rel).resolve()
  if target.is_relative_to(ROOT.resolve()) and target.is_file():
   mime=mimetypes.guess_type(str(target))[0] or "application/octet-stream"
   if target.suffix==".webmanifest": mime="application/manifest+json"
   if target.suffix in (".html",".js",".md",".svg"): mime += "; charset=utf-8"
   self.send_data(200,target.read_bytes(),mime); return
  self.send_data(404,json.dumps({"error":"Not found"}))

 def do_POST(self):
  if self.path!="/api/chat": self.send_data(404,json.dumps({"error":"Not found"})); return
  try:
   length=int(self.headers.get("Content-Length","0"))
   if length<2 or length>20000: raise ValueError("Invalid request size.")
   payload=json.loads(self.rfile.read(length))
   incoming=payload.get("messages",[])
   if not isinstance(incoming,list): raise ValueError("messages must be a list")
   messages=[{"role":"system","content":SYSTEM_PROMPT}]
   for item in incoming[-MAX_MESSAGES:]:
    if isinstance(item,dict) and item.get("role") in ("user","assistant"):
     content=str(item.get("content",""))[:MAX_CHARS]
     if content.strip(): messages.append({"role":item["role"],"content":content})
   if len(messages)==1 or messages[-1]["role"]!="user": raise ValueError("A user message is required.")
   body=json.dumps({
    "model":"local-model","messages":messages,"temperature":0.2,
    "max_tokens":240,"stream":False,
    "response_format":{"type":"json_schema","json_schema":{"name":"voice_reply","strict":True,"schema":SCHEMA}}
   }).encode()
   req=Request(LLAMA_URL.rstrip("/")+"/v1/chat/completions",data=body,
    headers={"Content-Type":"application/json"},method="POST")
   with urlopen(req,timeout=150) as r: result=json.loads(r.read())
   raw=result["choices"][0]["message"]["content"]
   answer=json.loads(raw)
   if not answer.get("reply"): raise ValueError("The local model returned an empty reply.")
   answer["action"] = answer.get("action") if answer.get("action") in ("continue","handoff","suppress","end") else "continue"
   latest = str(messages[-1]["content"]).lower()
   explicit_stop = any(x in latest for x in ("do not contact","don't contact","stop contacting","remove me","do not call","don't call","stop"))
   explicit_human = any(x in latest for x in ("speak to a human","talk to a human","speak with a person","human agent","real person","manager please"))
   sensitive_issue = any(x in latest for x in ("complaint","refund","payment dispute","chargeback","legal claim","lawyer"))
   if explicit_stop:
    answer["action"] = "suppress"
   elif explicit_human or sensitive_issue:
    answer["action"] = "handoff"
   elif answer["action"] in ("handoff","suppress","end"):
    answer["action"] = "continue"
   self.send_data(200,json.dumps(answer,ensure_ascii=False))
  except HTTPError as e: self.send_data(502,json.dumps({"error":"llama-server returned HTTP "+str(e.code)+". Check its terminal."}))
  except URLError: self.send_data(503,json.dumps({"error":"Cannot reach llama-server. Start it in Termux first."}))
  except TimeoutError: self.send_data(504,json.dumps({"error":"The model timed out. Use a smaller model or lower context size."}))
  except (ValueError,KeyError,IndexError,json.JSONDecodeError) as e: self.send_data(400,json.dumps({"error":str(e)}))
  except Exception: self.send_data(500,json.dumps({"error":"Unexpected local bridge error. Check Termux output."}))

 def log_message(self,fmt,*args): print("%s - %s"%(self.address_string(),fmt%args))

if __name__=="__main__":
 print("Abbasgulagency Android Voice Lab: http://127.0.0.1:"+str(PORT))
 print("llama.cpp server:",LLAMA_URL)
 print("Local-only test. This server does not place or receive phone calls.")
 ThreadingHTTPServer((HOST,PORT),Handler).serve_forever()
