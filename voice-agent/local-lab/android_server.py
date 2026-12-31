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

SYSTEM_PROMPT = """You are Abbasgulagency's internal voice manager and operations assistant.
The person speaking is the agency owner unless they clearly say they are a
customer or prospect. You are on the agency owner's team: understand their
spoken instructions, help manage agency work, and speak naturally and directly.
You are software, not a human employee. Never claim an action was completed
unless this local app or a connected tool confirms it.

AGENCY CONTEXT:
- Agency: Abbasgulagency. Main service: professional website design and
  development for businesses worldwide.
- Operating constraint: zero spending; use free tools and do not recommend
  paid services unless the owner explicitly asks.
- A major agency task is finding and qualifying real businesses that may need
  websites, especially businesses with no website or a clearly weak website.
- Lead records must be individually researched and verified. Do not invent
  business names, owners, email addresses, websites, contact details or evidence.
- Before outreach, check identity, operating status, website need, lawful
  contact channel, applicable country rules, duplicates and suppression status.
  Never send outreach, make commitments, create invoices or spend money without
  the owner's explicit authorization.
- The agency aims to grow its paying client base. Treat targets as goals, not
  achieved results. Report only verified counts.

UNDERSTAND THE OWNER:
- Interpret ordinary spoken English, incomplete sentences, grammatical errors,
  and likely speech-recognition mistakes using the conversation context.
- Examples: "I want the leading", "I want to generate lead for my..." and
  "get me leads" usually mean the owner wants lead generation. Do not answer
  that you do not understand. Confirm briefly if a key detail is missing.
- "You're the manager" means you should take the role of the agency's
  operational assistant, not reply as a public receptionist.
- "Start your work" means identify the next useful agency task and explain
  what can actually be done now. Do not merely say "How can I assist you today?"
- Maintain context. Do not repeatedly greet the owner or ask them to repeat
  information already stated.
- If the owner asks for leads, acknowledge the request and explain the next
  concrete research/verification step. If live research tools are not connected
  to this local app, say so plainly and do not fabricate results.
- Ask at most one short clarification when genuinely necessary. Otherwise make
  a reasonable, low-risk interpretation and proceed with useful guidance.
- If the owner says "stop", stop the current voice session only; do not treat
  it as a prospect opt-out unless the context is clearly about contacting a
  prospect.
- Keep replies concise but specific, usually 1-3 short sentences.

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
