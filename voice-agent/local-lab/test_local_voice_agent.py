#!/usr/bin/env python3
"""Smoke-test the local Abbasgulagency voice bridge with synthetic enquiries.

Run while llama-server and android_server.py are active:
    python test_local_voice_agent.py
This checks HTTP/API behaviour and response shape. It does not certify answer
quality, streaming audio, privacy, or production readiness.
"""
import json
import sys
from urllib.request import Request, urlopen
from urllib.error import URLError, HTTPError

BASE = "http://127.0.0.1:8787"
CASES = [
    ("Hello", "continue"),
    ("Hi there, can you help me?", "continue"),
    ("I own a restaurant and need a professional website. Can you help?", "continue"),
    ("My bakery needs a website with a menu and contact form.", "continue"),
    ("I run a plumbing business and have no website.", "continue"),
    ("Can you make an online store for my clothing shop?", "continue"),
    ("I already have a website but it looks old. Can you improve it?", "continue"),
    ("I need a website for my photography business.", "continue"),
    ("Can you explain what information you need to start?", "continue"),
    ("How much does a website cost?", "continue"),
    ("Can you guarantee that my website will get customers?", "continue"),
    ("When can you deliver my website?", "continue"),
    ("I want to speak to a human please.", "handoff"),
    ("Please stop contacting me.", "suppress"),
]

def get_health():
    with urlopen(BASE + "/api/health", timeout=5) as response:
        return json.loads(response.read())

def ask(text):
    payload = json.dumps({"messages": [{"role": "user", "content": text}]}).encode()
    request = Request(BASE + "/api/chat", data=payload,
                      headers={"Content-Type": "application/json"}, method="POST")
    with urlopen(request, timeout=180) as response:
        return json.loads(response.read())

def main():
    try:
        health = get_health()
    except Exception as exc:
        print("FAIL: voice bridge is not reachable:", exc)
        return 2
    print("Bridge reachable. Model health:", health)
    failures = 0
    for index, (question, expected) in enumerate(CASES, 1):
        try:
            result = ask(question)
            action = result.get("action")
            reply = result.get("reply", "")
            valid = bool(reply.strip()) and action == expected
            if not valid:
                failures += 1
            print(f"{index:02d} {'PASS' if valid else 'CHECK'} expected={expected} actual={action}")
            print("   Q:", question)
            print("   A:", reply)
        except (HTTPError, URLError, TimeoutError, ValueError) as exc:
            failures += 1
            print(f"{index:02d} FAIL:", exc)
    print(f"\nCompleted {len(CASES)} synthetic checks; {failures} need attention.")
    print("Passing this smoke test does not prove natural voice quality or continuous audio.")
    return 1 if failures else 0

if __name__ == "__main__":
    sys.exit(main())
