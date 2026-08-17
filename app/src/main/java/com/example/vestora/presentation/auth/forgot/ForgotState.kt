package com.example.vestora.presentation.auth.forgot

data class ForgotState(
    val email: String = "",
    val emailError: String? = null,
    val recover: Boolean = false,
    val isLoading: Boolean = false,
    val logIn: Boolean = false,
    val isEmailSent: Boolean = false,
)