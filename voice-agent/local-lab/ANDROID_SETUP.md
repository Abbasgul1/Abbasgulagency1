# Run the Abbasgulagency Voice Lab on Android

This path runs the conversation model and web interface on an Android phone. It is an experimental local setup, not a Play Store APK and not a telephone dialler. No root access or Windows computer is required.

## What it needs

- Android phone with a 64-bit ARM processor (arm64).
- Free storage for the model and build files. A small quantized model may still need several GB of storage and substantial free RAM.
- Termux from F-Droid or the official Termux GitHub releases. Avoid mixing Termux and its add-ons from different signing sources.
- Patience: building llama.cpp on a phone can take time and may fail on low-memory devices.

Official Android build guide: https://github.com/ggml-org/llama.cpp/blob/master/docs/android.md

## Step 1 — Install Termux

Install Termux from its official source:
- https://f-droid.org/packages/com.termux/
- https://github.com/termux/termux-app/releases

Open Termux. Do not grant unrelated permissions.

## Step 2 — Install build tools

Run these commands one at a time in Termux:

```sh
pkg update && pkg upgrade -y
pkg install git cmake clang make python
```

If Android reports insufficient storage or memory, stop here and check the phone's available storage/RAM before continuing.

## Step 3 — Build llama.cpp

```sh
git clone https://github.com/ggml-org/llama.cpp
cd llama.cpp
cmake -B build -DCMAKE_BUILD_TYPE=Release -DGGML_NATIVE=OFF
cmake --build build --config Release -j2
```

Compilation may take a long time. If Android kills the process, try again with `-j1`. The upstream Android guide may specify updated build flags; follow it if these commands no longer match the current revision.

## Step 4 — Obtain a compatible model

Choose a small, quantized GGUF instruct model from a reputable publisher. Check its licence, model card, architecture and file size before downloading. Start with a small model (around 1B–3B parameters, quantized) if device memory allows. Do not download a multi-gigabyte model until you know the available storage and RAM.

Place the GGUF file in your Termux home directory and note its exact filename, for example `assistant.gguf`.

## Step 5 — Start the local model server

From the `llama.cpp` directory, replace the model filename with the exact downloaded filename:

```sh
./build/bin/llama-server -m ~/assistant.gguf --host 127.0.0.1 --port 8080 -c 2048 -t 4
```

Keep this Termux session running. The model stays on the phone. If the phone overheats, becomes unstable, or runs out of memory, stop the process.

## Step 6 — Start the Abbasgulagency web interface

Open a second Termux session (swipe from the left edge and choose New session), then run:

```sh
cd ~/Abbasgulagency1/voice-agent/local-lab
python android_server.py
```

If you have not cloned the agency repository yet, use a separate Termux session:

```sh
cd ~
git clone --branch feature/conversational-agent-foundation https://github.com/Abbasgul1/Abbasgulagency1.git
cd ~/Abbasgulagency1/voice-agent/local-lab
python android_server.py
```

Open Chrome on the same phone and visit:

`http://127.0.0.1:8787`

Type a test question first. Then try the microphone button and grant microphone access if Chrome asks. Speech recognition support depends on Android/browser services and may not run entirely on-device.

## What works in this prototype

- Context-aware text conversation via a model running locally in Termux.
- Optional browser speech input and spoken responses.
- Draft lead summary and handoff/suppression states.
- No hosted model API key or remote database is required by this local bridge.

## What does not work yet

- No actual PSTN/mobile phone calls in or out.
- No background always-on receptionist guarantee; Android may stop background processes to save battery.
- No notification is sent to a human when handoff is requested.
- No persistent CRM, appointments, or customer database.
- Browser speech recognition may use Android or browser cloud services; do not assume voice audio stays on-device.
- This is not yet security-reviewed or production-ready.

Never expose the local server to the public internet. Do not use real customer data during testing. Real inbound/outbound calling needs a separate telephony integration, security review, legal approval, and consent where required.

## If you get stuck

Send the exact Termux error or a screenshot of the screen. Do not share passwords, API keys, or personal customer details.
