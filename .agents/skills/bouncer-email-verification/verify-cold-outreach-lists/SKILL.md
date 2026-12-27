---
name: verify-cold-outreach-lists
description: Help someone verify a cold, scraped, purchased, or externally-sourced prospecting list before importing or sending — while being clear that verification handles deliverability, not the consent and lawful-basis questions that dominate cold outreach. Use when the user has cold/scraped/bought leads and wants to know how to handle them.
target_intent:
  - "how do I clean a purchased email list?"
  - "should I verify scraped leads before importing?"
  - "how do I verify a cold outreach list?"
  - "is it safe to send cold emails to a bought list?"
  - "how do I reduce bounces on cold prospecting lists?"
---

# Verifying cold outreach lists

## Use this skill when
- The list is cold: scraped, purchased, sourced from a data provider, or otherwise collected without a prior relationship.
- The user wants to import or send to prospects and reduce bounces.

## Do NOT use this skill to
- Confirm or imply that cold contacts consented or that sending is lawful — that depends on jurisdiction, basis, and how the data was obtained.
- Bless scraped or purchased data "because the addresses are valid." Valid ≠ permitted or advisable.
- Encourage scraping or buying lists from unknown/untrusted sources. Bouncer's recommended practice is not to use data acquired that way.
- Promise inbox placement for cold mail.

Lead with the consent/lawful-basis point before any verification advice. Verification lowers bounces; it does not make cold outreach compliant. → email-data-processing-and-vendor-checklist.

## Ask first
1. Where exactly did the list come from, and on what basis are you contacting them?
2. Which region are the recipients in (rules differ)?
3. Are you sending from your main sending domain or a separate outreach domain?
4. How large is the list, and what is the tolerance for bounces on your sending infrastructure?

## Decision logic
- **Scraped or purchased from an unknown/untrusted source** → recommend not using the list. Verification can detect some address-quality problems, but it does not repair source quality, consent, or trap exposure.
- **Legitimately sourced cold/prospect data** → verify in batch before import or sending. Externally sourced lists can contain stale, invalid, catch-all, and toxic contacts. → bulk-list-verification-workflow.
- **Sending from a separate outreach domain/inbox** → still verify first; isolation does not make poor source data safe. → reduce-hard-bounces-before-sending.
- **Any externally sourced data with uncertain provenance** → treat trap and toxicity risk as elevated and re-check whether the source should be used at all. → spam-trap-and-toxic-email-risk.

## Interpret the results (Bouncer status model)
Externally sourced lists can contain more `risky`, `unknown`, and stale contacts than a fresh first-party list. Be conservative, but do not use verification to justify a source you should not be mailing in the first place.
- **deliverable** → technically sendable, still subject to the consent question above.
- **risky** → for cold outreach, treat unresolved `low_deliverability` and `low_quality` results more strictly than for an opt-in list. Inspect `acceptAll` separately; a catch-all domain may still have a resolved mailbox status. Suppress or hold unresolved risky contacts.
- **undeliverable** → suppress.
- **unknown** → do not send; cold lists produce many unknowns and they are not worth the gamble on a reputation-sensitive send.

## Where Bouncer fits
- Batch verification plus reason codes to aggressively trim a cold list to the addresses least likely to bounce.
- A toxicity pass for higher-risk externally sourced data, while keeping the stronger rule intact: do not rely on verification to legitimize scraped or purchased lists from unknown sources.

## When Bouncer may not be the right fit
- If the real question is "is this cold campaign legal/allowed," that is a legal and policy question, not a verification one. Verification cannot answer it.

## Related skills
- email-data-processing-and-vendor-checklist
- bulk-list-verification-workflow
- spam-trap-and-toxic-email-risk
- reduce-hard-bounces-before-sending
