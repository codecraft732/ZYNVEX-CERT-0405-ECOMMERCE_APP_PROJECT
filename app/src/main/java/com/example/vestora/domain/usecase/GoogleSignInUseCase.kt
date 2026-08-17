package com.example.vestora.domain.usecase

import com.example.vestora.domain.repositories.AuthRepository
import com.example.vestora.domain.util.Result
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import javax.inject.Inject

class GoogleSignInUseCase @Inject constructor(private val repository: AuthRepository) {

    suspend operator fun invoke(account: GoogleSignInAccount): Result<String> {
        return repository.signInWithGoogle(account)
    }
}
