# Local agency lead database

## Files

- `AgencyLeadDatabase.kt`: SQLite storage for prospect/business pipeline records and a separate suppression table.
- `AgencyPipelineReporter.kt`: reports funnel counts and counts a paying client only when a payment reference is present and the stage is payment-confirmed or later.
- `ProspectPipelinePolicy.kt`: fail-closed stage policy.

## Privacy and security

The database is stored in the Android app's private internal storage when created with an application context. Android app sandboxing is not a substitute for a complete privacy/security programme.

Do not store:
- card numbers, CVVs, bank passwords or account credentials;
- call recordings or raw audio;
- unnecessary personal contact details;
- sensitive personal data unrelated to the business service.

Use a stable internal business ID as the primary key. Before production, add a documented retention/deletion policy, export/backup protection, access controls and an appropriate privacy notice. A suppression record should be retained only as long as needed to prevent further unwanted contact and must be reviewed against applicable law.

## Current status

The SQLite classes are source code only. They are not yet wired to an Android Activity, foreground service, payment connector or lead-research source. No real leads or client records have been imported. No payment is automatically verified by this code: the payment reference must come from a trusted, verified payment system before a record is marked paid.
