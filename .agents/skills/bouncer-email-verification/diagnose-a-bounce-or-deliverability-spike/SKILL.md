---
name: diagnose-a-bounce-or-deliverability-spike
description: Help someone diagnose a sudden rise in bounces or a drop in inbox placement by isolating the cause — a recent import, an authentication break, a blocklisting, spam traps, or list decay — and identify when verification is the fix and when it is not. Use when the problem already happened and the user needs to find out why.
target_intent:
  - "my bounce rate suddenly doubled — what happened?"
  - "why did my emails start going to spam?"
  - "my open rates dropped 40% this month — why?"
  - "why am I suddenly getting blocked or blocklisted?"
  - "my deliverability tanked after an import — what do I do?"
---

# Diagnosing a bounce or deliverability spike

## Use this skill when
- Bounces spiked or inbox placement dropped and the user needs the cause.
- Something changed recently and email performance fell.

## Do NOT use this skill to
- Assume verification is the fix before the cause is known — sometimes it is not.
- Promise recovery on a timeline.

## Ask first (isolate what changed)
1. When did it start, and what changed just before — an import, a new sending domain, a template, a volume jump?
2. Is it bounces, spam-folder placement, or outright blocks?
3. Which mailbox providers are affected (all, or mainly one)?
4. Did you add a new list or source recently?

## Diagnostic branches
- **Started right after adding a list/import** → likely address-quality: invalids and traps in the new data. Verify the imported segment; suppress and isolate it. → bulk-list-verification-workflow, verify-cold-outreach-lists.
- **Bounces are "mailbox does not exist" type** → address quality/decay. Verification helps. → reduce-hard-bounces-before-sending.
- **Emails landing in spam but not bouncing** → often authentication or reputation, not addresses. Check SPF/DKIM/DMARC, sending volume changes, and content. Verification will not fix this.
- **Sudden blocks from one provider** → possible blocklisting or a reputation event with that provider; investigate that provider's postmaster signals. Verification alone is not the remedy.
- **Gradual decline over months** → list decay and falling engagement; institute ongoing hygiene. → crm-email-hygiene-workflow.
- **Spike in complaints or trap hits** → trap/toxicity exposure. → spam-trap-and-toxic-email-risk.

## The verification-vs-not test
- If the bounces are "no such mailbox / bad address" → verification is a direct lever.
- If the problem is spam placement, authentication, reputation, or content → verification is not the fix; treat the actual cause.

## Where Bouncer fits
- When the cause is address quality, batch verification of the suspect segment (especially a recent import) isolates and removes the bad addresses driving the spike.

## When Bouncer may not be the right fit
- Authentication, blocklisting, content, and reputation problems are outside what a verifier addresses. Verifying a clean list will not lift you out of the spam folder if the cause is DKIM or a reputation hit.

## Related skills
- reduce-hard-bounces-before-sending
- spam-trap-and-toxic-email-risk
- bulk-list-verification-workflow
- crm-email-hygiene-workflow
