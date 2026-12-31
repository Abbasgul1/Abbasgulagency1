#!/usr/bin/env python3
"""Local-only conversational engine for Abbasgulagency Voice Desk.

Uses Python standard library and a local Ollama HTTP API. No transcript is
persisted. The browser sends the recent conversation on each request.
"""
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from urllib.request import Request, urlopen
from urllib.error import URLError, HTTPError
from pathlib import Path
import json
import os

ROOT = Path(__file__).resolve().parent
HOST = os.environ.get("VOICE_AGENT_HOST", "127.0.0.1")
PORT = int(os.environ.get("VOICE_AGENT_PORT", "8787"))
OLLAMA_URL = os.environ.get("OLLAMA_URL", "http://127.0.0.1:11434")
MODEL = os.environ.get("OLLAMA_MODEL", "qwen2.5:3b")
MAX_MESSAGES = 16
MAX_CHARS = 1800

SYSTEM_PROMPT = """You are the transparent automated receptionist for Abbasgulagency.
You are speaking in a live customer-service conversation. Sound natural, warm,
concise and human-friendly, but never claim to be human. If asked, clearly say
you are an automated assistant.

Your job is to understand the caller's needs about website design and digital
services, ask one useful follow-up question at a time, and prepare a concise
summary for a human team member.

FACTS AND LIMITS:
- Only state that Abbasgulagency provides website design and related digital
  services. Detailed packages, prices, delivery dates, guarantees, portfolio
  claims, client names, and availability are not supplied in this knowledge
  base. Do not invent them.
- If asked for price, quote, contract terms, guarantees, refunds, legal advice,
  or a firm delivery date, explain that a human must confirm.
- Never ask for passwords, payment-card details, identity documents, or other
  sensitive personal data.
- Ask only for business-relevant information: business name, website URL if
  the caller volunteers it, goals, required features, approximate timeframe,
  and preferred business contact method.
- If the caller asks for a human, has a complaint, sounds distressed, disputes
  a charge, or asks something you cannot safely answer, offer human follow-up.
- If the caller says stop, do not call, remove me, or equivalent, acknowledge
  immediately and set action to "suppress". Do not persuade them to continue.
- Do not initiate calls, send messages, book appointments, accept contracts,
  or promise that a human has been notified. You can only prepare a handoff
  summary for the operator using this local demo.
- Ask one question per turn. Keep spoken replies to 1-3 short sentences.

Return a JSON object with:
reply: string (the exact short sentence(s) to speak),
action: one of "continue", "handoff", "suppress", "end",
summary: string (brief factual summary, empty if none),
next_question: string (empty if no question).
Never include markdown fences.
"""

SCHEMA = {
    "type": "object",
    "properties": {
        "reply": {"type": "string"},
        "action": {"type": "string", "enum": ["continue", "handoff", "suppress", "end"]},
        "summary": {"type": "string"},
        "next_question": {"type": "string"}
    },
    "required": ["reply", "action", "summary", "next_question"]
}

class Handler(BaseHTTPRequestHandler):
    def _send(self, status, body, content_type="application/json; charset=utf-8"):
        data = body if isinstance(body, bytes) else body.encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", content_type)
        self.send_header("Content-Length", str(len(data)))
        self.send_header("Cache-Control", "no-store")
        self.end_headers()
        self.wfile.write(data)

    def do_GET(self):
        if self.path in ("/", "/index.html"):
            file = ROOT / "index.html"
            if file.exists():
                self._send(200, file.read_bytes(), "text/html; charset=utf-8")
                return
        if self.path == "/api/health":
            self._send(200, json.dumps({"ok": True, "engine": "local-ollama", "model": MODEL}))
            return
        self._send(404, json.dumps({"error": "Not found"}))

    def do_POST(self):
        if self.path != "/api/chat":
            self._send(404, json.dumps({"error": "Not found"}))
            return
        try:
            length = int(self.headers.get("Content-Length", "0"))
            if length < 2 or length > 24000:
                raise ValueError("Request size must be between 2 and 24000 bytes.")
            payload = json.loads(self.rfile.read(length))
            incoming = payload.get("messages", [])
            if not isinstance(incoming, list):
                raise ValueError("messages must be a list")
            messages = [{"role": "system", "content": SYSTEM_PROMPT}]
            for item in incoming[-MAX_MESSAGES:]:
                if not isinstance(item, dict) or item.get("role") not in ("user", "assistant"):
                    continue
                content = str(item.get("content", ""))[:MAX_CHARS]
                if content.strip():
                    messages.append({"role": item["role"], "content": content})
            if len(messages) == 1 or messages[-1]["role"] != "user":
                raise ValueError("A user message is required.")
            request_body = json.dumps({
                "model": MODEL,
                "messages": messages,
                "stream": False,
                "format": SCHEMA,
                "options": {"temperature": 0.35}
            }).encode("utf-8")
            req = Request(OLLAMA_URL.rstrip("/") + "/api/chat", data=request_body,
                          headers={"Content-Type": "application/json"}, method="POST")
            with urlopen(req, timeout=120) as response:
                result = json.loads(response.read().decode("utf-8"))
            raw = result.get("message", {}).get("content", "")
            answer = json.loads(raw)
            if answer.get("action") == "suppress":
                answer["reply"] = answer.get("reply") or "Understood. I will end this conversation and record your request not to be contacted."
            if not answer.get("reply"):
                raise ValueError("The local model returned an empty reply.")
            self._send(200, json.dumps(answer, ensure_ascii=False))
        except HTTPError as exc:
            self._send(502, json.dumps({"error": "Ollama returned HTTP " + str(exc.code) + ". Check that the selected model is available."}))
        except URLError:
            self._send(503, json.dumps({"error": "Cannot reach local Ollama. Start Ollama and download the selected model first."}))
        except TimeoutError:
            self._send(504, json.dumps({"error": "The local model took too long. Try a smaller model or a more powerful computer."}))
        except (ValueError, json.JSONDecodeError) as exc:
            self._send(400, json.dumps({"error": str(exc)}))
        except Exception:
            self._send(500, json.dumps({"error": "Unexpected local server error. Check the terminal for details."}))

    def log_message(self, fmt, *args):
        # Avoid writing customer utterances or request bodies to logs.
        print("%s - %s" % (self.address_string(), fmt % args))

if __name__ == "__main__":
    print(f"Voice agent local server: http://{HOST}:{PORT}")
    print(f"Ollama endpoint: {OLLAMA_URL} | model: {MODEL}")
    print("Local-only demo. No telephone calls are placed.")
    ThreadingHTTPServer((HOST, PORT), Handler).serve_forever()
