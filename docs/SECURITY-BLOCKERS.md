# Backend Security Blockers

The Android client must not bypass these findings from the read-only Supabase audit.

## SEC-01 — Public WhatsApp data access

The audit found anonymous SELECT access on the live WhatsApp contacts and messages tables. Do not ship an APK that reads these tables directly with the public anon key while those policies remain open.

Required before enabling inbox reads:
- Remove broad anonymous access or implement an equivalent least-privilege policy.
- Provide an application identity and authorization model suitable for this client.
- Verify that one authorized operator cannot access data outside their permitted scope.
- Run negative tests using an unauthenticated client.

## SEC-02 — Public message-send endpoint

The audit found the send Edge Function callable without adequate caller authentication/authorization.

Required before enabling send:
- Add server-side caller authentication and authorization.
- Add abuse controls and rate limits.
- Validate recipient and message payload server-side.
- Ensure Meta access tokens remain server-side.
- Verify unauthorized requests are rejected.

## Release gate

Do not enable live data reads or sending in the Android app until the backend owner has remediated both findings and a fresh security review confirms the controls. Do not add Supabase service-role keys, Meta access tokens, App Secrets, or signing keystores to the Android source or APK.
