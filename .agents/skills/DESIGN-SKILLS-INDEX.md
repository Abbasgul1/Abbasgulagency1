# Premium Website & 3D Design Skills

This repository now includes additional design skills for bespoke themes, premium website craft and immersive 3D experiences.

## Imported MIT-licensed skills
- `bexa` — general professional frontend design.
- `bexa-landing` — agency-grade, conversion-focused landing pages.
- `bexa-motion` — motion design, animation and Three.js/WebGL techniques.
- Source: [Bexa Frontend Design Skills](https://github.com/BekhruzTursunboev/Bexa-professional-frontend-design-skills-for-ai-agents)
- License: `bexa-LICENSE`.

## Agency-specific skills
- `premium-website-design` — bespoke premium websites and design craft.
- `website-theme-systems` — brand themes, palettes, typography, tokens and reusable component systems.
- `3d-website-design` — Three.js/WebGL, product showcases, scroll storytelling and mobile performance.
- `frontend-quality-engineering` — responsive, accessible, SEO-aware and tested frontend delivery.

## How to apply them
For a standard business website, combine `premium-website-design`, `website-theme-systems` and `frontend-quality-engineering`. For cinematic or interactive 3D work, add `3d-website-design` and `bexa-motion`. For a conversion-focused landing page, add `bexa-landing`.

Always inspect the actual client, content, audience and existing code before choosing a direction. These skills are design guidance, not permission to copy other websites, reuse unlicensed assets, add paid services, or publish to a client's production site without authorization.

## All-device optimisation skills
- `all-device-responsive-design` — fluid, content-driven layouts for phones, foldables, tablets, laptops, desktops and ultrawide screens.
- `mobile-first-website-optimization` — mobile usability, touch targets, forms, safe areas and constrained-network performance.
- `tablet-desktop-ultrawide-optimization` — tablet, hybrid, laptop, desktop and ultrawide layout engineering.
- `cross-browser-device-compatibility` — browser-engine, operating-system and WebView compatibility checks.
- `touch-keyboard-accessibility` — touch, mouse, trackpad, keyboard and assistive-technology interaction.
- `web-performance-core-vitals` — real-world loading, responsiveness, visual stability and performance measurement.
- `pwa-device-capabilities` — installability, offline behavior and permission-based device APIs.

For every delivery, combine the responsive, accessibility, compatibility and performance skills. Add mobile-first and tablet/desktop guidance for the target audience; use PWA capabilities only when they genuinely benefit the project. Verify behavior across representative viewport sizes, browsers and input methods before calling the site device-optimised.

## Business discovery, lead generation and outreach skills
- `local-business-discovery` — discover active local businesses through lawful public sources.
- `website-gap-audit` — verify no official website versus weak, broken or uncertain website status.
- `ethical-b2b-prospect-list-building` — define the ICP, build evidence-backed prospect batches and control quality.
- `business-contact-verification` — identify appropriate public business contact routes and handle verification/bounces.
- `b2b-lead-enrichment-deduplication` — enrich company records, resolve duplicates and preserve provenance.
- `b2b-outreach-compliance` — jurisdiction-aware checks for EU, UK and US business outreach.
- `lead-scoring-and-outreach-personalization` — rank prospects by evidence and prepare relevant individual outreach.

Recommended agency workflow:
`local-business-discovery` → `website-gap-audit` → `ethical-b2b-prospect-list-building` → `business-contact-verification` → `b2b-lead-enrichment-deduplication` → `lead-scoring-and-outreach-personalization` → `b2b-outreach-compliance`.

These skills are designed for a free-first, evidence-led workflow. They do not authorise paid data providers, bulk scraping, mass unsolicited email, phone calls, or bypassing source terms. Verify applicable law and source permissions for each geography before contacting prospects.

## Award-caliber website creation and independent visual QA
Imported from `juliobsz/skills` under its MIT license; source license is preserved as `awwwards-MIT-LICENSE`.

- `awwwards/SKILL.md` — `/awwwards`: creative direction, distinctive concepts, brand-specific art direction, typography, layout, motion, WebGL, real content, SEO, accessibility, performance and browser-verified delivery.
- `awwwards/references/` — full design, stack, motion, WebGL, content and quality reference library.
- `awwwards/scripts/` — browser audit, screenshot, font and local serving helpers.
- `jury/SKILL.md` — `/jury`: independent website scoring and evidence-based fix prioritisation.
- `jury/references/` and `jury/scripts/` — scoring rubric, calibration and browser audit tooling.

Prerequisites for the upstream workflows include Node.js 22.20+ for the skills CLI (helper scripts require Node 20+), Playwright and axe-core for browser screenshots/accessibility checks, and a model that can inspect screenshots. Deployment accounts are only needed if deployment is requested. These files are installed in this repository; they are not globally installed on every coding agent or device.

## Email operations, deliverability and website-demo outreach
The following two MIT-licensed skill libraries were imported with their original licence notices:
- `email-skills/` from `chunkydotdev/email-skills` — 26 lifecycle skills covering diagnostics, SPF/DKIM/DMARC, provider setup, sender reputation, warmup, inbox placement, cold outreach, sequences, copywriting, HTML email, spam-filter avoidance, compliance, suppression, bounce handling, rate limits, monitoring, webhooks, replies and inbox security.
- `claude-outreach/skills/` from `emelia-io/claude-outreach` — 17 B2B outreach skills covering ICP, lead sourcing, filtering, enrichment, email finding and verification, offer design, personalisation, sequencing, deliverability, campaign launch, reply handling and campaign audit.
- Licence files: `email-skills-MIT-LICENSE` and `claude-outreach-MIT-LICENSE`.

Agency-specific workflow skills:
- `website-demo-outreach` — create a tailored, verified demo for a qualified business and prepare a relevant invitation.
- `email-campaign-volume-guardrails` — govern volume, recipient eligibility, pacing, suppression and stop conditions.

Important operating notes:
- The Emelia campaign integration requires an Emelia account/API or MCP connection to actually launch campaigns. Without it, the imported skills are procedural guidance/dry-run only; no paid account was connected.
- Email verification cannot guarantee zero bounces or inbox placement. Unknown/catch-all and risky addresses should be held or excluded; hard bounces are permanently suppressed.
- Do not use bulk sending to bypass provider limits or applicable law. Keep the existing agency limit of up to three individually verified, lawful initial outreach messages per daily run unless explicitly changed, and only increase within legal, provider and reputation limits.
- For agency demos, create private or unlisted concept previews, verify the URL, and never publish to a prospect's production website without agreement.


## Additional website quality and email verification skills (27 Dec 2026)

Imported additional MIT-licensed upstream skills with their licence notices preserved:

- `website-standards-auditor/` from `Abhishek-Chougule/website-standards-auditor` — full two-phase audit workflow for engineering, SEO/GEO/AEO, structured data, accessibility, performance, compliance and technical website standards. Includes its supporting references, audit scripts and selected templates. Licence: `website-standards-auditor-MIT-LICENSE`.
- `web-quality-skills/` from `addyosmani/web-quality-skills` — six focused skills: `web-quality-audit`, `performance`, `core-web-vitals`, `accessibility`, `seo` and `best-practices`. Includes the selected measurement, RUM, WCAG, security, structured-data and metric references. Licence: `web-quality-skills-MIT-LICENSE`.
- `bouncer-email-verification/` from `bouncer-admin/email-verification-skills` — 13 email verification playbooks for list hygiene, catch-all/risky results, hard-bounce prevention, spam-trap risk, privacy/vendor checks, verification timing and interpreting results. Licence: `bouncer-email-verification-MIT-LICENSE`.

Operational notes:
- The Bouncer collection is primarily decision guidance; it does not include a live verification API or provide free mailbox verification. A separate service would be needed for actual SMTP/provider checks, and no paid service has been connected.
- Verification does not establish lawful permission to contact someone, guarantee zero bounces, or guarantee inbox placement. Check lawful basis and applicable EU/UK/US rules independently.
- Keep hard bounces suppressed, hold unknown/catch-all addresses, and never bypass provider limits or suppression lists.
- Website auditor scripts and web-quality workflows require compatible Python/browser tooling where indicated. Missing optional tooling must be reported rather than simulated.
