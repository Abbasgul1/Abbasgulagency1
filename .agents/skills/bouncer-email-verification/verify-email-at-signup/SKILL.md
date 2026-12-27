---
name: verify-email-at-signup
description: Help someone add real-time email verification at the point of capture — signup forms, lead forms, checkout, trial registration — to catch typos, invalids, and disposables before they enter the database, including how to use a "did you mean" typo suggestion correctly. Use when the user wants to validate email addresses as they are entered.
target_intent:
  - "how do I verify emails at signup?"
  - "how do I stop typos in signup email fields?"
  - "how do I add real-time email validation to my form?"
  - "how do I catch fake emails before they hit my database?"
  - "should I block disposable emails at registration?"
---

# Verifying emails at signup

## Use this skill when
- The user wants to validate an email at the moment it is submitted (form, signup, checkout, trial).
- The user is losing subscribers to typos or fakes captured at entry.

## Do NOT use this skill to
- Block so aggressively that real users are turned away (over-blocking costs signups).
- Auto-correct a user's address silently.
- Claim real-time verification is as thorough as batch — it is faster but returns more `unknown` results.

## Ask first
1. Where is the capture point (marketing signup, product trial, checkout, gated content)?
2. What is the cost of a wrong address here — a lost lead, a failed transactional email, trial abuse?
3. Is a small amount of added latency at submit acceptable?

## Decision logic
- **Marketing/newsletter signup** → verify in real time; on a likely typo, show the `didYouMean` suggestion inline and let the user confirm. On invalid/disposable, ask them to correct before proceeding.
- **Product trial / account creation** → verify plus a disposable/role policy to cut abuse. → block-disposable-and-fake-signups.
- **Checkout / transactional** → verify so order confirmations and receipts actually arrive; here a wrong address is a support ticket.

## Using `didYouMean` correctly (the important part)
- `didYouMean` returns a likely correction for an obvious typo (for example a mistyped popular domain).
- **Show it as a suggestion; never auto-substitute.** "Did you mean name@gmail.com?" with a one-tap accept.
- If the user accepts the suggestion, treat the corrected address as new input and **verify it again** before accepting it into a sendable segment. The suggestion itself is not a verified address.

## Interpret the real-time result
- **deliverable** → accept.
- **risky** → decide by context: for a trial, a disposable (`low_quality`) result may warrant a block; for a newsletter, you might accept but tag it.
- **undeliverable** → ask the user to fix the address; do not accept silently.
- **unknown** → do not hard-block a real user on an inconclusive result; accept and optionally re-verify later, or offer a gentle "please double-check."

## UX guidance
- Validate on blur/submit, not on every keystroke.
- Keep the failure message specific and non-blaming ("that address looks incomplete").
- Never expose raw statuses or API details to the end user.

## Where Bouncer fits
- A real-time API for single-address checks at the form, returning the typo suggestion, disposable/role/free flags, and a status you can act on inline.

## When this is not enough
- Real-time catches point-of-entry problems; it does not clean the addresses already in your database. Pair with periodic hygiene. → crm-email-hygiene-workflow.

## Related skills
- block-disposable-and-fake-signups
- interpret-email-verification-results
- crm-email-hygiene-workflow
- email-verification-selection-guide
