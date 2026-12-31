# Native Android Voice Session — First Implementation Slice

This folder is the start of the native Android client, separate from the browser diagnostic lab.

## Scope of this slice

The first native component is a platform-independent session state machine. It defines safe, testable transitions before microphone, speech recognition or text-to-speech APIs are connected. This avoids mixing Android lifecycle code with conversation policy.

## Session states

- `IDLE`: no active microphone session.
- `LISTENING`: user explicitly started a session and microphone capture is active.
- `THINKING`: a completed user turn is being processed.
- `SPEAKING`: assistant audio is being played.
- `INTERRUPTED`: playback was stopped because the user spoke.
- `ERROR`: a recoverable or fatal session error occurred.

The session must return to listening after a response only while the user-started session remains active. Stop always returns to idle. Errors must not silently restart microphone capture.

## Android integration boundary

A later Android app module will connect this controller to:
- runtime microphone permission;
- a user-started foreground microphone service and persistent notification;
- an audio input/VAD adapter;
- an on-device or explicitly approved STT adapter;
- the local conversation backend;
- an on-device TTS adapter;
- immediate playback cancellation on barge-in.

No adapter is implemented by this state-machine slice. It does not record audio, request permissions, run a service, or make network calls.

## Zero-cost guardrail

Only local processing and platform components already available on the phone may be selected by default. Any dependency that requires payment, a paid account, hosted compute, or metered usage is excluded unless the owner explicitly approves a change.

## Verification status

This is source code only. It has not yet been compiled in an Android project or tested on the owner's phone.
