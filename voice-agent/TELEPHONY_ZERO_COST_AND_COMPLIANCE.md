# Client Calling Capability — Zero-Cost and Compliance Design

## Product requirement

Abbasgulagency's voice agent is intended to support:
1. In-app spoken conversations with the owner or a client.
2. Inbound telephone answering when a lawful, available phone route exists.
3. Outbound calls to clients only when the specific call is lawful, expected and explicitly approved.

These are separate transports. The in-app Android microphone does not automatically provide telephone-network calling.

## Zero-cost boundary

The project may build and test call orchestration code without paying for a carrier. It must not claim that PSTN/mobile calls are free. Phone numbers, SIP trunks, call minutes, hosted media relays and some number verification services can charge.

Until a genuinely free route is verified, telephone-network integration stays disabled. No paid telephony account, trial, number, API or billing method may be created or activated.

## Outbound call gates

Before any real outbound call, the system must have:
- A verified business/client identity and a legitimate, publicly listed or directly supplied contact number.
- A documented reason the business is allowed to call that recipient in that country.
- Required consent or other valid legal basis where applicable, including Italian/EU and destination-country telemarketing rules.
- Checks against applicable do-not-call registers and internal suppression/opt-out lists.
- A permitted calling time in the recipient's local timezone.
- Caller identification and any required automated-call disclosure.
- Recording/transcription disabled by default; if later enabled, required notices and legal basis must be established.
- Explicit human approval of the recipient, purpose and call attempt.

A public phone number is not consent. A previous email or website enquiry is not automatically permission for an automated marketing call. Do not call sole traders or consumers where the applicable rules prohibit unsolicited marketing calls.

## Agent behaviour

At the beginning of a call, the agent must identify itself as an automated assistant acting for Abbasgulagency. It must:
- Be honest about what it can do.
- Ask whether it is a convenient time.
- Explain the purpose briefly.
- Never impersonate a human or conceal automation.
- Never invent prices, delivery dates, guarantees, client results or availability.
- Respect "do not call", "stop", "remove me" and equivalent requests immediately.
- End the call politely on request.
- Transfer to a human only where a working transfer route exists; otherwise offer a callback request without promising one.
- Record only the minimum business-relevant outcome, with appropriate privacy notice and retention controls.

## Safe development sequence

1. Build a local mock-call simulator (no telephone network, no real recipient).
2. Add a call policy gate that denies calls unless every required approval and compliance field is present.
3. Add structured call outcomes and opt-out suppression.
4. Evaluate free on-device speech components.
5. Only investigate a real inbound/outbound telephony route if its complete cost is verified as €0 and lawful operation is established.
6. Keep real outbound calls disabled until the owner explicitly approves each proposed call workflow and all legal checks pass.

## Status

This is a product and safety specification. No telephone call has been placed, no phone number has been provisioned and no telephony provider has been connected.
