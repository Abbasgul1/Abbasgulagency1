# Abbasgulagency — Client Project Delivery Kit

This reusable kit is for projects only after a customer has agreed to a written scope. It is an internal working template, not an offer, quote, contract, or promise of delivery.

## 1. Project intake brief

**Customer / legal business name:** [confirm]
**Primary contact and authorised role:** [confirm]
**Customer website / domain:** [verify]
**Project owner at Abbasgulagency:** [assign]
**Date and source of enquiry:** [record]

### Business and audience
- What does the business sell or provide?
- Which locations or service areas does it serve?
- Who are its primary customers?
- What is the main action visitors should take?
- What differentiates the business, based on customer-approved facts?

### Project objectives
- Primary business outcome: [customer-defined]
- Secondary outcomes: [customer-defined]
- Current website or digital presence: [verified]
- Evidence of the problem/opportunity: [source or customer statement]

### Agreed deliverables
| Item | Agreed detail |
|---|---|
| Pages and page purpose | [list] |
| Features and integrations | [list] |
| Content supplied by customer | [list] |
| Images, logos and asset rights | [customer-supplied / licensed / original] |
| Languages and locales | [list] |
| Responsive breakpoints | Mobile, tablet, desktop |
| Accessibility target | [agree applicable standard and scope] |
| SEO foundations | [titles, descriptions, headings, sitemap, robots, schema if agreed] |
| Forms and data handling | [fields, destination, privacy notice, retention, access] |
| Hosting and domain | [customer-owned account and responsibility] |
| Analytics / tracking | [only if agreed and lawful] |

### Commercial and approval record
- Scope version and date: [version]
- Price and currency: [only after explicit agreement]
- Payment milestones: [only after explicit agreement]
- Timeline and dependencies: [only after explicit agreement]
- Revision allowance: [agree]
- Change-request process: [agree]
- Customer approval evidence: [email / signed scope / other]
- No-cost / paid third-party dependencies: [confirm; no spending without approval]

## 2. Scope acceptance checklist

Do not start production work until each required item is resolved and the customer has explicitly agreed.

- [ ] Correct contracting business and authorised customer contact identified.
- [ ] Objectives and target audience recorded.
- [ ] Every page and feature is listed and described.
- [ ] Content, images, trademarks and licences have clear owners and usage rights.
- [ ] Form destinations, personal-data handling and privacy responsibilities are agreed.
- [ ] Domain, hosting, DNS, accounts and access responsibilities are clear.
- [ ] Accessibility, browser and responsive expectations are defined.
- [ ] SEO, analytics and third-party integrations are included or excluded explicitly.
- [ ] Price, currency, payment milestones and any taxes/fees are agreed in writing.
- [ ] Delivery dates and customer dependencies are agreed in writing.
- [ ] Revisions, change requests, maintenance and post-launch support are defined.
- [ ] Launch approval and handover responsibilities are documented.
- [ ] No unapproved costs or subscriptions are required.
- [ ] Customer approval is saved in the private project record.

## 3. Build plan

1. **Discovery** — reconcile customer requirements, content, audience, assets, legal notices and technical constraints.
2. **Information architecture** — agree sitemap, page hierarchy, navigation and conversion paths.
3. **Design direction** — define brand use, typography, spacing, colour, imagery and responsive behaviour. Present a reviewable concept before implementation if in scope.
4. **Implementation** — build only the agreed pages and features; use accessible semantic structure and maintainable components.
5. **Content integration** — use customer-approved facts and licensed/original assets. Mark placeholders clearly.
6. **Functional integration** — implement agreed forms, booking/contact routes and integrations; do not expose secrets in client-side code.
7. **Quality assurance** — complete the checklist below, record defects and retest fixes.
8. **Customer review** — share a review build and record feedback against the agreed scope.
9. **Approval and launch** — launch only after explicit customer approval and confirmation of domain/hosting ownership and access.
10. **Handover** — provide agreed source, assets, account/access guidance and support boundaries.

## 4. Quality assurance checklist

### Content and correctness
- [ ] Business name, address, service area, hours and contact details match customer-approved facts.
- [ ] No invented testimonials, awards, guarantees, pricing, credentials or performance claims.
- [ ] Spelling, grammar, links and calls to action reviewed.
- [ ] All placeholder content removed or clearly marked for customer completion.

### Responsive and browser
- [ ] Test narrow mobile, standard mobile, tablet, laptop and wide desktop.
- [ ] No horizontal overflow, clipped content or unusable navigation.
- [ ] Buttons and touch targets are usable on mobile.
- [ ] Test current Chrome, Firefox, Safari and Edge where available.

### Accessibility
- [ ] Semantic landmarks and logical heading hierarchy.
- [ ] Keyboard navigation and visible focus.
- [ ] Labels and accessible names for controls.
- [ ] Meaningful alt text; decorative images have empty alt text.
- [ ] Colour contrast checked.
- [ ] Reduced-motion preference respected where animation exists.
- [ ] Errors and status messages are understandable.

### Functionality and security
- [ ] Navigation, external links, forms and CTAs tested.
- [ ] Form submissions reach only the agreed destination.
- [ ] Input validation and error states work.
- [ ] No secrets, API keys or private data in client-side source.
- [ ] HTTPS and secure hosting settings confirmed where available.
- [ ] Third-party scripts and integrations match the agreed scope.

### Performance and search
- [ ] Images sized and compressed appropriately.
- [ ] Avoid unnecessary scripts, fonts and dependencies.
- [ ] Page titles and meta descriptions are accurate.
- [ ] Canonical, sitemap and robots settings reviewed where applicable.
- [ ] Structured data only reflects verified facts.
- [ ] Core pages are crawlable as intended.

### Final approval
- [ ] Defects logged and fixed or explicitly accepted.
- [ ] Final review URL opened and verified.
- [ ] Customer approval recorded before production publication.
- [ ] Rollback / recovery path understood.

## 5. Handover checklist

- [ ] Final approved website URL and publication date.
- [ ] Source repository or export delivered as agreed.
- [ ] Design files, original assets and licence notes delivered as agreed.
- [ ] Domain, hosting, DNS and account ownership explained.
- [ ] Credentials transferred securely; no passwords in public repository or email body.
- [ ] Form destinations, integrations and data flows documented.
- [ ] Backup and restore approach documented where supported.
- [ ] Known limitations and outstanding customer actions listed.
- [ ] Maintenance, updates, support boundaries and third-party renewal responsibility stated.
- [ ] Customer confirms receipt and acceptance.
- [ ] Payment status updated only against actual payment evidence.

## 6. Project status values

Use consistent statuses in the private tracker:

`ENQUIRY` → `DISCOVERY` → `SCOPE_DRAFT` → `AWAITING_CUSTOMER_APPROVAL` → `SCOPE_AGREED` → `IN_PROGRESS` → `QA` → `CUSTOMER_REVIEW` → `APPROVED` → `HANDOVER` → `PAID`

Separate terminal/hold states: `NOT_PROCEEDING`, `ON_HOLD`, `BLOCKED`, `CANCELLED`.

Never mark a project `SCOPE_AGREED`, `PAID`, `APPROVED` or `LIVE` without corresponding evidence.
