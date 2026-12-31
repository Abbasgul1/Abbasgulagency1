# Abbasgulagency Autonomous Operations Architecture

## Objective
Build a voice-first operating assistant that accepts owner instructions, converts them into tracked tasks, executes supported work through connected tools, and reports verified outcomes. The Android app is the voice interface; it is not itself the background execution host.

## Operating principles
- Zero-spend by default. Do not start paid trials, subscriptions, APIs, hosting, telephony, or advertising.
- Separate proposals, queued work, in-progress work, completed work, blocked work, and failed work.
- A task is complete only after the responsible system returns verifiable success and, where practical, a read-back confirms the result.
- Never invent prospects, contact details, website evidence, customer replies, deployments, calls, invoices, or delivery outcomes.
- Preserve owner context and ask only for genuinely missing, consequential information.
- Never send external messages, place calls, make commitments, create invoices, or spend money without the required explicit owner authorization.
- Enforce country-specific outreach rules, lawful-basis/consent checks, suppression lists, deduplication, and bounce handling before outreach.
- Keep an audit trail: task ID, requester, source, status, timestamps, tool/action, evidence reference, approval state, and error details.

## Task lifecycle
1. Capture: transcribe the owner's spoken instruction and retain the original utterance.
2. Interpret: classify intent, resolve references from conversation and agency records, and produce a concise task description.
3. Plan: split work into independently verifiable steps; identify dependencies, permissions, and external side effects.
4. Gate: automatically allow safe read-only research and internal preparation. Require owner approval for external contact, calling, financial actions, commitments, publication, or destructive changes.
5. Execute: dispatch each step to a supported connected tool or local capability. Do not pretend unsupported tools exist.
6. Verify: read back the result or inspect a success receipt. Mark uncertain outcomes as unknown, not complete.
7. Report: tell the owner what was completed, what failed, what is waiting for approval, and the next dependency.

## Core modules
- Voice interface: microphone lifecycle, streaming ASR, VAD, interruption handling, echo control, TTS, visible listening/working states.
- Conversation manager: context window, owner-vs-customer mode, speech correction, intent classification, clarifying questions, concise responses.
- Task orchestrator: task queue, dependency graph, idempotency, retries, cancellation, deadlines, and status transitions.
- Agency CRM: prospect identity, country, operating status, website evidence, contact source, verification timestamps, duplicate keys, suppression and outreach history.
- Research worker: public business discovery and website-gap assessment; all records remain unverified until evidence checks pass.
- Website worker: create tailored drafts/demos, preview, quality checks, deployment approval, and deployment verification.
- Communication worker: email draft, approval, send, reply classification, bounce handling, opt-out and suppression.
- Telephony worker: inbound/outbound call orchestration only after a compliant provider and consent/calling policy are configured; record call outcomes and never claim a call occurred without provider confirmation.
- Reporting: daily/weekly verified activity, pipeline stages, actual paying clients, errors, and approvals needed.

## Background execution
The Android process cannot be treated as a reliable always-on worker. Long-running jobs must execute on a separately hosted or managed automation runner with durable storage and credentials. Android should reconnect to fetch status and deliver voice notifications. Until a runner is connected, the app may run local foreground tasks only while its required local services are available.

## Initial implementation order
1. Strengthen manager prompt and conversation context.
2. Add structured task objects and a durable task ledger.
3. Add a task planner and safe read-only tool dispatch.
4. Connect lead research and CRM verification.
5. Add website demo workflow and deployment read-back.
6. Add approval-gated email communication.
7. Add compliant telephony integration.
8. Add background runner, retries, monitoring, and owner notifications.
9. Integrate streaming ASR/VAD/barge-in and incremental speech output.

## Current limitations
The current Android shell uses Android SpeechRecognizer, TextToSpeech, and a local Qwen2.5 0.5B model through a Termux bridge. It does not yet have a durable task queue, general tool dispatch, verified autonomous lead research, website deployment orchestration, email execution, telephony, or a persistent cloud worker. The sherpa-onnx dependency has been packaged in a successful build, but streaming audio is not yet wired into the app.

## Definition of done
A capability is not considered delivered until code is committed, CI build passes, the relevant tool/provider is connected, the operation is verified end-to-end, and limitations are documented. A successful APK build alone does not prove runtime functionality.
