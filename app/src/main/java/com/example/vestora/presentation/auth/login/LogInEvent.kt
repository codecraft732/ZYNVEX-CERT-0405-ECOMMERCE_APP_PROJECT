package com.example.vestora.presentation.auth.login

import com.example.vestora.presentation.auth.signup.SignUpEvent
import com.google.android.gms.auth.api.signin.GoogleSignInAccount

sealed interface LogInEvent {

    data class EmailChange(val email: String): LogInEvent
    data class PasswordChange(val password: String): LogInEvent
    object Login: LogInEvent
    object ForgotPassword: LogInEvent
    data class signInWithGoogle(val account: GoogleSignInAccount) : LogInEvent

}