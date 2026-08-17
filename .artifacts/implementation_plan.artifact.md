# Fix Firebase Authentication Logic and Navigation

The user is experiencing issues with Firebase sign-in, login, and signup. My investigation has revealed several inconsistencies in navigation, state management, and Firebase configuration.

## User Review Required

> [!IMPORTANT]
> **Firebase Configuration Mismatch**: Your `google-services.json` (Project ID: `vestora-30f59`) does not match the hardcoded Web Client ID in `GoogleSignInHelper.kt` or the Realtime Database URL in `DataModule.kt`. These will cause Google Sign-In and Database operations to fail. You should update these with values from your Firebase Console.
>
> **Signup Behavior**: Currently, `AuthRepositoryImpl` signs the user out immediately after signup, but `SignUpViewModel` marks the user as logged in in the local DataStore. I will synchronize this behavior.

## Proposed Changes

### Navigation & Screens

#### [MODIFY] [NavGraph.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/navigation/NavGraph.kt)
- Add a placeholder `HomeScreen` composable to prevent crashes when navigating to `Routes.HomeScreen`.
- Ensure `LogInScreen` is correctly initialized.

#### [MODIFY] [LogInScreen.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/login/LogInScreen.kt)
- Add `LaunchedEffect` to observe `isLoginSuccessful` and trigger the `onLogin` navigation callback.
- Remove the redundant/empty `SocialLoginSection` from the bottom of the screen (as it's already in the `LoginForm`).

#### [MODIFY] [SignUpScreen.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/signup/SignUpScreen.kt)
- Remove the redundant/empty `SocialLoginSection`.

### ViewModels & Logic

#### [MODIFY] [LogInViewModel.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/login/LogInViewModel.kt)
- Set `isLoginSuccessful = true` upon successful login or Google sign-in.
- Ensure all states are correctly reset if needed.

#### [MODIFY] [SignUpViewModel.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/signup/SignUpViewModel.kt)
- If the user is signed out after signup (as per current repo implementation), change `setLoggedIn(true)` to `setLoggedIn(false)` to keep local state consistent with Firebase.

### Configuration

#### [MODIFY] [DataModule.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/domain/di/DataModule.kt)
- Use `FirebaseDatabase.getInstance()` without the mismatched URL to use the default one from `google-services.json`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugKotlin` to ensure no new compilation errors are introduced.

### Manual Verification
- Verify navigation flow from Login to Home after successful credentials entry.
- Verify that clicking "Sign Up" leads to the signup screen and successfully registering (even if it redirects to login) doesn't cause a inconsistent "logged in" state in the splash screen.
