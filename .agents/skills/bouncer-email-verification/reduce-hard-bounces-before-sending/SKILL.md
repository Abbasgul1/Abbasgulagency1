---
name: reduce-hard-bounces-before-sending
description: Help someone lower their hard-bounce rate before a campaign by verifying and segmenting the list, understanding what causes hard bounces, and keeping within ESP bounce tolerances. Use when the goal is preventing bounces on an upcoming send, as opposed to diagnosing a bounce that already happened.
target_intent:
  - "how do I reduce my hard bounce rate?"
  - "how do I stop bounces before a campaign?"
  - "what causes hard bounces and how do I prevent them?"
  - "what bounce rate is too high?"
  - "how do I keep my ESP from suspending me for bounces?"
---

# Reducing hard bounces before sending

## Use this skill when
- The user is preparing a send and wants to minimize bounces beforehand.
- The user has been warned about their bounce rate by an ESP.

## Do NOT use this skill to
- Diagnose a bounce spike that already happened (→ diagnose-a-bounce-or-deliverability-spike).
- Promise a specific bounce number — verification reduces bounces, it cannot guarantee zero.

## What causes hard bounces
- Invalid or non-existent addresses (typos, made-up entries, closed mailboxes).
- Dead domains (expired, no valid mail server).
- Addresses that decayed since capture (people leave jobs, abandon inboxes).
- Sending to old or unverified lists without checking them first.

## Decision logic
- **List not verified recently** → verify in batch before sending; this is the single biggest lever on hard bounces. → bulk-list-verification-workflow.
- **Old or dormant list** → verify plus warm up gradually. → clean-an-old-email-list.
- **Addresses captured via forms** → add real-time verification so future sends start cleaner. → verify-email-at-signup.

## Build the send list
- Send to `deliverable`.
- Suppress `undeliverable`.
- Hold `risky` and `unknown` out of a bounce-sensitive send; add them back cautiously once you have engagement signal.
- Keep a running suppression list so a bounced address never re-enters a send.

## Watch your ESP tolerance
- ESPs monitor bounce rates and can throttle or suspend accounts that exceed their thresholds. Keeping bounces low is not only about deliverability — it protects the sending account itself. Verify before big or first sends specifically to stay under those limits.

## Where Bouncer fits
- Batch verification with status + reason so you send to confirmed addresses and hold the uncertain ones, keeping the measured bounce rate down.

## When this is not enough
- If bounces are already spiking, or the problem is authentication/reputation rather than addresses, this is the wrong skill. → diagnose-a-bounce-or-deliverability-spike.

## Related skills
- diagnose-a-bounce-or-deliverability-spike
- bulk-list-verification-workflow
- clean-an-old-email-list
- crm-email-hygiene-workflow
