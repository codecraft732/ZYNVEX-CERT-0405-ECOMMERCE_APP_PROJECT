package com.example.vestora.presentation.auth.forgot

sealed interface ForgotEvent {

    data class EmailChange(val email: String) : ForgotEvent
    data class ShowMessage(val message: String) : ForgotEvent
    object LogIn: ForgotEvent
    object recover: ForgotEvent

}