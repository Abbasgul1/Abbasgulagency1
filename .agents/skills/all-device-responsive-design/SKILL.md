---
name: all-device-responsive-design
description: Engineer responsive websites that adapt cleanly across phones, foldables, tablets, laptops, desktops, ultrawide displays and embedded viewports.
---
# All-device responsive design

## Mission
Build one coherent experience that adapts to the available viewport and input capabilities. Never treat a single phone and desktop screenshot as sufficient device coverage.

## Required workflow
1. Inspect the existing app, framework, layout system, assets, routes and design tokens before changing code.
2. Establish content-driven breakpoints from where the layout stops working; do not target device models with brittle fixed widths.
3. Use mobile-first CSS, fluid sizing with clamp(), min(), max() and minmax(), flexible Grid/Flexbox layouts, intrinsic sizing and sensible max-widths.
4. Support portrait and landscape, narrow phones, large phones, small/large tablets, standard laptops, desktop, ultrawide and split-screen/resized windows.
5. Handle safe-area insets, dynamic viewport units, browser chrome, virtual keyboards, notches and foldable posture where relevant.
6. Prevent horizontal overflow, clipped controls, unreadable line lengths, overlapping fixed elements and excessively stretched content.
7. Keep navigation, forms, tables, dialogs, media and complex components usable at every supported width.
8. Respect prefers-reduced-motion, zoom, text scaling and user preferences.

## Engineering rules
- Prefer relative units, fluid type scales and content-first breakpoints.
- Avoid fixed heights for content regions; use min-height and intrinsic sizing.
- Use responsive images with srcset/sizes, modern formats and appropriate object-fit.
- Do not hide essential content or functionality on smaller screens.
- Use container queries when component layout depends on its container rather than the viewport.
- Test at intermediate widths, not only named breakpoints.
- Preserve semantic HTML and logical reading/focus order.

## Acceptance checks
- No unintended horizontal scroll at supported widths.
- No overlap, truncation or inaccessible controls.
- Layout remains usable in portrait and landscape.
- Text remains readable at 200% zoom and enlarged system text.
- Navigation and primary actions remain discoverable.
- Screenshots and interaction checks cover narrow, medium, wide and ultrawide viewports.
