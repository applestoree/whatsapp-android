# WhatsApp Android

Native Android MVP for WhatsApp Cloud API operations.

## Status

Foundation and UI implementation is in progress. Live Supabase access and message sending remain disabled until the backend access-control findings (SEC-01 and SEC-02) are resolved and verified. This app must never contain Meta access tokens or Supabase service-role credentials.

## Planned stack

- Kotlin
- Jetpack Compose / Material 3
- Android Gradle Plugin
- GitHub Actions for Debug and signed Release APK artifacts

## MVP scope

- Inbox
- Conversation view
- Text-message composer
- Supabase-backed contacts/messages and realtime updates (blocked pending backend security remediation)

## Release signing

Configure GitHub Actions secrets before requesting a signed release build:

- `ANDROID_KEYSTORE_BASE64`
- `ANDROID_KEYSTORE_PASSWORD`
- `ANDROID_KEY_ALIAS`
- `ANDROID_KEY_PASSWORD`

The keystore must be stored securely outside the repository.
