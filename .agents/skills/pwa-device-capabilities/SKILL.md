---
name: pwa-device-capabilities
description: Make web apps installable and resilient across supported mobile and desktop platforms using progressive web app capabilities.
---
# PWA and device capabilities

## Mission
Use platform capabilities only when they materially improve the experience, and keep the website fully usable when installation or an API is unavailable.

## Capabilities
- Configure a valid web app manifest, icons, theme colours, start URL and display mode.
- Add a service worker only with a clear caching and update strategy.
- Design offline states and communicate which features or data are available offline.
- Handle install prompts according to browser support; never block ordinary web use.
- Use share, clipboard, file, camera, geolocation, notifications and media APIs only when relevant, permission-based and supported.
- Explain why a permission is needed before requesting it; handle denial and revocation gracefully.
- Validate standalone display, app switching, orientation, status bars, safe areas and deep links.
- Provide secure-context requirements and graceful browser fallbacks.

## Safety and QA
Do not request permissions on page load. Do not cache sensitive user data indiscriminately. Test installation and updates on supported Android, iOS and desktop browsers, plus ordinary non-installed browser mode. Document platform-specific limitations accurately.
