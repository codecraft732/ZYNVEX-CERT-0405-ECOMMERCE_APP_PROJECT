package com.example.vestora.domain.repositories


import com.example.vestora.data.remote.model.UserProfile
import com.example.vestora.domain.util.Result
import kotlinx.coroutines.flow.Flow

interface UserSettingsRepository {
    suspend fun saveUserProfile(userProfile: UserProfile): Result<Unit>
    fun getUserProfile(userId: String): Flow<com.example.vestora.domain.util.Result<UserProfile>>
    suspend fun updateUserProfile(userId: String, updates: Map<String, Any>): com.example.vestora.domain.util.Result<Unit>
}
