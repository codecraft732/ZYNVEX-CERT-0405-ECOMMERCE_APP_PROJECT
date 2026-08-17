# Fix LogInViewModel Instantiation Error

The application is failing with a `RuntimeException` when trying to create an instance of `LogInViewModel`. This is because `LogInViewModel` (and `SignUpViewModel`) are Hilt-managed ViewModels with constructor dependencies, but they are being instantiated using the standard `viewModel()` function. When using Hilt with Compose Navigation, `hiltViewModel()` must be used to ensure Hilt can provide the necessary dependencies.

## Proposed Changes

### [Component Name] Navigation & ViewModels

#### [MODIFY] [NavGraph.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/navigation/NavGraph.kt)
- Update imports to include `androidx.hilt.navigation.compose.hiltViewModel`.
- Replace `viewModel()` with `hiltViewModel()` for `LogInViewModel`, `SignUpViewModel`, and `ForgotViewModel`.

#### [MODIFY] [LogInForm.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/login/LogInForm.kt)
- Update imports to include `androidx.hilt.navigation.compose.hiltViewModel`.
- Replace `viewModel()` with `hiltViewModel()` inside `LoginForm`.

#### [MODIFY] [ForgotViewModel.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/forgot/ForgotViewModel.kt)
- Add `@HiltViewModel` annotation and `@Inject constructor()` to `ForgotViewModel` for consistency with other ViewModels and to support `hiltViewModel()`.

## Verification Plan

### Manual Verification
- Deploy the app to a device/emulator.
- Navigate to the Login screen and verify that it no longer crashes.
- Navigate to Sign Up and Forgot Password screens to ensure they also work correctly.
