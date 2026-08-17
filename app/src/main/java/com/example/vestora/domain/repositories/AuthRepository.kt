package com.example.vestora.domain.repositories

import com.google.android.gms.auth.api.signin.GoogleSignInAccount

interface AuthRepository {

    suspend fun login(email:String,password:String): com.example.vestora.domain.util.Result<String>
    suspend fun signup(email: String, password: String): com.example.vestora.domain.util.Result<String>
    suspend fun signInWithGoogle(account: GoogleSignInAccount): com.example.vestora.domain.util.Result<String>

}


