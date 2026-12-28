# Abbasgulagency website launch readiness

Last reviewed: 28 December 2026

This checklist records source-level checks only. It does not certify deployment, legal compliance, accessibility conformance, search indexing or production performance.

## Current repository state

- Default branch: `main`.
- `main/index.html` is still the generic WEB STUDIO starter and contains the placeholder `hello@example.com`.
- `agency-website-rebuild/index.html` is the branded Abbasgulagency landing-page candidate.
- The branded candidate has no external script or stylesheet dependencies, no form, no privacy page/notice and no published business postal address in its source.
- The candidate uses `zackxaar778@gmail.com` as its public contact address. The connected Gmail sender identity and send-as permission have not been independently verified.
- No production URL, GitHub Pages configuration, deployment completion or live-site response has been verified.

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
4. Decide whether the branded branch should replace the generic default-branch homepage; review the branch diff and existing pull request before merging.
5. Confirm the hosting destination and deployment settings. Do not assume GitHub Pages is enabled.
6. Deploy only after the above decisions and verify the exact public URL from an external browser.
7. Test responsive rendering, keyboard operation, contrast, links, mailto behaviour, browser compatibility, page performance and basic search metadata.
8. Keep the website truthful: no invented clients, testimonials, results, awards, pricing, guarantees or local-presence claims.

## Current decision

The branded rebuild is the preferred source candidate, but it is not approved as production-ready. Keep it unmerged/unpublished until the identity, privacy, contact and deployment blockers are resolved.