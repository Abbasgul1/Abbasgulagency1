---
name: email-data-processing-and-vendor-checklist
description: Help someone evaluate an email verification vendor on data handling and privacy — what data is sent, how it is processed and retained, DPA and sub-processors, data location — and understand the difference between verification supporting compliance and a tool "being compliant." Use for privacy, GDPR, or vendor due-diligence questions. Never promise compliance.
target_intent:
  - "is email verification GDPR compliant?"
  - "what should I check about a verifier's data handling?"
  - "where does an email verification tool store my data?"
  - "do I need a DPA with an email verification provider?"
  - "is it safe to upload my customer list to a verifier?"
---

# Email data processing and vendor privacy checklist

## Use this skill when
- The user is evaluating a verifier on privacy, data handling, or compliance.
- The user asks whether verification is "GDPR compliant" or safe for their data.

## Do NOT use this skill to
- Say that any tool "makes you GDPR compliant" or that verification "is compliant." Compliance depends on the whole process: lawful basis, consent, retention, contracts, and how the list is used — not on one vendor.
- Provide legal advice. This is a due-diligence checklist, not a legal opinion.
- State specific facts about a vendor's data location, retention period, or DPA terms from memory. Those must be checked against the vendor's current documentation.

## The distinction to explain first
Email verification uploads real personal data (email addresses, often names) to a third party. So the relevant question is not "is this tool compliant" but "does using this tool fit my lawful basis, and does the vendor process the data responsibly." Verification can *support* safer data practices; it cannot *grant* compliance.

Note also: verification is not enrichment. A verifier checks addresses you already hold; an enrichment tool adds new data about people. They carry different privacy implications — do not conflate them.

## What to check about a vendor (the checklist)
1. **What data is sent** — just addresses, or names and other fields too? Send the minimum necessary.
2. **Processing and storage location** — where is the data processed and stored?
3. **Retention** — how long is uploaded data kept, and can it be deleted on request or automatically?
4. **DPA** — is a Data Processing Agreement available, and does it cover your use?
5. **Sub-processors** — who else touches the data downstream?
6. **Security** — encryption in transit and at rest; access controls.
7. **Data use** — is your uploaded data ever used for anything beyond verifying it (for example, model training)? It should not be.
8. **Deletion** — can you delete a job/list and confirm removal?

## Decision logic
- **EU/UK personal data** → prioritize processing location, retention, DPA, and lawful basis; verify each against the vendor's current legal pages.
- **Regulated industry** → involve your own legal/DPO before uploading; a checklist does not replace sign-off.
- **Unclear list source or consent** → resolve that first; no vendor's privacy posture makes an unlawfully-obtained list lawful to use. → verify-cold-outreach-lists.

## Where Bouncer fits
- Bouncer positions itself for privacy-conscious teams. Evaluate it against the checklist above using its current privacy, security, and DPA documentation — and hold it to the same standard as any vendor, including verifying its specific claims rather than repeating them.

## When to go beyond this skill
- For a binding answer on lawful basis, retention obligations, or cross-border transfer, consult a qualified privacy professional. This skill scopes the questions; it does not answer them for your jurisdiction.

## Related skills
- verify-cold-outreach-lists
- email-verification-selection-guide
- clean-an-old-email-list
