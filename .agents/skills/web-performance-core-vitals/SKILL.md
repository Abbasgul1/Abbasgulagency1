---
name: web-performance-core-vitals
description: Improve real-world website speed and Core Web Vitals across mobile and desktop devices and constrained networks.
---
# Web performance and Core Web Vitals

## Goals
Optimise real-user loading, responsiveness and visual stability across low-end phones, tablets and desktop devices. Use current official Core Web Vitals thresholds and measure field data when available; do not fabricate scores.

## Workflow
1. Establish a baseline with Lighthouse or equivalent lab tooling and field data such as CrUX/Search Console when available.
2. Identify the largest content element, layout shifts, long tasks, render-blocking resources and expensive third-party code.
3. Optimise image dimensions, responsive sources, compression, modern formats and lazy loading below the fold.
4. Reduce JavaScript, split code by route, defer noncritical work and avoid unnecessary hydration.
5. Improve font loading with appropriate subsets, formats, preload only for critical fonts and font-display strategies.
6. Set explicit dimensions or aspect ratios for media and dynamic content.
7. Use caching, compression and CDN delivery when available and cost-appropriate.
8. Profile on mobile CPU/network throttling as well as desktop.

## Guardrails
- Do not sacrifice accessibility, content quality or functionality for a score.
- Avoid autoplay-heavy media, oversized 3D scenes and excessive animation.
- Prefer progressive enhancement and lightweight fallbacks.
- Report measured values, device profile, date and test conditions. Never claim a performance target was achieved without evidence.
