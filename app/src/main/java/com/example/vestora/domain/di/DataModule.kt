package com.example.vestora.domain.di


import android.content.Context
import android.net.http.HttpResponseCache.install
import androidx.room.Room
import com.example.vestora.data.local.CartDataStore
import com.example.vestora.data.local.UserPreferencesDataStore
import com.example.vestora.data.local.dao.WishlistDao
import com.example.vestora.data.local.database.EcoMartDatabase
import com.example.vestora.data.remote.ProductApiService
import com.example.vestora.data.repositoryimplementation.AuthRepositoryImpl
import com.example.vestora.data.repositoryimplementation.CartRepositoryImpl
import com.example.vestora.data.repositoryimplementation.ProductRepositoryImpl
import com.example.vestora.data.repositoryimplementation.UserPreferencesRepositoryImpl
import com.example.vestora.data.repositoryimplementation.UserSettingsRepositoryImpl
import com.example.vestora.data.repositoryimplementation.WishlistRepositoryImpl
import com.example.vestora.domain.repositories.AuthRepository
import com.example.vestora.domain.repositories.CartRepository
import com.example.vestora.domain.repositories.ProductRepository
import com.example.vestora.domain.repositories.UserPreferencesRepository
import com.example.vestora.domain.repositories.UserSettingsRepository
import com.example.vestora.domain.repositories.WishlistRepository
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import dagger.Module
import dagger.Provides
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    // it crestes firebase object and provide to hilt in (auth repo implementation )
    // parameter have variable we provide this provider to the vm through that var

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        return FirebaseAuth.getInstance()
    }

    @Provides
    @Singleton
    fun provideAuthRepository(firebaseAuth: FirebaseAuth): AuthRepository {
        return AuthRepositoryImpl(firebaseAuth)
    }


    @Provides
    @Singleton
    fun provideFirebaseDatabase(): FirebaseDatabase {
        return FirebaseDatabase.getInstance()
    }

    @Provides
    @Singleton
    fun provideUserPreferencesDataStore(@ApplicationContext context: android.content.Context): UserPreferencesDataStore {
        return UserPreferencesDataStore(context)
    }

    @Provides
    @Singleton
    fun provideUserPreferencesRepository(userPreferencesDataStore: UserPreferencesDataStore): UserPreferencesRepository {
        return UserPreferencesRepositoryImpl(userPreferencesDataStore)
    }

    @Provides
    @Singleton
    fun provideHttpClient(): HttpClient {
        return HttpClient(OkHttp) {
            defaultRequest {
                url("https://dummyjson.com/")
            }

            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }

            install(Logging) {
                level = LogLevel.BODY
            }
        }
    }

    @Provides
    @Singleton
    fun provideProductApiService(httpClient: HttpClient): ProductApiService {
        return ProductApiService(httpClient)
    }






    @Provides
    @Singleton
    fun provideProductRepository(productApiService: ProductApiService): ProductRepository {
        return ProductRepositoryImpl(productApiService)
    }

    @Provides
    @Singleton
    fun provideEcoMartDatabase(@ApplicationContext context: Context): EcoMartDatabase {
        return Room.databaseBuilder(
            context,
            EcoMartDatabase::class.java,
            "ecomart_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideWishlistDao(database: EcoMartDatabase): WishlistDao {
        return database.wishlistDao()
    }

    @Provides
    @Singleton
    fun provideWishlistRepository(wishlistDao: WishlistDao): WishlistRepository {
        return WishlistRepositoryImpl(wishlistDao)
    }

    @Provides
    @Singleton
    fun provideCartDataStore(@ApplicationContext context: Context): CartDataStore {
        return CartDataStore(context)
    }

    @Provides
    @Singleton
    fun provideCartRepository(cartDataStore: CartDataStore): CartRepository {
        return CartRepositoryImpl(cartDataStore)
    }

    @Provides
    @Singleton
    fun provideUserSettingsRepository(database: FirebaseDatabase): UserSettingsRepository {
        return UserSettingsRepositoryImpl(database)
    }
}
