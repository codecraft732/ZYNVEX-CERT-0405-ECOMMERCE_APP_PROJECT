package com.example.vestora.domain.usecase

import com.example.vestora.domain.repositories.AuthRepository
import com.example.vestora.domain.util.Result
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val repository: AuthRepository) {

    suspend operator fun invoke(email:String,password:String):Result<String>{

        return  repository.login(email,password)
    }
}