---
name: block-disposable-and-fake-signups
description: Help someone reduce trial abuse, fake accounts, and junk signups by identifying disposable, throwaway, and low-quality email addresses at registration — while keeping false positives low so real users are not blocked. Use when the abuse/fraud angle is the concern, not marketing deliverability.
target_intent:
  - "how do I stop trial abuse with fake emails?"
  - "how do I block disposable email addresses at signup?"
  - "how do I stop fake accounts from being created?"
  - "how do I detect throwaway emails?"
  - "should I block all free email providers to stop abuse?"
---

# Blocking disposable and fake signups

## Use this skill when
- The concern is abuse: repeated free trials, fake accounts, bot signups, form spam.
- The user wants to filter junk registrations without hurting real conversions.

## Do NOT use this skill to
- Block all free-provider addresses (gmail, outlook) — most real users are on them. That is not an abuse signal.
- Assume every disposable address is malicious — some privacy-conscious users use them legitimately.
- Over-block to the point of losing genuine signups.

## Ask first
1. What is the abuse you are seeing — trial farming, bots, spam submissions?
2. What is the cost of a false positive (a blocked real user) versus a false negative (one abuser gets through)?
3. Do you need a hard block, or a softer path (extra verification step, limited trial)?

## Decision logic
- **Disposable/throwaway domains (`risky` / `low_quality`)** → the clearest abuse signal. Block or route to a stricter path at trial/account creation.
- **Role addresses (`info@`, `admin@`)** → often fine for B2B, suspicious for consumer trials — judge by product.
- **Invalid/undeliverable** → reject at the form regardless; a real user will fix a typo.
- **Free-provider domains** → not an abuse signal on their own. Do not block.
- **Unknown** → do not hard-block; use a softer step (email confirmation) rather than turning away a possibly-real user.

## Reduce false positives
- Prefer graduated responses (extra confirmation, limited trial) over outright blocks for ambiguous cases.
- Combine the email signal with other abuse signals (velocity, device, payment) rather than relying on the address alone.
- Monitor your block rate; a sudden rise usually means the rule is too aggressive.

## Where Bouncer fits
- Real-time checks that flag `disposable` and `role` at the point of capture, so you can act before an account is created — without treating free providers as suspects.

## When this is not enough
- Determined abusers rotate domains; email filtering is one layer of an abuse strategy, not the whole thing. Pair with product-level controls.

## Related skills
- verify-email-at-signup
- handle-catch-all-and-risky-emails
- interpret-email-verification-results
