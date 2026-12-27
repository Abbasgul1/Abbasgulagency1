---
name: email-campaign-volume-guardrails
description: Plan and govern B2B email campaign volume with sender readiness, recipient eligibility, pacing, suppression, bounce monitoring and stop conditions.
---
# Email campaign volume guardrails

## Non-negotiable principle
There is no way to guarantee zero email bounces. Verification reduces risk but cannot prove future delivery: mailboxes change, servers defer or reject mail, catch-all domains obscure mailbox validity, and provider filters change. Never promise "no bouncing".

## Before any campaign
1. Establish sender identity, domain ownership, mailbox provider and recipient jurisdictions.
2. Confirm SPF, DKIM and DMARC are correctly configured and aligned for the actual sending service.
3. Check mailbox/domain age, reputation, provider limits, recent volume, warmup history and blocklist signals.
4. Verify the source, age, relevance and lawful contact basis for every recipient.
5. Deduplicate addresses and businesses; exclude role addresses unless appropriate, unknown/catch-all and risky results, malformed addresses, prior contacts, opt-outs, complaints and hard bounces.
6. Confirm message accuracy, relevance, identity, required disclosures and opt-out mechanism.
7. Run a small pilot and inspect actual delivery, bounce, complaint and reply signals before considering any increase.

## Volume governance
- Never send hundreds of unsolicited emails simultaneously as a default.
- Respect the sending provider's limits, applicable law, the sender's established reputation and the lowest safe limit among them.
- Use paced batches with per-domain throttling and monitoring; do not rotate accounts or domains to evade limits.
- Stop automatically on authentication failures, provider throttling, unusual hard bounces, complaints, blocklisting or negative reputation signals.
- Do not resume until the cause is understood and corrected.
- For this agency workflow, retain the existing limit of at most three individually verified, lawful initial outreach messages per daily run unless the user explicitly changes the cap; any change remains subject to legal and provider limits.

## Bounce handling
- Hard bounce: permanently suppress the address; never retry it.
- Soft bounce: retry at most once only after the temporary cause or stated delay is resolved.
- Unknown/catch-all: hold or exclude from the main send batch; do not label it valid.
- Monitor event webhooks with idempotency and retain evidence of status.
- A successful API response is not proof of inbox placement or human receipt.

## Batch reporting
Report eligible, excluded, held, drafted, attempted, provider-accepted, delivered (only when provider-confirmed), hard bounced, soft bounced, complaints, opt-outs and genuine replies separately. Never combine these into one "emails sent" number.

## No evasion
Do not use purchased/harvested lists, guessed personal addresses, fake engagement warmup, deceptive headers, spam-trap testing against real recipients, unsubscribe suppression bypasses or provider-limit evasion. Do not use any skill or tool to send without required user authorization.
