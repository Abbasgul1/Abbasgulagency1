---
name: 3d-website-design
description: Plan, design, implement and optimize immersive 3D websites, WebGL scenes, interactive product showcases, scroll-driven 3D storytelling and cinematic landing pages. Use Three.js, React Three Fiber or CSS 3D only when the experience benefits from depth.
---

# 3D Website Design

## Mission
Use 3D to make the product, place, process or story easier to understand and more memorable. A 3D effect is not automatically premium. It must support the visitor's task, brand story or product evaluation.

## 1. Choose the right level
- Level 0: no 3D; use strong photography and typography when that is clearer.
- Level 1: CSS depth, layered imagery and parallax.
- Level 2: lightweight interactive 3D object or product viewer.
- Level 3: scroll-linked camera movement or a short cinematic scene.
- Level 4: full immersive WebGL experience only when the brief, audience and performance budget justify it.

Choose the lowest level that achieves the goal. Never add 3D just to decorate a page.

## 2. Plan the scene
Before coding, define:
- Subject and user value.
- Scene composition, camera, scale and focal point.
- Lighting, materials, background and visual style.
- User interaction and scroll behavior.
- Asset format and licensing.
- Fallback for devices without WebGL or reduced-motion preferences.
- Performance budget and target mobile devices.

Use one signature 3D idea per page or viewport. Avoid stacking unrelated particles, glowing rings, floating text and multiple camera tricks.

## 3. Technology choice
- CSS 3D for simple transforms and layered cards.
- Three.js for custom WebGL scenes and product visualization.
- React Three Fiber / Drei when the project already uses React and scene composition benefits from React.
- GSAP for complex, choreographed scroll timelines when justified.
- Motion for UI transitions and component interaction.
Use one primary animation engine for a given animated element. Inspect the project's existing stack before adding dependencies; do not migrate frameworks without approval.

## 4. Performance engineering
- Lazy-load 3D code and assets below the fold.
- Keep canvas dimensions and device pixel ratio bounded.
- Prefer compressed GLB/GLTF, optimized textures and sensible polygon counts.
- Reuse geometries and materials; dispose resources on unmount.
- Avoid excessive transparent layers, expensive post-processing and unnecessary real-time shadows.
- Pause or reduce rendering when the scene is offscreen or the tab is inactive where feasible.
- Provide static poster or image fallback when WebGL is unavailable.
- Measure real devices; target smooth interaction on mid-range Android as well as desktop.
- Do not block core content or primary CTA while a scene loads.

## 5. Interaction and accessibility
- Provide clear controls and sensible defaults; do not require a mouse.
- Support touch and keyboard where interactions are essential.
- Never make essential information available only inside the 3D canvas.
- Respect prefers-reduced-motion; offer a static or simplified scene.
- Avoid forced scroll hijacking. Keep normal browser scrolling and navigation usable.
- Ensure sufficient contrast and visible focus outside the canvas.

## 6. Visual quality
Use intentional lighting, material response, camera framing, depth cues and restrained motion. The first frame must work as a still composition. Motion should have a purpose and a clear beginning/end. Avoid generic purple neon, random particle storms, excessive bloom and motion that competes with the content.

## 7. Scroll storytelling
Break the page into narrative beats: introduce, reveal, explain, demonstrate, resolve. Tie camera movement to meaningful content progression. Keep scroll pacing understandable and provide a non-scroll alternative for key controls. Test on touch devices and short viewports.

## 8. Validation
Test initial load, resizing, orientation changes, low-power/mobile devices, WebGL failure, reduced motion, keyboard navigation, scroll behavior, memory cleanup and fallback content. Capture desktop and mobile screenshots. Fix frame drops, layout shifts, clipping and obstructed CTAs before delivery.

## 9. Delivery
Explain the 3D concept, libraries and asset requirements, performance trade-offs, fallback behavior and known limitations. Never claim a scene is production-ready without testing on representative devices.
