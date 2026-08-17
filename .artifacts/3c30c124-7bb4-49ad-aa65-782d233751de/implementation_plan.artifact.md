# Implementation Plan - Fix Google Sign-In Crash

The application is crashing with a `java.lang.IllegalArgumentException: Given String is empty or null` when initializing `GoogleSignInOptions`. This occurs because the Web Client ID passed to `requestIdToken()` is either empty, null, or a placeholder value that is being interpreted as invalid.

## User Review Required

> [!IMPORTANT]
> The root cause is a missing or incomplete `google-services.json` file. The current file lacks the `oauth_client` configuration for Web Google Sign-in.
>
> To fully fix Google Sign-in functionality, you must:
> 1. Go to the [Firebase Console](https://console.firebase.google.com/).
> 2. Navigate to **Authentication** > **Sign-in method**.
> 3. Enable **Google** sign-in.
> 4. Under **Web SDK configuration**, find your **Web client ID**.
> 5. Download the updated `google-services.json` and replace the existing one in your `app/` directory, OR manually update the `default_web_client_id` in your `strings.xml`.

## Proposed Changes

### Presentation Layer

#### [MODIFY] [GoogleSignInHelper.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/utils/GoogleSignInHelper.kt)
- Add safety checks to ensure `webClientId` is not empty or equal to the placeholder before calling `requestIdToken()`.
- Add descriptive logging to help debug missing configuration issues.

---

## Verification Plan

### Manual Verification
1. Run the app and click the Google Sign-in button.
2. Verify that the app no longer crashes.
3. Check Logcat for the warning message: `"Web Client ID is missing or invalid!"`.
