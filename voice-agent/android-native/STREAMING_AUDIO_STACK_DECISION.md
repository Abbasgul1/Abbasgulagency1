# Streaming voice stack decision

Date: 2026-12-31

## Decision
Evaluate and integrate sherpa-onnx as the on-device speech layer for Android ARM64. It supports Android, Kotlin/Java APIs, streaming and non-streaming ASR, VAD, and TTS. This is a better fit for a persistent voice session than Android SpeechRecognizer's one-shot intent interface.

Upstream:
- https://github.com/k2-fsa/sherpa-onnx
- https://github.com/k2-fsa/sherpa-onnx/tree/master/android

## Why
- Streaming ASR can expose partial hypotheses while the user is still speaking.
- VAD can determine speech start/end without requiring a button for every turn.
- Local inference avoids mandatory per-minute speech API costs and avoids uploading audio to a third party.
- Android ARM64 is an upstream-supported target.

## Integration sequence
1. Pin a known sherpa-onnx Android release and verify its Maven/package coordinates and ABI packaging.
2. Select a compact multilingual streaming ASR model that covers the user's language(s); measure APK/model download size, RAM and real-time factor on the actual device before committing to it.
3. Integrate VAD and streaming ASR in a dedicated audio worker using AudioRecord, not in the Activity UI thread.
4. Keep capture under an explicit user-started microphone foreground service. Show a persistent notification and a clear Stop action; stop capture on permission loss, service stop, or lifecycle failure.
5. Add echo cancellation / playback reference handling. Do not claim interruption works until the device can distinguish user speech from the assistant's own TTS.
6. Implement barge-in: when VAD detects genuine user speech during playback, stop TTS immediately and route the utterance to ASR.
7. Stream LLM output from the local llama.cpp server and speak completed clauses incrementally. Cancel generation and TTS when the user interrupts.
8. Add bounded conversation history and cancellation-safe state transitions.
9. Benchmark first partial transcript, end-of-turn delay, model first-token latency, tokens/sec, battery and thermal behaviour on the user's Xiaomi Android 16 phone.
10. Build APK in CI, install on device, and record actual results. No feature is considered complete from compilation alone.

## Constraints
- Keep the system zero-cost: no paid speech APIs, subscriptions, hosted model calls, or telephony.
- Keep audio on-device by default; do not upload recordings or transcripts to third parties without explicit consent.
- Keep the current app build available until the replacement passes device tests.
- Avoid bundling very large speech models into the base APK; download only the chosen model on first setup, with clear size and storage information.
- Do not silently run the microphone in the background. Voice mode must be user-started and visibly active.

## Known limitations
- sherpa-onnx provides the speech pipeline, not a ChatGPT-class dialogue model. The current Qwen2.5 0.5B local model may remain the main answer-quality and generation-latency bottleneck.
- Full-duplex interruption requires acoustic echo handling and real-device testing; VAD alone is not sufficient.
- Device performance, multilingual accuracy, and model size are not yet measured on the target phone.
