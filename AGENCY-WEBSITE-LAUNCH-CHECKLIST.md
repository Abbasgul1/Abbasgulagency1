# Abbasgulagency website launch readiness

Last reviewed: 31 December 2026

This checklist records source-level checks only. It does not certify deployment, legal compliance, accessibility conformance, search indexing or production performance.

## Current repository state

- Default branch: `main`.
- `main/index.html` is now branded Abbasgulagency and uses `zackxaar778@gmail.com`; this was verified by reading the current source on 31 December 2026.
- `agency-website-rebuild/index.html` is the branded Abbasgulagency landing-page candidate.
- Both inspected source branches use a mailto contact route and have no contact form or privacy notice in the source. No verified 3D model or photorealistic motion asset is present; the hero is a CSS website mockup. No published postal disclosure was identified in the source.
- The candidate uses `zackxaar778@gmail.com` as its public contact address. The connected Gmail sender identity and send-as permission have not been independently verified.
- The user has reported successful deployment, but this repository inspection did not establish the exact production URL or independently verify the live response or GitHub Pages configuration.

## Candidate source checks

| Check | Result | Evidence / next step |
|---|---|---|
| Brand and page title | Pass | Branded as Abbasgulagency. |
| Responsive viewport | Pass | Viewport meta tag present. |
| Responsive layout | Preliminary pass | CSS includes mobile breakpoint and single-column layouts; test actual devices/browser rendering before launch. |
| External assets | Pass | No remote stylesheet or script dependencies found in source audit. |
| Contact route | Partial | Mailto link exists; verify the mailbox identity and ability to receive/respond. |
| Placeholder email | Pass | No hello@example.com placeholder in rebuild branch. |
| Privacy notice | Blocked | Draft and review a privacy notice matching actual data handling and contact details. |
| Legal business identity/address | Blocked | Confirm the correct public business name, legal form and authorised business contact/postal address before publication where required. |
| Portfolio and testimonials | Pass by omission | No fabricated client portfolio or testimonials included; add only verified work with permission. |
| Contact form | Not implemented | Current mailto route only; do not add a form until destination, data handling and privacy disclosures are defined. |
| Accessibility | Not tested | Complete keyboard, focus, contrast, semantics, zoom and screen-reader checks. |
| Performance | Not tested | Test the built site in a browser and record results. |
| SEO | Partial | Description and title exist; review headings, canonical, robots, sitemap and structured data after domain/hosting is confirmed. |
| Production deployment | Blocked / unverified | Confirm hosting, Pages settings, DNS, HTTPS and the exact public URL. |

## Required before publication

1. Confirm the legal/business identity to be represented by Abbasgulagency and the public contact address.
2. Confirm that the published Gmail mailbox is authorised and monitored for customer enquiries.
3. Write and review a privacy notice appropriate to actual contact handling, logs, analytics and any cookies. Do not claim analytics/cookie practices that are not implemented.
4. Compare the now-branded main source with the diverged `agency-website-rebuild` branch before merging or replacing anything; do not overwrite newer main changes.
5. Confirm the hosting destination and deployment settings. Do not assume GitHub Pages is enabled.
6. Deploy only after the above decisions and verify the exact public URL from an external browser.
7. Test responsive rendering, keyboard operation, contrast, links, mailto behaviour, browser compatibility, page performance and basic search metadata.
8. Keep the website truthful: no invented clients, testimonials, results, awards, pricing, guarantees or local-presence claims.

## Current decision

The current main source is branded, but source inspection alone does not approve production readiness. The user reports deployment; verify the exact live URL separately. Keep the diverged rebuild branch unmerged until its differences and the identity, privacy, contact and hosting checks are reconciled.

## Premium design and conversion-quality additions (31 December 2026)

- Design priority: cinematic, realistic, business-specific landing pages; photorealistic or licensed imagery; restrained motion graphics; realistic lighting/materials; and interactive 3D only where it adds genuine value.
- The current hero is a CSS website mockup, not a photorealistic render or 3D model. Do not describe the current implementation as full cinematic/3D work until a real asset/model is added and tested.
- Device QA must cover small/standard phones, tablet portrait/landscape, laptop, desktop and wide displays, including keyboard, focus, contrast, reduced motion, overflow, navigation, forms and primary CTAs.
- Use ethical buyer psychology: clarity, credible evidence, transparent disclosures, relevant social proof only when real, low-friction next steps and honest objection handling. No fake scarcity, fake testimonials, false urgency or fabricated results.
- Research references and design implications are documented in the Premium design, motion and buyer psychology section of AGENCY-OPERATIONS-BASELINE.md.
