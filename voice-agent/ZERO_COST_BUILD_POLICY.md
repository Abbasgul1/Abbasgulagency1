# Abbasgulagency Voice Agent — Strict Zero-Cost Build Policy

## Non-negotiable budget rule

The project must remain at **€0 in new spending** unless the owner explicitly changes this rule. Do not start a trial that requires payment details, subscribe, rent infrastructure, buy a domain, purchase credits, or enable a metered API.

## Allowed development resources

- Open-source software with a licence suitable for the intended use.
- Tools already installed on the owner's Android phone.
- Local inference on the owner's device.
- Existing GitHub repository and free GitHub features, within their current limits.
- Android platform speech services already available on the device, after clearly explaining that availability, language quality, offline operation and privacy behaviour vary by device and provider.
- Free documentation and public test assets whose licences permit use.

A service is not considered zero-cost merely because it has a free tier. Before relying on it, check whether the required feature, usage volume, account, hosting, storage or runtime is actually free and whether a payment method is required.

## Prohibited without explicit approval

- Paid LLM, speech-to-text, text-to-speech or realtime audio APIs.
- Paid hosting, VPS, cloud GPU/CPU, databases or monitoring.
- Paid telephony, SIP trunks, virtual numbers, SMS or carrier minutes.
- Paid app-store accounts, certificates, domains, plugins or subscriptions.
- Any automatic upgrade, paid trial conversion or usage that can generate a bill.

Never put API keys, passwords, private customer data or credentials in the Android app, browser code or public repository.

## Technical implications

- Prefer local processing, but do not claim that speech recognition or synthesis is offline until verified on the actual phone.
- The current Qwen2.5 0.5B local model is an experimental backend; it is not evidence of production-quality conversation.
- The current browser prototype is not a native Android foreground service and is not full-duplex voice.
- Android-only development must be assessed against the actual device's CPU, memory, heat, battery and Android restrictions.
- If a required feature cannot meet quality or reliability expectations at €0, document the limitation and keep it disabled rather than quietly introducing a paid dependency.

## Telephony and customer safety

- Do not place outbound calls as part of this zero-cost build.
- Do not claim that open-source code makes phone calls free; carrier and number charges may still apply.
- Inbound telephone support is out of scope until a genuinely free, lawful and technically verified route exists.
- Keep opt-out, privacy, recording disclosure, human handoff and recipient-specific legal checks as mandatory gates.

## Required reporting

For each milestone, report separately:
1. Code added or changed.
2. Tests actually run and their results.
3. What has been verified on the owner's Android phone.
4. What remains untested or unavailable.
5. Any cost exposure (must be €0 for this project).

A commit is not a successful device test. A browser demo is not a native app. A local voice session is not telephone service.
