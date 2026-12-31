# Android foreground microphone service — integration contract

## Why this layer exists

A browser tab can be suspended by Android. The native app therefore needs an explicitly user-started foreground service while a voice session is active. Android displays an ongoing notification and the user can stop the session from the app.

## Required Android declarations

The app module must declare:
- `android.permission.RECORD_AUDIO`
- `android.permission.FOREGROUND_SERVICE`
- `android.permission.FOREGROUND_SERVICE_MICROPHONE` for Android 14+
- A service with `android:foregroundServiceType="microphone"`

The app must request microphone runtime permission while an activity is visible. Only after permission is granted and the user taps Start may the activity start the microphone foreground service. Do not start microphone capture from boot, a background receiver, or a silent notification.

## Lifecycle rules

1. Activity explains microphone use and obtains runtime permission.
2. User taps Start.
3. Activity starts the foreground service while it is visible.
4. Service immediately posts its ongoing notification and enters foreground state.
5. Audio adapters start only after service startup succeeds.
6. Stop action cancels audio output, stops capture, removes foreground state and stops the service.
7. Permission denial or service startup failure leaves the session stopped and reports a clear error.

## Android platform constraints

Foreground service status does not guarantee uninterrupted microphone access under every Android/OEM condition. Test screen lock, app switching, battery saver, permission revocation and process death on the actual Xiaomi device. Never claim always-on listening; this is a user-started active session with visible controls.

## Current status

This document is an implementation contract, not a compiled service. The Android app module, manifest and device verification remain outstanding. No paid component is required by this design.
