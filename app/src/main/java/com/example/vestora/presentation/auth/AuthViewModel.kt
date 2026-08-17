package com.example.vestora.presentation.auth

import android.util.Log
import com.example.vestora.domain.model.UserPreferencesState
import com.example.vestora.domain.usecase.SetUserPreferencesUseCase
import com.example.vestora.domain.usecase.SignupUseCase
import com.example.vestora.domain.util.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vestora.domain.usecase.GetUserPreferencesUseCase
import com.example.vestora.domain.usecase.GoogleSignInUseCase
import com.example.vestora.domain.usecase.LoginUseCase
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

//@HiltViewModel
//class AuthViewModel @Inject constructor(
//    private val signupUseCase: SignupUseCase,
//    private val setUserPreferencesUseCase: SetUserPreferencesUseCase,
//    private val getUserPreferencesUseCase: GetUserPreferencesUseCase,
//    private val loginUseCase: LoginUseCase,
//    private val googleSignInUseCase: GoogleSignInUseCase
//) : ViewModel() {

    // Manage state inside the ViewModel
//    private val _uiState = MutableStateFlow(UserPreferencesState())
//    val uiState: StateFlow<UserPreferencesState> = _uiState.asStateFlow()
//
//    private val _authState = MutableStateFlow<Result<String>>(Result.Idle)
//    val authState: StateFlow<Result<String>> = _authState.asStateFlow()
//





//    fun signup(email: String, password: String) {
//        _authState.value = com.example.vestora.domain.util.Result.Loading
//        viewModelScope.launch(Dispatchers.IO) {
//            try {
//                val result = signupUseCase(email, password,)
//                _authState.value = result as com.example.vestora.domain.util.Result<String>
//                if (result is com.example.vestora.domain.util.Result.Success<*>) {
//
//                    //  Decide: auto login after signup?
//                    setUserPreferencesUseCase.setLoggedIn(true)
//                    setUserPreferencesUseCase.setFirstTimeLogin(false)
//                }
//            } catch (e: Exception) {
//                _authState.value = Result.Failure(e.message ?: "Signup failed")
//            }
//        }
//    }
//
//
//

//    fun login(email: String, password: String) {
//        _authState.value = Result.Loading
//        viewModelScope.launch() {
//            try {
//                val result = loginUseCase(email, password)
//                _authState.value = result as Result<String>
//                if (result is Result.Success<*>) {
//                    setUserPreferencesUseCase.setLoggedIn(true)
//                    setUserPreferencesUseCase.setFirstTimeLogin(false)
//                }
//            } catch (e: Exception) {
//                _authState.value = Result.Failure(e.message ?: "Login failed")
//            }
//        }
//    }
//
//
//    fun signInWithGoogle(account: GoogleSignInAccount) {
//        Log.d("com.store.ecommerceapplication.Presentation.Auth.AuthViewModel", "Starting Google sign-in for: ${account.email}")
//        _authState.value = Result.Loading
//        viewModelScope.launch(Dispatchers.IO) {
//            try {
//                val result = googleSignInUseCase(account)
//                Log.d("com.store.ecommerceapplication.Presentation.Auth.AuthViewModel", "GoogleSignInUseCase result: $result")
//                _authState.value = result as Result<String>
//                if (result is Result.Success<*>) {
//                    setUserPreferencesUseCase.setLoggedIn(true)
//                    setUserPreferencesUseCase.setFirstTimeLogin(false)
//                } else if (result is Result.Failure) {
//                    Log.e("com.store.ecommerceapplication.Presentation.Auth.AuthViewModel", "Google sign-in failed: ${result.message}")
//                }
//            } catch (e: Exception) {
//                Log.e("com.store.ecommerceapplication.Presentation.Auth.AuthViewModel", "Exception in Google sign-in: ${e.message}", e)
//                _authState.value = Result.Failure(e.message ?: "Google sign-in failed")
//            }
//        }
//    }

    // 🔹 Fix: reset state to avoid repeated navigation
//    fun resetAuthState() {
//        _authState.value = Result.Idle
//    }
//}