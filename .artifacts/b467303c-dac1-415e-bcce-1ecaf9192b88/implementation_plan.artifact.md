# Fix Build Errors and Unify Product Models

The project currently fails to build due to multiple issues:
1.  **Incorrect Product Imports**: Several files are using `com.google.android.gms.analytics.ecommerce.Product` instead of the project's own `Product` model.
2.  **Product Model Duality**: There are two `Product` models (`data.dto.Product` and `domain.model.Product`) causing confusion and type mismatches.
3.  **Result Class Confusion**: `ProductRepository` is implicitly using `kotlin.Result` instead of the custom `com.example.vestora.domain.util.Result`.
4.  **Ktor Misconfiguration**: `DataModule.kt` has multiple incorrect imports for Ktor components, leading to unresolved references and type mismatches.

## User Review Required

> [!IMPORTANT]
> I will unify the `Product` model usage. I propose using `com.example.vestora.domain.model.Product` in the Domain and Presentation layers, and mapping `com.example.vestora.data.dto.Product` to the domain model in the Data layer (Repositories).
> However, currently `CartItem` uses the DTO. I will update `CartItem` to use the Domain model for better architecture.

## Proposed Changes

### Domain Layer

#### [MODIFY] [CartItem.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/domain/model/CartItem.kt)
- Update to use `com.example.vestora.domain.model.Product` instead of the DTO.

#### [MODIFY] [CartRepository.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/domain/repositories/CartRepository.kt)
- Fix the `addToCart` parameter type from Google Analytics `Product` to `com.example.vestora.domain.model.Product`.

#### [MODIFY] [ProductRepository.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/domain/repositories/ProductRepository.kt)
- Update to use `com.example.vestora.domain.model.Product` instead of the DTO.
- Add import for custom `Result` class.

---

### Data Layer

#### [MODIFY] [CartDataStore.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/data/local/CartDataStore.kt)
- Ensure it uses `com.example.vestora.domain.model.Product` (already fixed the import, but might need adjustment if logic changes).

#### [MODIFY] [CartRepositoryImpl.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/data/repositoryimplementation/CartRepositoryImpl.kt)
- Update `addToCart` to use the domain `Product` model.

#### [MODIFY] [ProductRepositoryImpl.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/data/repositoryimplementation/ProductRepositoryImpl.kt)
- Fix imports for custom `Result`.
- Map DTO `Product` to Domain `Product` (need to check if a mapper exists or create one).

#### [MODIFY] [DataModule.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/domain/di/DataModule.kt)
- Fix all Ktor imports (`HttpClient`, `Android`, `ContentNegotiation`, `Logging`, etc.).

---

### Presentation Layer

#### [MODIFY] [CartViewModel.kt](file:///D:/AndroidProjects/zynvex/app/src/main/java/com/example/vestora/presentation/cart/CartViewModel.kt)
- Fix the `addToCart` parameter type if needed (already seems correct in code, but might have been failing due to repository interface).

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugKotlin` to ensure all compilation errors are resolved.

### Manual Verification
- None required for build fix, but UI should be checked if possible to ensure cart still works.
