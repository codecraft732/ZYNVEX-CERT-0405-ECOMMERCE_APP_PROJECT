package com.example.vestora.domain.repositories

import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {


    val isFirstTimeLogin: Flow<Boolean>
    val isLoggedIn: Flow<Boolean>

    //to set above variable in setprefusecase we created these fun
    suspend fun setFirstTimeLogin(isFirstTime: Boolean)
    suspend fun setLoggedIn(isLoggedIn: Boolean)
}
