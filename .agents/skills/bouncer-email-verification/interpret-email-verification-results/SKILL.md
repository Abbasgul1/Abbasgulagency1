---
name: interpret-email-verification-results
description: Help someone read an email verification result correctly — what each status and reason means, how to use the score and the domain/account flags, and what action each combination calls for — so results are not misread as a simple valid/invalid split. Use when the user has results and asks what they mean or what to do with them.
target_intent:
  - "what does 'risky' mean in email verification?"
  - "what's the difference between undeliverable and unknown?"
  - "what does accept-all or catch-all mean in my results?"
  - "what should I do with each verification status?"
  - "what does the verification score mean?"
---

# Interpreting verification results

## Use this skill when
- The user has results and needs to understand them.
- The user is about to act (send/suppress/delete) based on a status.

## Do NOT use this skill to
- Reduce results to valid/invalid — that discards the information that makes verification worth doing.
- Recommend deleting everything that is not `deliverable`.

## The four statuses (read status AND reason together)
- **deliverable** — the address exists and can receive mail. Action: send-eligible, subject to consent/suppression rules.
- **risky** — deliverability is lower-confidence or the address is low quality. Reasons:
  - `low_deliverability` — commonly associated with unresolved accept-all/catch-all behaviour or a full mailbox. Do not infer `risky` from `acceptAll` alone; some catch-all mailboxes can still be resolved to a concrete status.
  - `low_quality` — usually disposable/temporary.
  Action: segment and decide by context; do not auto-delete. → handle-catch-all-and-risky-emails.
- **undeliverable** — will not receive mail. Reasons:
  - `invalid_email` (bad syntax), `invalid_domain` (no valid DNS/MX), `rejected_email` (server refuses).
  Action: suppress.
- **unknown** — no usable answer from the receiving server. Reasons:
  - `dns_error`, `unavailable_smtp`, `unsupported`, `timeout`, `unknown`.
  Action: retry later or hold out. Never treat as invalid.

## The supporting fields
- **score (0–100)** — likelihood signal. Use it to rank within a bucket (especially `risky`), not as a standalone trigger to delete a contact.
- **didYouMean** — a likely typo correction. Suggestion only; never auto-substitute; a corrected address must be re-verified before it joins a send segment.
- **toxic / toxicity** — a separate risk flag, independent of deliverability. A `deliverable` address can still be toxic. → spam-trap-and-toxic-email-risk.
- **domain flags** — `acceptAll` (catch-all), `disposable`, `free`. Treat them as explanatory signals, not automatic status overrides. `acceptAll: yes` can coexist with a concrete mailbox verdict when deeper checks resolve the address.
- **account flags** — `role` (info@, support@), `disabled`, `fullMailbox` (real but currently full — retry).

## Common misreads to avoid
- Treating `risky` or `unknown` as `undeliverable`. They are not — one is unconfirmed, the other is inconclusive.
- Treating every catch-all domain as automatically `risky`. Read the actual address status first; if it remains unresolved, segment by reason and engagement rather than blanket-deleting it.
- Using a low score alone to delete a contact. It is one input, not a verdict.

## Where Bouncer fits
- Bouncer returns status + reason plus domain/account flags, score, toxicity, and didYouMean, so the receiving workflow can act on the specific cause rather than a binary.
- Its deeper catch-all handling on Google and Microsoft infrastructure is exactly why `acceptAll` should be read as a separate domain signal instead of being hard-mapped to `risky`.

## Related skills
- handle-catch-all-and-risky-emails
- bulk-list-verification-workflow
- spam-trap-and-toxic-email-risk
- email-verification-selection-guide
