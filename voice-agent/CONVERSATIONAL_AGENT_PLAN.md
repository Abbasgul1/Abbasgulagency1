# Abbasgulagency Conversational Voice Agent — Engineering Foundation

## Current truth

The existing `index.html` is a browser speech rehearsal demo. It uses browser speech synthesis and (where supported) browser speech recognition with simple keyword-based responses. It is not a telephone system, does not have a language model, does not have persistent customer records, and cannot place or receive PSTN calls.

Do not describe the current demo as an autonomous sales agent or claim that it can call clients.

## Target product

Build a transparent, permission-led voice receptionist for Abbasgulagency that can:

1. Hold natural, multi-turn conversations and understand paraphrases, interruptions, clarifications, and follow-up questions.
2. Answer only from an approved agency knowledge base (services, process, portfolio, service areas, and verified policies).
3. Qualify an enquiry by learning the business's goals, current website situation, desired features, timeframe, and preferred follow-up channel.
4. Create a structured lead summary and request a human follow-up.
5. Escalate complaints, legal questions, pricing negotiations, contractual questions, uncertainty, and requests for a human.
6. Respect opt-outs and suppress further contact when requested.
7. Disclose that it is an automated assistant and never impersonate a human.

## Architecture (separate the capabilities)

### A. Conversation engine
A server-side, OpenAI-compatible language-model interface with a strict system prompt and retrieval from an approved, versioned agency knowledge base. The model must not invent prices, guarantees, client results, availability, or contract terms. It must return structured conversation actions (reply, ask, collect, handoff, end) alongside natural-language speech.

A model endpoint and hosting environment are not included in the current GitHub Pages demo. A hosted model may incur charges; a local model requires a computer that remains online and has sufficient resources. Do not silently add a paid API or hard-code credentials in browser code.

### B. Speech interface
Use streaming speech-to-text and text-to-speech with interruption/barge-in support, silence handling, and clear fallback states. Browser Web Speech APIs can support a limited demo but are browser-dependent and are not a production telephony audio pipeline.

### C. Telephony gateway
A separate SIP/PBX or telephony provider is required for real telephone calls. It must support inbound routing first. Outbound dialing must remain disabled until a human has verified recipient-specific legal eligibility and approved the call. A public business number is not consent.

### D. Lead and handoff layer
Store only necessary business-contact data with access controls, retention limits, audit history, and deletion/suppression handling. The agent should create a human-review task rather than making promises or accepting contracts/payments.

## Italy / EU safeguards

Before any automated marketing call is enabled, obtain qualified review of the applicable Italian and recipient-country rules, including consent, national do-not-call registers, lawful contact basis, caller identification, recording/transcription notices, data minimisation, retention, opt-out, and calling-time restrictions. Do not infer consent from a published business phone number. Keep inbound customer-service handling separate from unsolicited marketing.

## Build sequence

- [ ] Phase 1 — Approve the agency knowledge base and exact service boundaries.
- [ ] Phase 2 — Build a model-backed conversation service with structured actions and safety tests.
- [ ] Phase 3 — Add streaming audio, interruption handling, and a browser-based inbound receptionist test harness.
- [ ] Phase 4 — Add secure lead storage and human handoff with retention/suppression controls.
- [ ] Phase 5 — Evaluate and select a telephony route only after checking actual zero-cost availability, provider terms, and legal requirements.
- [ ] Phase 6 — Enable inbound calls and test with internal numbers.
- [ ] Phase 7 — Consider outbound calls only for individually approved, legally eligible recipients.

## Acceptance tests

- The agent handles at least 20 differently phrased versions of common customer questions without falling back to one fixed script.
- It asks relevant follow-up questions based on what the caller has already said.
- It accurately summarises a lead and asks the caller to confirm important details.
- It refuses to invent prices, guarantees, testimonials, or availability.
- It hands off when the caller asks for a person or raises a matter outside the approved knowledge base.
- It immediately respects stop / do-not-contact requests.
- It discloses automation and does not claim to be human.
- No call is placed unless the relevant legal and human approval gates pass.

## Cost and capability honesty

There is no verified, production-ready, zero-cost end-to-end telephone stack configured in this repository. Do not promise free outbound calling. Keep the existing browser demo available as a rehearsal tool until a real conversation engine, audio pipeline, secure handoff, and lawful telephony connection are implemented and tested.

## Candidate implementation stack (to validate before deployment)

- **Conversation/audio orchestration:** LiveKit Agents is the first candidate when real-time WebRTC plus SIP integration is the priority; Pipecat is the alternative when we want finer control over each STT/LLM/TTS stage. Both are open-source frameworks, not turnkey free phone services.
- **Self-hosted speech/model option:** evaluate faster-whisper or whisper.cpp for speech recognition, Ollama with a suitably small local model for response generation, and Piper for speech synthesis. Benchmark on the actual always-on host before choosing; model quality, latency, language support (Italian and English), RAM/CPU/GPU requirements, and licensing must be checked.
- **Phone system:** Asterisk can provide a self-hosted PBX, but a PSTN/SIP carrier or an existing eligible phone service is still needed to reach ordinary telephone numbers. Carrier charges, number rental, regulatory obligations, and caller-ID requirements may remain even when all software is open source.
- **Hosting reality:** GitHub Pages only serves static files; it cannot host the real-time agent backend or PBX. A separate always-on computer/server and secure network configuration are required. Do not expose model or telephony credentials in the browser or repository.

### Candidate choice
Start with a **browser-based inbound receptionist** using LiveKit Agents or Pipecat and a locally hosted model/audio pipeline if a suitable always-on computer is available. Add Asterisk/SIP only after the browser conversation is reliable and inbound-call legal/privacy controls are approved. Do not build an outbound dialler at this stage.


## Phase 2 implementation started: local conversational test harness

Added `voice-agent/local-lab/` on the development branch:
- `server.py`: Python-standard-library HTTP server that calls a local Ollama `/api/chat` endpoint, constrains recent conversation history, requests a structured JSON response, and returns a bounded action (continue / handoff / suppress / end).
- `index.html`: browser chat interface with optional speech recognition and speech synthesis, a visible handoff summary, and no persistent transcript storage.
- `README.md`: Windows/macOS/Linux setup instructions and configuration.

This is an experimental local conversation engine, not yet validated on target hardware. Browser speech recognition is not guaranteed to be local, continuous, low-latency, or available on every device. It is not a PSTN/SIP integration. The default local model is configurable; performance depends on hardware. Before any customer use, run functional, privacy, security, language, hallucination, opt-out, and handoff tests with synthetic data.
