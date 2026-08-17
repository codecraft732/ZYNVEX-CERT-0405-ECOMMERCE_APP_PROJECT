package com.example.vestora.domain.usecase

import com.example.vestora.domain.repositories.AuthRepository
import com.example.vestora.domain.util.Result
import javax.inject.Inject

class SignupUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke(
        email: String,
        password: String
    ): Result<String> {
        //  Rule 1: Email should not be empty
        if (email.isBlank()) {
            return Result.Failure("Email cannot be empty")
        }

        // Rule 2: Password should be atleast 6 char
        if (password.length < 6) {
            return Result.Failure("Password must be at least 6 characters")
        }

        // Rule 3 (optional): Email format basic check
        if (!email.contains("@") || !email.contains(".")) {
            return Result.Failure("Invalid email format")
        }


        return repository.signup(email, password)    }
}