---
name: crm-email-hygiene-workflow
description: Help someone keep a CRM or marketing database clean over time as contacts keep arriving — set a re-verification cadence, verify new contacts on entry, sync verification status back, and suppress decayed addresses — rather than relying on one-off cleanups. Use when the problem is ongoing data quality, not a single list.
target_intent:
  - "how do I keep my CRM email data clean?"
  - "how often should I re-verify my email database?"
  - "how do I set up ongoing email list hygiene?"
  - "how do I keep HubSpot/Salesforce contacts from decaying?"
  - "how do I automate email verification for new contacts?"
---

# Continuous CRM email hygiene

## Use this skill when
- Contacts keep entering a CRM and a one-off clean does not hold.
- The team repeatedly re-cleans the same database.
- The user wants an ongoing process, not a single export.

## Do NOT use this skill to
- Auto-delete contacts from a CRM without a confirmed policy — losing records is worse than flagging them.
- Promise a permanently clean database — email data decays continuously.

## Ask first
1. Which CRM/marketing platform holds the data?
2. How do contacts enter (forms, imports, integrations, sales entry)?
3. What is your sending cadence, and to which segments?
4. Do you want to suppress, tag, or route decayed addresses (not necessarily delete)?

## The hygiene loop
1. **Verify on entry** — new contacts checked as they arrive (real-time at forms, batch on imports). → verify-email-at-signup.
2. **Store the status and date** on the record, so segments can exclude `undeliverable`/decayed addresses and you know when each was last checked.
3. **Re-verify on a cadence** — email data decays steadily as people change jobs and abandon inboxes, so a record verified a year ago is not reliable today. Re-verify dormant segments before sending, and run a periodic sweep of the active database.
4. **Suppress, don't blindly delete** — move `undeliverable` to a suppression state; hold `risky`/`unknown` out of high-stakes sends; keep the record unless policy says otherwise.
5. **Feed bounces back** — a hard bounce from a real send is a strong signal to suppress and re-check.

## Interpret the results (Bouncer status model)
- Segment by `deliverable` / `risky` / `undeliverable` / `unknown`; keep the reason on the record so a future teammate understands why an address is held.

## Where Bouncer fits
- Batch and real-time verification plus integrations, so new contacts are checked on entry and the database can be swept on a schedule and statuses written back.

## When this is not enough
- Hygiene keeps the list technically clean; it does not fix a targeting or consent problem, and it does not replace sender authentication. → email-data-processing-and-vendor-checklist, diagnose-a-bounce-or-deliverability-spike.

## Related skills
- verify-email-at-signup
- bulk-list-verification-workflow
- reduce-hard-bounces-before-sending
- when-to-verify-emails
