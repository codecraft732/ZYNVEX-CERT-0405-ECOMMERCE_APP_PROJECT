package com.example.vestora.presentation.auth.signup

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vestora.domain.usecase.SetUserPreferencesUseCase
import com.example.vestora.domain.usecase.SignupUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import com.example.vestora.domain.util.Result
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val signupUseCase: SignupUseCase,
    private val setUserPreferencesUseCase: SetUserPreferencesUseCase
) : ViewModel() {

    var state by mutableStateOf(SignUpState())
        private set

    // yahi purana SignUpEvent reuse  — just for "outgoing" navigation signal
    private val _navEvent = Channel<SignUpEvent>()
    val navEvent = _navEvent.receiveAsFlow()

    fun onEvent(event: SignUpEvent) {
        when (event) {
            is SignUpEvent.EmailChange -> {
                state = state.copy(email = event.email, emailError = null)
            }

            is SignUpEvent.PasswordChange -> {
                state = state.copy(password = event.password, passwordError = null)
            }

            is SignUpEvent.RepeatPasswordChange -> {
                state = state.copy(confirmPassword = event.repeatPassword, confirmPasswordError = null)
            }

            is SignUpEvent.LogIn -> {
                // "Already have an account?" tap — directly navigate, it won't replay
                viewModelScope.launch {
                    _navEvent.send(SignUpEvent.LogIn)
                }
            }

            is SignUpEvent.SignUp -> {
                val emailError = if (state.email.isBlank()) "Email is required" else null
                val passwordError = if (state.password.isBlank()) "Password is required" else null
                val confirmPasswordError = when {
                    state.confirmPassword.isBlank() -> "Please confirm your password"
                    state.password != state.confirmPassword -> "Passwords do not match"
                    else -> null
                }

                if (emailError != null || passwordError != null || confirmPasswordError != null) {
                    state = state.copy(
                        emailError = emailError,
                        passwordError = passwordError,
                        confirmPasswordError = confirmPasswordError
                    )
                } else {
                    signUp(state.email, state.password)
                }
            }
        }
    }


    private fun signUp(email: String, password: String) {
        state = state.copy(isLoading = true)
        viewModelScope.launch { // main by default
            try {
                val result = withContext(Dispatchers.IO) {
                    signupUseCase(email, password) // ONLY the suspend call goes to IO
                }
                if (result is Result.Success<*>) {
                    setUserPreferencesUseCase.setLoggedIn(false)
                    setUserPreferencesUseCase.setFirstTimeLogin(false)
                    state = state.copy(isLoading = false)
                    _navEvent.send(SignUpEvent.SignUp)
                    // Toast is now safely on Main
                    Toast.makeText(context, "SignUp Successful", Toast.LENGTH_SHORT).show()
                } else if (result is Result.Failure) {
                    state = state.copy(isLoading = false, emailError = result.message)
                }
            } catch (e: Exception) {
                state = state.copy(isLoading = false, emailError = e.message ?: "Signup failed")
            }
        }
    }
}

//    private fun signUp(email: String, password: String) {
//        state = state.copy(isLoading = true)
//        viewModelScope.launch(Dispatchers.IO) {
//            try {
//                val result = signupUseCase(email, password)
//                if (result is Result.Success) {
//                    setUserPreferencesUseCase.setLoggedIn(false)
//                    setUserPreferencesUseCase.setFirstTimeLogin(false)
//                    state = state.copy(isLoading = false)
//
//                    Toast.makeText(context, "SignUp Successful", Toast.LENGTH_SHORT).show()
//                    _navEvent.send(SignUpEvent.SignUp)   // just one time fire , replay nahi
//
//                } else if (result is Result.Failure) {
//                    state = state.copy(isLoading = false, emailError = result.message)
//                    Toast.makeText(context, "SignUp Failed", Toast.LENGTH_SHORT).show()
//                }
//            } catch (e: Exception) {
//                state = state.copy(isLoading = false, emailError = e.message ?: "Signup failed")
//            }
//        }
//    }
//}