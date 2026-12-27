---
name: frontend-quality-engineering
description: Engineer and audit polished production-ready frontend websites. Use for responsive implementation, accessibility, browser testing, performance, SEO foundations, semantic HTML, maintainable components and launch readiness.
---

# Frontend Quality Engineering

## Project inspection
Read the repository structure, package manifest, framework, routing, styling system, build scripts and existing conventions before editing. Preserve the existing stack unless the owner explicitly requests a change.

## Responsive engineering
Design for narrow phones first, then enhance for larger screens. Verify real content at multiple widths. Prevent horizontal overflow, clipped controls, unreadable line lengths and accidental layout shifts. Use fluid sizing carefully and test orientation changes.

## Accessibility
Use semantic landmarks and headings, accessible form labels, descriptive links, keyboard-operable controls, visible focus, sufficient contrast, alt text that conveys image purpose, and reduced-motion support. Never communicate important state through color alone.

## Performance
Optimize images and fonts, defer noncritical scripts, lazy-load below-fold media, minimize third-party code and avoid layout shifts. Use 3D and animation only within a measured performance budget. Keep core content and CTA usable before heavy assets finish loading.

## SEO and content foundations
Use unique page titles and descriptions, logical heading structure, descriptive URLs, canonical handling when appropriate, crawlable links, meaningful image alt text, structured data only when accurate, and clear internal linking. Do not keyword-stuff or fabricate business facts.

## Functional testing
Test navigation, menus, forms, buttons, links, validation, success/error states, responsive behavior and browser console errors. Test keyboard navigation and reduced motion. Verify external destinations and contact details.

## Release gate
Do not call a website complete until the build succeeds, key flows work, mobile and desktop have been reviewed, critical accessibility issues are addressed, and known limitations are disclosed. Never claim tests were run if they were not.
