package com.example.vestora.presentation.auth.login

import android.content.Intent
import android.app.Activity
import android.util.Log
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException

@Composable
fun rememberGoogleSignInLauncher(
    onEvent: (LogInEvent) -> Unit,
    onError: (String) -> Unit
): ManagedActivityResultLauncher<Intent, ActivityResult> {

    return rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        Log.d("LoginScreen", "Google Sign-In result code: ${result.resultCode}")

        when (result.resultCode) {
            Activity.RESULT_OK -> {
                val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
                try {
                    val account = task.getResult(ApiException::class.java)
                    if (account?.idToken != null) {
                        onEvent(LogInEvent.signInWithGoogle(account))
                    } else {
                        onError("Google sign-in failed: No ID token received.")
                    }
                } catch (e: ApiException) {
                    Log.e("LoginScreen", "ApiException: ${e.statusCode} - ${e.message}", e)
                    onError("Google sign-in failed: Code ${e.statusCode}")
                }
            }
            Activity.RESULT_CANCELED -> {
                Log.d("LoginScreen", "User canceled Google sign-in")
            }
            else -> {
                onError("Google sign-in failed with result code: ${result.resultCode}")
            }
        }
    }
}






























//
//@Composable
//fun rememberGoogleSignInLauncher(
//    onEvent: (LogInEvent) -> Unit,
//    onError: (String) -> Unit
//): ManagedActivityResultLauncher<Intent, ActivityResult> {
//
//
//    var showError by remember { mutableStateOf(false) }
//    var errorMessage by remember { mutableStateOf("") }
//
//
//    //here is api which works internaly
//    //remember launcher opens a dilogue box in our screen
//    return rememberLauncherForActivityResult(
//        //contract is object
//        contract = ActivityResultContracts.StartActivityForResult()
//    ) { result ->
//        Log.d("LoginScreen", "Google Sign-In result code: ${result.resultCode}")
//
//            //code 200 success error 404
//        when (result.resultCode) {
//            Activity.RESULT_OK -> {
//                Log.d("LoginScreen", "RESULT_OK received")
//
//                //google signin comes from Google dependency   (getSignedInAccountFromIntent)all acounts show
//                val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
//                try {
//                    val account = task.getResult(ApiException::class.java)
//                    Log.d(
//                        "LoginScreen",
//                        "Account: ${account?.email}, ID Token: ${account?.idToken != null}"
//                    )
//                    if (account != null) {
//                        if (account.idToken != null) {
//                            onEvent(LogInEvent.signInWithGoogle(account))
//                        } else {
//                            showError = true
//                            errorMessage =
//                                "Google sign-in failed: No ID token received. Please check Firebase configuration."
//                            Log.e("LoginScreen", "No ID token in account")
//                        }
//                    } else {
//                        showError = true
//                        errorMessage = "Google sign-in failed: Account is null"
//                        Log.e("LoginScreen", "Account is null")
//                    }
//                } catch (e: ApiException) {
//                    showError = true
//                    errorMessage = "Google sign-in failed: Code ${e.statusCode} - ${e.message}"
//                    Log.e("LoginScreen", "ApiException: ${e.statusCode} - ${e.message}", e)
//                }
//            }
//
//            Activity.RESULT_CANCELED -> {
//                // Don't show error for user cancellation
//                Log.d("LoginScreen", "User canceled Google sign-in")
//            }
//
//            else -> {
//                showError = true
//                errorMessage = "Google sign-in failed with result code: ${result.resultCode}"
//                Log.e("LoginScreen", "Unknown result code: ${result.resultCode}")
//            }
//        }
//    }
//}