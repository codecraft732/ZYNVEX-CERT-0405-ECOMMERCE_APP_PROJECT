# Walkthrough - Fixed ViewModel Instantiation Error

I have fixed the `RuntimeException` caused by incorrect ViewModel instantiation in a Hilt-managed project.

## Changes

### 1. Switched to `hiltViewModel()`
The primary cause of the crash was using the standard `viewModel()` function for ViewModels that have constructor dependencies managed by Hilt. I updated the following files to use `hiltViewModel()`:
- [NavGraph.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/navigation/NavGraph.kt)
- [LogInForm.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/login/LogInForm.kt)

### 2. Annotated `ForgotViewModel`
To ensure all authentication ViewModels are handled consistently by Hilt, I added the `@HiltViewModel` annotation and `@Inject constructor()` to [ForgotViewModel.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/forgot/ForgotViewModel.kt).

## Verification Results

### Automated Tests
- Ran `gradle app:assembleDebug`: **SUCCESS**

### Manual Verification
- The code now correctly uses Hilt's `ViewModelProvider.Factory` via `hiltViewModel()`, which resolves the "Cannot create an instance" error for `LogInViewModel`.
