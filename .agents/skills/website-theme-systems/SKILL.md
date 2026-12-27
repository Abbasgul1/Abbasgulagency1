---
name: website-theme-systems
description: Create, select, customize and maintain cohesive premium website themes and design systems. Use when choosing a visual theme, building theme variants, defining tokens, typography, color palettes, component libraries, page templates or a reusable website design system.
---

# Website Theme Systems

## Core principle
A theme is a coherent visual and interaction system, not a prebuilt page. Every client gets a tailored design language and page composition. Reuse engineering foundations, not identical visual outcomes.

## Theme discovery
Identify business category, customer expectations, brand personality, content density, imagery, accessibility needs, conversion goal and technical stack. Select a theme direction based on those inputs.

## Theme families
Use these as creative directions, adapting each to the client:
- Luxury editorial: restrained palette, refined serif display type, generous space, precise photography.
- Modern minimal: quiet surfaces, crisp sans-serif type, strong grid, subtle borders.
- Architectural / industrial: structural geometry, bold type, material textures, strong photography.
- Boutique hospitality: immersive imagery, warm neutrals, tactile details, clear booking/contact path.
- Professional services: calm authority, readable hierarchy, proof and clear service navigation.
- Creative studio: expressive typography, asymmetry, art-directed color and meaningful motion.
- Technology / product: precise information architecture, product demonstrations, technical credibility.
- Premium ecommerce: product-first imagery, clear variants, trust, accessible purchase flow.

Do not force a family when it conflicts with the brand. Do not copy another site's distinctive expression.

## Design tokens
Define and document:
- Color: canvas, surface, elevated surface, primary text, secondary text, border, brand, accent, states.
- Typography: display, heading, body, label, mono (only if useful), sizes, weights, line heights and letter spacing.
- Layout: max content widths, columns, gutters, spacing scale, breakpoints and section spacing.
- Shape: radii, borders, shadows and image treatments.
- Motion: duration, easing, distance, reduced-motion behavior.
- Components: navigation, buttons, forms, cards, menus, footer, accordions and calls to action.

Use CSS variables or the project's existing token mechanism. Avoid hard-coded one-off values where a token is appropriate.

## Theme variants
When a client has no brand system, propose 2–3 genuinely distinct directions before implementation when the choice materially affects the result. Explain the audience fit, mood, palette, typography and trade-offs. Once approved, maintain one coherent system; do not combine unrelated themes.

## Component and page templates
Create flexible components with clear variants and content slots. A component should support the design without imposing the same layout on every page. Templates are structural starting points only: rewrite copy, imagery, hierarchy and section order for each business.

## Responsive rules
Specify breakpoints based on content, not device labels alone. Reflow navigation, grids, typography, media and interactions deliberately. Avoid horizontal overflow, tiny tap targets and desktop-only hover behavior.

## Quality assurance
Check token consistency, contrast, focus visibility, keyboard operation, touch targets, responsive layouts, content overflow, image crops, form states and reduced motion. Verify that every page looks like part of the same brand while still serving its own content purpose.

## Handoff
Document theme name, rationale, tokens, fonts and licenses, component variants, responsive rules and any unresolved content placeholders. Do not use fonts, photos, illustrations or UI assets without appropriate usage rights.
