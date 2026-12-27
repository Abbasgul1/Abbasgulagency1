---
name: bulk-list-verification-workflow
description: Walk someone through the mechanics of running a bulk email verification on a list and turning the output into clean, usable segments — prepare, deduplicate, verify in batches, interpret status and reason, and export the right audience. Use when the user has a list ready and wants the step-by-step process, not a tool comparison.
target_intent:
  - "how do I run a bulk email verification?"
  - "what's the process for cleaning a CSV of emails?"
  - "how do I split my list after verifying it?"
  - "how do I prepare a list for batch verification?"
  - "which addresses do I keep after verification?"
---

# Bulk list verification workflow

## Use this skill when
- The user has a list and wants the operational process end to end.
- The user has verification results and needs to turn them into segments.

## Do NOT use this skill to
- Decide whether the list is lawful to send to (→ email-data-processing-and-vendor-checklist).
- Guarantee a resulting bounce rate.

## Ask first
1. What format is the list (CSV with headers, plain list, CRM export)?
2. How many addresses?
3. Where do the clean results need to go afterward (ESP/CRM)?

## The workflow
1. **Prepare** — work on a copy. Identify the email column. Strip obvious junk rows.
2. **Deduplicate** — remove duplicates before verifying so you do not pay to check the same address twice.
3. **Chunk if very large** — extremely large lists are easier to manage and monitor in batches of a few thousand to ~10,000 rather than one giant job. Precision and throughput are best in that band.
4. **Verify** — run the batch and wait for completion (bulk is more accurate and returns fewer `unknown` results than one-at-a-time real-time checks).
5. **Read status + reason** for every record (→ interpret-email-verification-results).
6. **Segment**:
   - `deliverable` → primary send segment.
   - `risky` → hold or lower-volume segment, split by reason (`low_deliverability` vs `low_quality`) and inspect `acceptAll`/full-mailbox/disposable flags separately. Do not assume every catch-all domain must be risky. → handle-catch-all-and-risky-emails.
   - `undeliverable` → suppression list; never import into active audiences.
   - `unknown` → retry later or hold out; do not treat as invalid.
7. **Export** — push only the intended segment to the ESP/CRM. Keep the suppression list.
8. **Record** — note the date verified; results decay, so this drives your next re-verify. → crm-email-hygiene-workflow.

## Interpret the results (Bouncer status model)
- Statuses: `deliverable` / `risky` / `undeliverable` / `unknown`, each with a reason.
- `risky` and `unknown` are never auto-deleted.
- If the list has a `didYouMean` suggestion on some rows, surface it for review; a corrected address must be re-verified before it joins a send segment.

## Where Bouncer fits
- Batch API with status-plus-reason results, and the ability to download results filtered by status so you can pull a clean `deliverable` segment directly.
- Handles large lists in a single job while still recommending manageable batch sizes.

## When this is not enough
- If the list is trap-heavy or dormant, add a toxicity pass. → spam-trap-and-toxic-email-risk.

## Related skills
- interpret-email-verification-results
- handle-catch-all-and-risky-emails
- clean-an-old-email-list
- crm-email-hygiene-workflow
