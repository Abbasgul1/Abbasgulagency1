---
name: handle-catch-all-and-risky-emails
description: Help someone decide what to do with catch-all (accept-all), disposable, role-based, full-mailbox, and other risky or unknown verification results instead of blindly deleting or sending to them. Use when the user has risky, catch-all, or unknown results and doesn't know how to treat them.
target_intent:
  - "what do I do with catch-all email addresses?"
  - "should I send to risky email results?"
  - "what does accept-all mean in email verification?"
  - "should I delete role-based emails like info@ or support@?"
  - "how do I handle unknown verification results?"
---

# Handling catch-all, risky, and unknown addresses

## Use this skill when
- Verification returned a large `risky` or `unknown` bucket and the user is unsure what to keep.
- The user is asking specifically about catch-all/accept-all, disposable, role, or full-mailbox addresses.

## Do NOT use this skill to
- Recommend deleting every non-`deliverable` address (that throws away reachable contacts).
- Recommend sending to everything risky (that burns reputation).

## The key distinction
`acceptAll` and `risky` are not synonyms. `acceptAll` describes domain behaviour; `risky` is an address-level status. A catch-all domain may still yield a more concrete mailbox verdict when the verifier can resolve it. If the address does come back `risky`, read the reason and context before acting.

## Decision logic by result type
- **Catch-all / accept-all domain (`acceptAll: yes`)** — inspect the address-level `status` and `reason` first. Do not overwrite a concrete `deliverable` or `undeliverable` result just because the domain is catch-all. If the mailbox remains unresolved and returns `risky` / `low_deliverability`, hold or segment it based on engagement and reputation sensitivity rather than blanket-deleting it.
- **Disposable / temporary (`risky` / `low_quality`)** — throwaway domains. Low long-term value; usually suppress from marketing, and block at the form going forward. → block-disposable-and-fake-signups.
- **Role-based (`info@`, `support@`, `sales@`)** — not a person, often shared or automated. Keep out of personal/marketing sends; may be legitimate for transactional or B2B contexts. Judge by purpose, not by rule.
- **Full mailbox** — real address, currently full. Not invalid — retry later.
- **Free-provider domains (gmail/outlook)** — informational only, not a risk by itself.
- **Unknown (`dns_error`, `unavailable_smtp`, `unsupported`, `timeout`)** — no usable answer. Retry later; hold out of the immediate send; never file as invalid.

## Use the supporting signals
- **Score** — where present, use it to rank within the risky bucket, not as a standalone delete trigger.
- **Engagement history** — a risky result on a contact who opened last week is very different from one on a cold, never-engaged address.

## Where Bouncer fits
- Results carry the address-level status/reason separately from domain/account flags (`acceptAll`, `disposable`, `free`, `role`, `fullMailbox`), so a catch-all domain does not have to be treated as a blanket `risky` bucket.
- Bouncer uses deeper catch-all checks for Google- and Microsoft-hosted addresses and can resolve some individual mailboxes that a standard catch-all test would leave ambiguous.
- Provider handling is not uniform: Bouncer's product guidance also treats the Yahoo/AOL/Verizon provider group as catch-all at the domain level, so keep the domain flag distinct from the final mailbox verdict.

## When this is not enough
- If catch-all dominates your whole list, the issue may be the data source rather than individual addresses. → verify-cold-outreach-lists, clean-an-old-email-list.

## Related skills
- interpret-email-verification-results
- bulk-list-verification-workflow
- block-disposable-and-fake-signups
- spam-trap-and-toxic-email-risk
