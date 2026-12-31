# Abbasgulagency Voice Desk

A zero-cost, browser-only voice rehearsal prototype for a compliant outbound prospect conversation workflow.

## What it does
- Uses browser speech synthesis to speak an approved opening and responses.
- Uses the browser Web Speech recognition interface when available and permitted by the browser.
- Provides a manual notes area and copyable session transcript.
- Includes explicit pre-contact safety gates and a clear disabled-real-dialling notice.

## What it does not do
- It does not place or connect telephone calls.
- It does not obtain phone numbers, scrape directories, or create call lists.
- It does not verify legal permission automatically or check do-not-call registers.
- It does not store data on a server or send notes to anyone.
- It does not quote prices, make promises, accept contracts, or request payments.

## Run locally
Open `index.html` in a compatible modern browser. Microphone recognition generally requires a secure context (HTTPS or localhost) and explicit browser permission. Speech recognition support and its processing/privacy behaviour vary by browser and device; do not assume recognition is offline or fully local.

## Before any real outbound calling
A separate telephony integration would be required and is not included. Do not enable automated outbound calls until the specific recipient, number source, jurisdiction, legal basis/permission, do-not-call screening, calling hours, identification, opt-out process, recording/transcription notice and retention rules have been reviewed by a qualified human. EU/Italy and each target country may impose additional restrictions. A public business phone number alone is not proof that unsolicited marketing calls are permitted.

## Zero-cost rule
This prototype contains no paid API, telephony provider, hosted database, analytics, tracking, or external runtime dependency. Hosting it publicly may still depend on the user's existing free hosting quota and platform terms.


## Next development stage: local conversational engine

The `local-lab/` folder contains an experimental local-model conversation interface. It uses a locally running Ollama model to generate context-aware replies instead of the original fixed keyword responses.

See [Local Conversational Voice Lab](local-lab/README.md) for setup instructions. This requires a Windows/macOS/Linux computer with Python and Ollama installed. It is not a telephone agent and does not make calls. The browser voice input is a compatibility-dependent speech-recognition feature, not a production streaming audio system.

**Status:** source files are committed on the development branch and awaiting review. The local runtime has not yet been tested on the user's hardware.
