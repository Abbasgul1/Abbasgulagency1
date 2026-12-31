# Full-duplex conversational voice requirements

## Product behaviour
The target is a persistent, natural voice session comparable in interaction style to modern conversational voice assistants. A user starts a session once; the session remains active until the user ends it or Android revokes required resources.

## Required interaction loop
1. Keep a foreground microphone session active only after the user explicitly starts voice mode and while Android permissions/foreground-service rules allow it.
2. Continuously capture microphone audio in short frames.
3. Run voice activity detection (VAD) to distinguish speech from silence and speaker playback.
4. Use streaming/low-latency speech recognition. Partial transcripts should be available before the user finishes.
5. Detect end-of-turn using VAD and a short silence window, not a button press.
6. Send the utterance and retained conversation context to the dialogue engine.
7. Stream response text as it is generated and begin speech synthesis incrementally where practical.
8. Keep microphone capture active during assistant speech. Detect user barge-in, stop/cancel TTS immediately, and prioritize the new user utterance.
9. Preserve context across turns and expose a clear stop control, mic state, and privacy indicator.
10. Recover safely from recognizer, audio focus, network/local-model, permission, and foreground-service failures without silently claiming to listen.

## Current implementation boundary
The current Android shell uses Android SpeechRecognizer one utterance at a time and Android TextToSpeech. The recently added hands-free loop restarts recognition after each response. This is sequential half-duplex, not continuous full-duplex. It cannot reliably hear and interrupt the assistant while TTS is playing.

## Engineering work still required
- Replace the one-shot SpeechRecognizer turn loop with a streaming audio pipeline and VAD.
- Add a native foreground microphone service with the correct Android 14+ microphone foreground-service type, runtime permission checks, notification, and lifecycle handling.
- Add echo cancellation / acoustic echo handling so the app does not transcribe its own speaker output.
- Add barge-in detection and immediate TTS cancellation.
- Add streaming model response handling and incremental TTS, with bounded context and cancellation.
- Test on the actual Xiaomi Android 16 device for microphone permission, screen-off behaviour, audio route changes, Bluetooth headset behaviour, latency, battery and thermal impact.
- Keep a visible Stop control and never record when the user has not started an active session.

## Performance constraints
The existing Qwen2.5 0.5B local model may be slow or weak for general conversation on this phone. Voice pipeline improvements alone do not make generation faster. Benchmark first-token latency and tokens/second on device; evaluate smaller context, shorter output, quantization and supported acceleration. Do not promise ChatGPT-level response quality or latency from the current local model.

## Zero-cost and privacy constraints
Prefer on-device processing. Do not introduce paid speech, model, hosting or telephony APIs. If a robust component cannot run on-device at zero cost, disclose the limitation and keep it optional. Do not upload microphone audio without explicit user consent.
