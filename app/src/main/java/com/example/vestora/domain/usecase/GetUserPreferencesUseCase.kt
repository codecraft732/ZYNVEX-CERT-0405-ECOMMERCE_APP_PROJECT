package com.example.vestora.domain.usecase

import com.example.vestora.domain.repositories.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserPreferencesUseCase @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) {

    //single line func
    fun isFirstTimeLogin(): Flow<Boolean> = userPreferencesRepository.isFirstTimeLogin
    
    fun isLoggedIn(): Flow<Boolean> = userPreferencesRepository.isLoggedIn
}
