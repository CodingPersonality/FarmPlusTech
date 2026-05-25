# GitHub Secrets Setup Guide
Go to: GitHub repo → Settings → Secrets and variables → Actions → New repository secret

─────────────────────────────────────────────────────────────────────────────
## 1. API Base URLs  (from your product flavors)
─────────────────────────────────────────────────────────────────────────────
- `BASE_URL_DEV`: https://api.dev.farmplustech.patel.com/
- `BASE_URL_STAGING`: https://api.staging.farmplustech.patel.com/
- `BASE_URL_PROD`: https://api.farmplustech.patel.com/

─────────────────────────────────────────────────────────────────────────────
## 2. Firebase
One google-services.json per flavor.
Convert each file to a single-line JSON string and paste as the secret value.
Command: `cat google-services.json | tr -d '\n'`
─────────────────────────────────────────────────────────────────────────────
- `GOOGLE_SERVICES_JSON_DEV`: <paste single-line json>
- `GOOGLE_SERVICES_JSON_STAGING`: <paste single-line json>
- `GOOGLE_SERVICES_JSON_PROD`: <paste single-line json>

Firebase App IDs (find in Firebase Console → Project Settings → Your apps)
- `FIREBASE_APP_ID_DEV`: 1:000000000000:android:xxxxxxxxxxxxxxxx
- `FIREBASE_APP_ID_STAGING`: 1:000000000000:android:yyyyyyyyyyyyyyyy

Firebase Service Account JSON for App Distribution uploads
Firebase Console → Project Settings → Service accounts → Generate new private key
Then: `cat service-account.json | tr -d '\n'`
- `FIREBASE_SERVICE_ACCOUNT_JSON`: <paste single-line json>

─────────────────────────────────────────────────────────────────────────────
## 3. Android signing keystore  (for staging + prod release builds)
Convert your .jks file to base64:
Command (macOS/Linux): `base64 -i farmplustech-release.jks | tr -d '\n'`
Command (Windows): `[Convert]::ToBase64String([IO.File]::ReadAllBytes("farmplustech-release.jks"))`
─────────────────────────────────────────────────────────────────────────────
- `KEYSTORE_BASE64`: <base64 encoded .jks file>
- `KEYSTORE_STORE_PASSWORD`: <your store password>
- `KEYSTORE_KEY_ALIAS`: <your key alias>
- `KEYSTORE_KEY_PASSWORD`: <your key password>

─────────────────────────────────────────────────────────────────────────────
## 4. Google Play
Service account for AAB upload.
Google Play Console → Setup → API access → Create service account.
Grant "Release manager" role, then download the JSON key.
Command: `cat play-service-account.json | tr -d '\n'`
─────────────────────────────────────────────────────────────────────────────
- `PLAY_SERVICE_ACCOUNT_JSON`: <paste single-line json>

─────────────────────────────────────────────────────────────────────────────
## 5. Slack  (optional but recommended)
Slack → Your workspace → Apps → Incoming Webhooks → Add to Slack.
─────────────────────────────────────────────────────────────────────────────
- `SLACK_WEBHOOK_URL`: https://hooks.slack.com/services/xxx/yyy/zzz
