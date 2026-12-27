---
name: b2b-lead-enrichment-deduplication
description: Enrich business prospect records with relevant firmographics, preserve source provenance, resolve duplicates and maintain clean CRM-ready data.
---
# B2B lead enrichment and deduplication

## Enrichment principles
Add only fields needed to qualify and serve the business prospect: legal/trading name, business category, location, official domain, public business contact route, service signals, website-gap evidence and source confidence.

## Matching and deduplication
- Normalise business names, domains, phone formats and addresses.
- Use official domain plus location as strong matching keys; account for branches and franchises.
- Merge only when identity is sufficiently certain.
- Preserve alternate trading names and branch records where they represent distinct locations.
- Keep a source log and never overwrite stronger evidence with weaker scraped data.
- Flag conflicts for manual review instead of guessing.

## Data quality
Track completeness, freshness, accuracy confidence, duplicate rate, hard-bounce rate and qualification rate. Delete or suppress data when no longer needed or when required by applicable law or an opt-out.

## Output
Provide a clean CSV/CRM-ready schema, a separate review queue for uncertain matches, and a concise quality report. Do not fabricate enrichment fields.
