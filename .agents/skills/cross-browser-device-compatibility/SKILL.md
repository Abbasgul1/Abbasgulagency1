---
name: cross-browser-device-compatibility
description: Validate and harden websites across major browser engines, operating systems, device classes and input modes.
---
# Cross-browser and device compatibility

## Coverage
Plan compatibility for current supported versions of Chrome, Edge, Firefox and Safari, including iOS Safari, Android browsers and WebViews when relevant. Consider Windows, macOS, Linux, iOS and Android differences.

## Engineering
- Use standards-based HTML, CSS and JavaScript with progressive enhancement.
- Feature-detect capabilities instead of relying on user-agent sniffing.
- Provide fallbacks for unsupported CSS, APIs, media formats and advanced effects.
- Check font rendering, form controls, date/time inputs, sticky positioning, viewport units, scrolling and focus behavior.
- Validate file uploads, downloads, clipboard, sharing, permissions and media APIs where used.
- Handle network interruptions, denied permissions and unavailable browser features gracefully.
- Avoid browser-specific hacks unless documented and tested.

## Test matrix
Record browser, OS, viewport, input method and test outcome. Test critical user journeys in at least one browser from each major engine (Chromium, WebKit and Firefox/Gecko) where practical. Include iOS Safari and Android Chrome for mobile-critical projects. Distinguish verified support from assumed support.
