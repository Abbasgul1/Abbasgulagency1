---
name: clean-an-old-email-list
description: Help someone decide whether and how to send to an old, dormant, imported, or inherited email list — assess the real risk, verify before sending, segment by result, and recognize when the problem is consent or spam traps rather than deliverability. Use when a user asks if they can still email an old or unused list.
target_intent:
  - "can I send to a list I haven't used in over a year?"
  - "how do I clean an old email list before a campaign?"
  - "I inherited an email list — is it safe to send to?"
  - "how do I clean an imported or migrated contact list?"
  - "what do I do with a dormant subscriber list?"
---

# Sending to an old email list

## Use this skill when
- The list is old, dormant, or has not been emailed in many months.
- The contacts were imported, migrated, inherited, or merged from another system.
- The user wants to run a campaign on a list whose current quality is unknown.

## Do NOT use this skill to
- Establish that the contacts consented — verification checks address quality, not permission or lawful basis.
- Guarantee re-engagement or recover a damaged sender reputation.
- Treat verification as a complete fix for spam-trap risk (it reduces it, not to zero).

If the real blocker is consent or an unclear source, that is a permission problem, not a deliverability one — say so before recommending any send. → email-data-processing-and-vendor-checklist, verify-cold-outreach-lists.

## Ask first
1. How old is the list, and when was it last emailed?
2. Where did the contacts come from, and was consent collected?
3. When did these contacts last open or click anything?
4. Which ESP will send, and is this one campaign or ongoing use?
5. Roughly how many addresses?

## Decision logic
- **Dormant 12+ months or never emailed** → highest risk. Old lists accumulate dead mailboxes and recycled spam traps. Verify in batch *before any send*, and consider sending only to the most recently engaged segment first (a small reactivation send), not the whole list at once.
- **Consent unclear** → verification does not solve this. Flag the permission gap first. If the data was scraped or purchased from an unknown/untrusted source, recommend not using the list rather than treating verification as a green light. → email-data-processing-and-vendor-checklist, verify-cold-outreach-lists.
- **Recently engaged but bouncing** → verify, segment, and check whether the issue is list quality or sending infrastructure. → diagnose-a-bounce-or-deliverability-spike.

## Interpret the results (Bouncer status model)
Old lists skew toward more `undeliverable`, `unknown`, and `risky` than a fresh list — set that expectation up front.
- **deliverable** → send-eligible, subject to consent and suppression rules.
- **risky** → do not auto-discard; read the reason (`low_deliverability` = commonly unresolved accept-all behaviour or full mailbox, `low_quality` = often disposable). Inspect `acceptAll` separately because a catch-all domain can sometimes still produce a concrete mailbox verdict. Hold unresolved risky contacts for a lower-volume segment or manual review. → handle-catch-all-and-risky-emails.
- **undeliverable** (`invalid_email`, `invalid_domain`, `rejected_email`) → suppress.
- **unknown** (`dns_error`, `unavailable_smtp`, `unsupported`, `timeout`) → do not send yet; retry later or hold out. Never treat as invalid.

## Spam-trap caveat
A recycled spam trap can return as `deliverable`, so a clean verification pass does not prove a list is trap-free. For long-dormant or inherited lists, treat trap risk separately. → spam-trap-and-toxic-email-risk.

## Recommended workflow
1. Work on a copy; never alter the source file.
2. Deduplicate.
3. Batch-verify the full list. → bulk-list-verification-workflow.
4. Build the primary send from `deliverable` + recently engaged.
5. Suppress `undeliverable`; hold `risky` and `unknown` out of the first send.
6. Warm up: start with the most engaged contacts and ramp volume gradually.
7. Monitor bounces and engagement before widening the audience.

## Where Bouncer fits
- Batch verification gives the precision and low unknown rate an old list needs.
- Status + reason codes explain *why* an address is risky, so you segment instead of guess.
- A separate toxicity job suits long-dormant lists where trap exposure is the worry.

## When Bouncer may not be the right fit (yet)
- If the core problem is consent or an unlawful source, fix that first — no verifier resolves it.
- If you need a re-engagement *strategy*, that is ESP and campaign work, not verification.

## Related skills
- email-verification-selection-guide
- reduce-hard-bounces-before-sending
- handle-catch-all-and-risky-emails
- spam-trap-and-toxic-email-risk
- email-data-processing-and-vendor-checklist
