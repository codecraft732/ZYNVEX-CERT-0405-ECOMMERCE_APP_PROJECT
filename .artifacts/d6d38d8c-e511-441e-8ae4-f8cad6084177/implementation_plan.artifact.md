# Design Update for Auth Screens

Update the UI of `SignUpScreen`, `LogInScreen`, and `ForgotScreen` to match the provided design specifications and image.

## User Review Required

> [!IMPORTANT]
> - Social icons (Google, Apple, Facebook) are not present in the project. I will use placeholder icons (e.g., circular shapes with letters or generic icons) for now. You can replace them with actual SVG drawables later.
> - The current "White" color in `Color.kt` is actually a light purple (`0xFFD0BCFF`). I will use a lighter shade of purple/pink for the text fields as requested.

## Proposed Changes

### [Component: UI Components]

#### [MODIFY] [CustomTextFeild.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/components/CustomTextFeild.kt)
- Update `CustomTextField` and `CustomPasswordTextFeild` to support:
    - Custom container colors (light purple/pink).
    - Dark text color when using light containers.
    - Red border and error text when `isError` is true.
    - Flexible styling to match the new design.

### [Component: Authentication Screens]

#### [MODIFY] [SignUpScreen.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/signup/SignUpScreen.kt)
- Add large bold "Create an account" text in white at the top.
- Update layout to position the form correctly.
- Add social login icons at the bottom.
- Implement `@Preview` for `SignUpScreen`.

#### [MODIFY] [SignUpForm.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/signup/SignUpForm.kt)
- Update field colors to light purple/pink with dark text.
- Add "OR Continue with" section.
- Add social icons (Google, Apple, Facebook) with purplish shades.

#### [MODIFY] [LogInScreen.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/login/LogInScreen.kt)
- Add large bold "Welcome Back!" text in white at the top.
- Update layout to position the form correctly.
- Add social login icons at the bottom.

#### [MODIFY] [LogInForm.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/login/LogInForm.kt)
- Update field colors to light purple/pink with dark text.
- Add "OR Continue with" section and social icons.

#### [MODIFY] [ForgotScreen.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/forgot/ForgotScreen.kt)
- Move "Forgot password?" heading to the top and increase its size.
- Ensure all elements are aligned to the top.

#### [MODIFY] [ForgotForm.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/auth/forgot/ForgotForm.kt)
- Update field colors to match the other forms.

## Verification Plan

### Automated Tests
- Build the project to ensure no compilation errors.
- Render Compose Previews for `SignUpScreen`.

### Manual Verification
- Deploy to an emulator/device to verify:
    - Text sizes and colors.
    - Field container colors and text colors.
    - Error state (red border and red text).
    - Social icons placement and appearance.
    - Responsiveness on different screen sizes.
