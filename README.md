# WhatsApp Android

Native Android MVP for WhatsApp Cloud API operations.

## Status

Android project foundation and UI shell are in place. Live Supabase reads and message sending remain disabled until backend security findings SEC-01 and SEC-02 are remediated and independently verified.

## Stack

- Kotlin
- Jetpack Compose / Material 3
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- GitHub Actions

## MVP scope

- Inbox UI
- Conversation UI
- Text-message composer
- Supabase-backed contacts/messages and realtime updates (security remediation required before enabling)

## Build

GitHub Actions builds a Debug APK on push and pull requests. Use Actions → Android APK → Run workflow to request a signed Release APK after configuring the signing secrets below.

## Release signing secrets

- `ANDROID_KEYSTORE_BASE64`
- `ANDROID_KEYSTORE_PASSWORD`
- `ANDROID_KEY_ALIAS`
- `ANDROID_KEY_PASSWORD`

Store the keystore outside the repository and add only its base64 representation as a protected Actions secret. Never commit keystore files or credentials.

## Security

Do not embed Meta access tokens, App Secrets, or Supabase service-role keys in the Android application. See [Backend Security Blockers](docs/SECURITY-BLOCKERS.md).
