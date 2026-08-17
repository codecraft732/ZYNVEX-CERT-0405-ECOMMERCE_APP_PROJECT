# Implementation Plan - Auth Flow Fixes and UI Refinement

Address input bugs where fields are not updating, resolve color inconsistencies, and refine the layout of authentication screens.

## User Review Required

> [!NOTE]
> I will unify the naming in `SignUpState` to use `confirmPassword` instead of a mix of `repeatPassword` and `confirmPassword` to prevent future bugs.

## Proposed Changes

### [Component] ViewModels (Logic Fixes)

#### [MODIFY] [LogInViewModel.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/login/LogInViewModel.kt)
- Fix `EmailChange` and `PasswordChange` handlers to correctly update the state with the new values from the events instead of re-assigning the current state values.

#### [MODIFY] [SignUpViewModel.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/signup/SignUpViewModel.kt)
- Ensure `RepeatPasswordChange` correctly maps to the state field used in the UI.

### [Component] UI Components & Forms

#### [MODIFY] [SignUpForm.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/signup/SignUpForm.kt)
- Update the "Confirm Password" field to bind to `state.confirmPassword` so typing works.
- Adjust the "Already have an account?" text and button.

#### [MODIFY] [LogInForm.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/login/LogInForm.kt)
- Refine the "Don't have an account?" row to be more compact and professional.

#### [MODIFY] [CustomTextFeild.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/components/CustomTextFeild.kt)
- Ensure `focusedBorderColor` and other colors are consistent (using `secondary` which is the blue-ish Purple).

### [Component] Screens (Layout Refinement)

#### [MODIFY] [ForgotScreen.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/forgot/ForgotScreen.kt)
- Reposition the "Forgot Password" heading to the top of the screen while keeping the form in the center.

#### [MODIFY] [SignUpScreen.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/signup/SignUpScreen.kt)
- Move the "Create an Account" heading to the start (left-aligned) or a cleaner row at the top as requested.

## Verification Plan

### Automated Tests
- Build the project to verify fixes.

### Manual Verification
- **Input Test**: Verify that text can be typed in all fields (Email, Password, Confirm Password).
- **Visual Test**: Check that "Forgot Password" header is at the top.
- **Visual Test**: Check that "Create an Account" is aligned to the start.
- **Color Test**: Verify that focus colors are consistent across all fields.
