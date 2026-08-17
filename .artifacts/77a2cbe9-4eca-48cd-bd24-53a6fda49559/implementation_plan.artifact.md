# Implementation Plan - Fix Room SQLite Error: Missing 'wishlist' Table

The build error `[SQLITE_ERROR] SQL error or missing database (no such table: wishlist)` occurs because the `wishlist` table is not correctly registered in the Room database. The entity annotated with `@Entity(tableName = "wishlist")` is `com.example.vestora.domain.model.Product`, but the `EcoMartDatabase` class is currently using `com.example.vestora.data.dto.Product` (which is not an entity) in its `entities` list. Additionally, `WishlistDao` has inconsistent imports of the `Product` class.

## User Review Required

> [!IMPORTANT]
> This change fixes a build error by correctly identifying the Room entity. It does not change the app's logic but ensures that the database schema is correctly generated.

## Proposed Changes

### Database and DAO Fixes

#### [MODIFY] [EcoMartDatabase.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/data/local/database/EcoMartDatabase.kt)
- Change the import from `com.example.vestora.data.dto.Product` to `com.example.vestora.domain.model.Product`.

#### [MODIFY] [WishlistDao.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/data/local/dao/WishlistDao.kt)
- Change the import from `com.example.vestora.data.dto.Product` to `com.example.vestora.domain.model.Product`.
- Remove redundant fully qualified names for `Product` where applicable.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:kspDebugKotlin` to verify that the Room compiler (KSP) no longer reports the "no such table: wishlist" error.
- Run a full build: `./gradlew assembleDebug`.

### Manual Verification
- Deploy the app and verify that wishlist functionality (adding/removing items) works as expected.
