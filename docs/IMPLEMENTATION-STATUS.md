# Implementation Status v1.0

## Implemented in this branch
- Native Android project foundation (Kotlin, Compose, Material 3).
- Inbox and conversation UI shells.
- Repository contract for inbox, message history, and text send.
- Explicit backend security gate and user-facing disabled state.
- GitHub Actions workflow for Debug APK and optional signed Release APK.
- Release signing via GitHub Actions secrets only.
- Unit test baseline.

## Intentionally blocked
Live Supabase integration and send operations are not enabled. The latest Supabase audit identified public access to WhatsApp contacts/messages and an unauthenticated send endpoint. No production database or Edge Function changes are authorized in this Android implementation.

## Release secrets
- ANDROID_KEYSTORE_BASE64
- ANDROID_KEYSTORE_PASSWORD
- ANDROID_KEY_ALIAS
- ANDROID_KEY_PASSWORD

A signed release build cannot succeed until all four secrets are configured in the repository.
