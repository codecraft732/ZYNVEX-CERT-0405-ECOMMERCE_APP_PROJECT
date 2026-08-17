package com.example.vestora.presentation.auth.forgot

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vestora.domain.usecase.SendPasswordResetUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ForgotViewModel @Inject constructor(
    private val sendPasswordResetUseCase: SendPasswordResetUseCase
) : ViewModel() {

    var state by mutableStateOf(value = ForgotState())
        private set

//    — private, sirf ViewModel se emit ho sakta hai
    private val _uiEvent = Channel<ForgotEvent>(Channel.BUFFERED)
    val uiEvent = _uiEvent.receiveAsFlow()

    // Navigation bhi one-time Channel event — state boolean nahi
    private val _navigationEvent = Channel<Unit>(Channel.BUFFERED)
    val navigationEvent = _navigationEvent.receiveAsFlow()

    fun onEvent(event: ForgotEvent) {
        when (event) {
            is ForgotEvent.EmailChange -> {
                state = state.copy(email = event.email, emailError = null)
            }
            ForgotEvent.recover -> {
                if (state.isLoading) return // re-entrancy guard
                validateAndSendResetEmail()
            }
            ForgotEvent.LogIn -> {
                viewModelScope.launch { _navigationEvent.send(Unit) }
            }

            else -> {}
        }
    }

    private fun validateAndSendResetEmail() {
        val trimmedEmail = state.email.trim()

        if (trimmedEmail.isBlank()) {
            state = state.copy(emailError = "Email is required")
            return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
            state = state.copy(emailError = "Please enter a valid email")
            return
        }

        state = state.copy(isLoading = true, emailError = null, isEmailSent = false)

        viewModelScope.launch {
            try {
                val result = withContext(Dispatchers.IO) {
                    sendPasswordResetUseCase(trimmedEmail)
                }
                result.onSuccess {
                    state = state.copy(isLoading = false, isEmailSent = true)
                    _uiEvent.send(ForgotEvent.ShowMessage("Email sent, check and reset your password"))
                }.onFailure { exception ->
                    state = state.copy(
                        isLoading = false,
                        emailError = exception.localizedMessage ?: "Failed to send reset link"
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                state = state.copy(
                    isLoading = false,
                    emailError = e.localizedMessage ?: "Failed to send reset link"
                )
            }
        }
    }
}

