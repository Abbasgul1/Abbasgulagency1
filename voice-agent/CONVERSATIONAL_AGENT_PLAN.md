# Abbasgulagency Conversational Voice Agent — Engineering Foundation

## Product target

Build a transparent, permission-led voice receptionist for Abbasgulagency that feels like a natural live conversation, not a push-to-talk chatbot. The target interaction is hands-free turn-taking with low latency, interruption/barge-in, context retention, and spoken responses. Full-duplex audio (listening while speaking) is a later milestone and must not be claimed until implemented and tested.

The agent must hold natural multi-turn conversations, answer only from approved agency facts, qualify website enquiries, prepare accurate lead summaries, escalate appropriate issues, respect opt-outs, disclose that it is automated, and never invent prices, delivery dates, guarantees, client results or availability.

## Current implementation — honest status (2026-12-31)

- The user built llama.cpp on an Android phone using Termux and downloaded Qwen2.5 0.5B Q4_K_M.
- voice-agent/local-lab/android_server.py bridges a browser page to llama.cpp's local OpenAI-compatible endpoint.
- voice-agent/local-lab/index.html is a browser UI with optional Web Speech API recognition and speech synthesis. A hands-free, turn-by-turn mode attempts to restart recognition after a spoken reply.
- This is not ChatGPT Voice, not full-duplex streaming audio, and not a native Android foreground service.
- Web Speech recognition is browser/device dependent and may use a remote service. It is not guaranteed offline.
- The 0.5B model is a very small experimental model and may produce weak or malformed responses. Prompt changes cannot turn it into a large high-quality model.
- Background continuity is not guaranteed. Android battery optimisation, Chrome suspension, microphone restrictions and Termux process lifecycle can interrupt it.
- No real phone calls, SIP/PSTN, customer database, notification delivery or appointments are implemented.
- Latest code changes are committed to the development branch, but must be pulled onto the phone and tested. A GitHub commit is not proof of device functionality.

## Architecture decision: stop extending the browser prototype as if it were the final voice product

The browser prototype remains a low-cost diagnostic harness only. A production-quality voice agent needs separate layers:

### 1. Audio session and turn manager
- Capture microphone audio during an active, user-started session.
- Voice activity detection identifies speech start/end and end-of-turn.
- Maintain explicit states: idle, listening, thinking, speaking, interrupted and error.
- Barge-in stops TTS playback when the user begins speaking.
- Use streaming events and partial transcripts rather than waiting for one whole browser recognition result.
- Add visible session indicators, mute/stop controls, permission explanations and recovery.

### 2. Speech recognition and speech synthesis
Evaluate supported on-device Android components for streaming STT and TTS, Italian and English coverage, offline availability, latency, licences and device compatibility. Android SpeechRecognizer is not guaranteed offline or continuous across devices. Android TextToSpeech is a fallback, not inherently a low-latency neural streaming voice. Whisper/faster-whisper and Piper are candidates but must be benchmarked. Do not silently upload microphone audio to a cloud provider.

### 3. Conversation engine
Keep the model interface replaceable. Maintain bounded context and use approved agency facts only. Deterministic policy rules must override model output for opt-out and explicit human requests. Test paraphrased enquiries before changing prompts or models. Never expose credentials in client code.

### 4. Android runtime
A Chrome page is not a reliable always-on microphone service. A persistent Android experience requires a native client with a foreground microphone service, explicit user-started session, persistent notification, lifecycle recovery and clear stop control. Implement foreground-service microphone permissions and Android background-start restrictions for the target Android version. Termux remains useful for experiments but is not the final app runtime. The current 0.5B model is a test backend; do not promise ChatGPT-level quality or real-time performance on it.

### 5. Optional hosted real-time audio
A hosted real-time speech service may reduce on-device compute needs but can require paid usage, internet, credentials, privacy disclosures and a separate backend. Do not enable a paid provider without explicit approval. Zero-cost operation is not guaranteed.

### 6. Telephony
SIP/PBX or a telephony provider is separate from the voice app. Inbound routing comes first. Outbound dialing remains disabled until qualified review of recipient-specific consent, Italian/EU and destination-country rules, do-not-call registers, caller identification, recording/transcription notices, opt-out and calling-hour requirements. A public business number is not consent. Carrier fees may apply even with open-source software.

## Android-only, zero-spend path

1. Stabilise and test the current local prototype only as a diagnostic.
2. Define a native Android app shell and a streaming audio interface that can swap STT/TTS/model backends.
3. Prototype VAD and interruption handling using test audio, then benchmark on the actual Xiaomi device.
4. Measure latency, memory, heat, battery impact, Italian/English quality and crash recovery.
5. Select on-device STT/TTS/model components only after benchmark evidence.
6. If local full-duplex quality is not achievable on the phone, state that plainly; do not silently switch to a paid cloud API.
7. Only after reliable conversational testing, add secure lead handoff and then consider inbound telephony.

## Acceptance tests

- At least 20 differently phrased common enquiries receive relevant, context-aware replies.
- A greeting does not trigger human handoff.
- A restaurant owner asking for a website receives a relevant answer and one useful follow-up.
- The agent does not repeat questions already answered in context.
- User speech interrupts TTS promptly.
- After each answer, listening resumes without another button press while the session is active.
- Clear visible indication whenever the microphone is active; stop/mute controls work immediately.
- No unsupported prices, guarantees, testimonials or availability claims.
- Explicit human requests are handed off; opt-outs are respected immediately.
- Recovery is tested after screen lock, app switching, network loss and Android process suspension.
- No call is placed unless legal and human approval gates pass.

## Cost and capability honesty

There is no verified, production-ready, zero-cost end-to-end voice/telephone stack configured in this repository. Open-source frameworks do not provide free hosting, compute, phone numbers or carrier minutes. GitHub Pages serves static files only. Do not describe a prototype, commit, or running local server as a finished voice agent.
