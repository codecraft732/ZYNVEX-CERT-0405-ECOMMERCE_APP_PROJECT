# Fix Build Error: "The file name must end with .xml or .png"

The build error is caused by a Kotlin file (`Color.kt`) being located in the `res/drawable` directory. Android resources in the `drawable` folder must be XML or image files. Additionally, there is a PNG file in a Java source directory which should be moved or removed.

## User Review Required

> [!IMPORTANT]
> I will move `Color.kt` from `res/drawable` to the correct Kotlin package `com.example.vestora.ui.theme`. This will fix the build error.
> I will also remove `logo.png` from `src/main/java/com/example/vestora/ui/theme/` as it is already present in `res/drawable/`.

## Proposed Changes

### Build Fix & Code Organization

#### [MOVE] [Color.kt](file:///D:/AndroidProjects/zynvex/app/src/main/res/drawable/Color.kt) to [Color.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/ui/theme/Color.kt)
- Update package declaration to `com.example.vestora.ui.theme`.

#### [MODIFY] [Theme.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/ui/theme/Theme.kt)
- Update color references to use the moved colors (removing the `drawable.` prefix).

#### [DELETE] [logo.png](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/ui/theme/logo.png)
- This file is misplaced in a Kotlin source directory and is redundant since it exists in `res/drawable/`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:packageDebugResources` to verify the build error is resolved.
- Run `./gradlew assembleDebug` to ensure the whole project builds successfully.

### Manual Verification
- Verify that colors are correctly applied in the UI if a device/emulator is available (optional but recommended).
