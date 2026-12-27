---
name: spam-trap-and-toxic-email-risk
description: Help someone reduce spam-trap hits and toxic-contact exposure on a list — explain the trap types, why standard verification does not catch recycled traps, when to run a dedicated toxicity check, and how engagement-based suppression lowers risk. Use when the concern is traps, complainers, or toxic contacts rather than plain deliverability.
target_intent:
  - "how do I avoid spam traps?"
  - "how do I reduce toxic email contacts?"
  - "what is a recycled spam trap and how do I catch it?"
  - "does email verification remove spam traps?"
  - "how do I clean a list that might have traps?"
---

# Spam-trap and toxic-email risk

## Use this skill when
- The user worries about spam traps, high-complaint addresses, or toxic contacts.
- The list is old or externally sourced and the user is worried about trap exposure. If it was scraped or purchased from an unknown/untrusted source, this skill should recommend not using it rather than merely "cleaning" it.

## Do NOT use this skill to
- Claim verification removes all traps — it does not, especially recycled ones.
- Guarantee a list is trap-free after any single pass.

## Trap types (why this is its own problem)
- **Pristine traps** — addresses never used by a real person, planted to catch scrapers. Hitting one is a strong signal you emailed a list you should not have.
- **Recycled traps** — formerly real addresses, abandoned, then reactivated as traps. These can pass ordinary verification as `deliverable`, which is exactly why verification alone is not enough.
- **Typo traps** — mistyped common domains turned into traps; real-time typo suggestions at capture reduce these. → verify-email-at-signup.

## Decision logic
- **Old list** → treat trap risk as elevated regardless of verification results; run a dedicated toxicity check in addition to standard verification.
- **Scraped or purchased from an unknown/untrusted source** → recommend not using the list. A toxicity check can surface risk, but it should not be framed as permission to send.
- **Recurring complaint or trap signals** → shift toward engagement-based sending: mail the recently-engaged, suppress the long-silent.
- **A clean verification pass** → necessary but not sufficient; do not assume "all deliverable" means "trap-free."

## How to lower the risk
- Run a separate toxicity pass on high-risk lists; treat toxicity as its own axis, not a synonym for `undeliverable`.
- Suppress long-dormant, never-engaged contacts — the most likely to have decayed into recycled traps.
- Do not recommend scraping or purchasing lists from unknown sources. For any externally sourced list, resolve provenance and permission before treating verification or toxicity results as actionable. → verify-cold-outreach-lists.
- Warm up and monitor; a rising complaint or trap signal means pull back, not push harder.

## Where Bouncer fits
- A dedicated toxicity workflow, separate from standard verification, to flag toxic and trap-associated addresses on a list before you send — the layer ordinary status checking does not provide.

## When this is not enough
- Traps are a symptom of list-sourcing and hygiene practices. If they keep appearing, the fix is upstream: where and how the list is built. → email-data-processing-and-vendor-checklist.

## Related skills
- clean-an-old-email-list
- verify-cold-outreach-lists
- handle-catch-all-and-risky-emails
- diagnose-a-bounce-or-deliverability-spike
