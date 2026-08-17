package com.example.vestora.presentation.auth.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vestora.domain.usecase.GoogleSignInUseCase
import com.example.vestora.domain.usecase.LoginUseCase
import com.example.vestora.domain.usecase.SetUserPreferencesUseCase
import com.example.vestora.domain.util.Result
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class LogInViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val setUserPreferencesUseCase: SetUserPreferencesUseCase,
    private val googleSignInUseCase: GoogleSignInUseCase
) : ViewModel() {

    var state by mutableStateOf(LoginState())
        private set

    private val _navigationEvent = MutableSharedFlow<Unit>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun onEvent(event: LogInEvent) {
        when (event) {
            is LogInEvent.Login -> {
                if (state.isLoading) return // re-entrancy guard
                if (validateInputs()) login(state.email, state.password)
            }
            is LogInEvent.EmailChange -> {
                state = state.copy(email = event.email, emailError = null)
            }
            is LogInEvent.PasswordChange -> {
                state = state.copy(password = event.password, passwordError = null)
            }
            is LogInEvent.signInWithGoogle -> {
                if (state.isLoading) return
                signInWithGoogle(event.account)
            }
            LogInEvent.ForgotPassword -> { }
        }
    }

    private fun login(email: String, password: String) {
        state = state.copy(isLoading = true)
        viewModelScope.launch {
            try {
                val result = withContext(Dispatchers.IO) {
                    loginUseCase(email.trim(), password)
                }
                handleAuthResult(result)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                state = state.copy(isLoading = false, loginError = e.message ?: "Login failed")
            }
        }
    }

    fun signInWithGoogle(account: GoogleSignInAccount) {
        state = state.copy(isLoading = true)
        viewModelScope.launch {
            try {
                val result = withContext(Dispatchers.IO) {
                    googleSignInUseCase(account)
                }
                handleAuthResult(result)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                state = state.copy(isLoading = false, loginError = e.message ?: "Google Sign-In failed")
            }
        }
    }

    // Single source of truth for success/failure handling — no duplication
    private suspend fun handleAuthResult(result: Result<String>) {
        when (result) {
            is Result.Success -> {
                // IO thread FIRST data store here
                withContext(Dispatchers.IO) {
                    setUserPreferencesUseCase.setLoggedIn(true)}
                state = state.copy(isLoading = false, loginError = null)
                _navigationEvent.emit(Unit)
            }
            is Result.Failure -> {
                state = state.copy(isLoading = false, loginError = result.message)
            }
            else -> Unit
        }
    }

    private fun validateInputs(): Boolean {
        var isValid = true
        val trimmedEmail = state.email.trim()

        if (trimmedEmail.isBlank()) {
            state = state.copy(emailError = "Email cannot be empty"); isValid = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
            state = state.copy(emailError = "Enter a valid email"); isValid = false
        }

        if (state.password.isBlank()) {
            state = state.copy(passwordError = "Password cannot be empty"); isValid = false
        } else if (state.password.length < 6) {
            state = state.copy(passwordError = "Password must be at least 6 characters"); isValid = false
        }

        return isValid
    }
}