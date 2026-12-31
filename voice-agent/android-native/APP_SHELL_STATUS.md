# Android app shell — first screen

## What exists

The Android module now has:
- Gradle Kotlin build configuration.
- A launcher Activity.
- A local SQLite-backed lead dashboard.
- A manual prospect form for business name, country code and optional website.
- A basic funnel summary showing the verified paying-client count against the target of 50.

## What this screen does not do

It does not search the web, verify a business, scrape contact details, send email, place telephone calls, create demos, issue invoices or verify payments. Prospects entered here start in the RESEARCH stage and remain unverified until a separate evidence-based workflow is implemented.

## Build status

The source and Gradle configuration have been committed, but no Gradle wrapper or Android SDK build has yet been run. This module is not yet a tested APK. Before installing anything on the owner's phone, check the available Java/Gradle/Android SDK environment and choose a phone-compatible build route that does not require paid tools.

## Next steps

1. Confirm Gradle and Android SDK availability in the phone's Termux environment.
2. Build the debug APK and resolve compiler errors.
3. Install and test the manual lead form and local persistence.
4. Add safe evidence fields and verification workflow.
5. Connect real lead research only through a permitted source and keep contact actions behind policy gates.

## Source-set correction

The Android Gradle module compiles sources under `app/src/main/java`. The app-facing copies of the prospect model, SQLite database and pipeline reporter are now placed under that source set. The earlier top-level files remain reference/test sources and are not relied on by the app module.

## Build prerequisites on Android

The owner's current Termux environment has not yet been confirmed to contain a compatible JDK, Gradle and Android SDK. Do not claim an APK build until these are verified. The Gradle plugin version requires a compatible JDK (Java 17 or newer) and Android SDK platform/build tools. Android SDK downloads can consume substantial storage and mobile data; check available space and the actual download requirements before installing. No paid tool is required, but the SDK/toolchain installation is not guaranteed to be lightweight.
