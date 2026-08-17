# Fix build error: "The file name must end with .xml or .png"

The build error is caused by a Kotlin file (`Color.kt`) being located in the `app/src/main/res/drawable/` directory. Android resource directories only allow specific file types (like XML and PNG), and `.kt` files are not allowed.

## Proposed Changes

### [Component Name] UI Theme

#### [NEW] [Color.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/ui/theme/Color.kt)
Create the `Color.kt` file in the correct package `com.example.vestora.ui.theme`.

#### [DELETE] [Color.kt](file:///D:/AndroidProjects/zynvex/app/src/main/res/drawable/Color.kt)
Remove the misplaced Kotlin file from the resources directory.

#### [MODIFY] [Theme.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/ui/theme/Theme.kt)
Update `Theme.kt` to use the colors from the new `Color.kt` file, removing the `drawable.` package prefix.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:packageDebugResources` to ensure the specific error is resolved.
- Run `./gradlew assembleDebug` to ensure the project builds successfully.

### Manual Verification
- Verify in the IDE that `Color.kt` is correctly recognized and that there are no unresolved references in `Theme.kt`.
