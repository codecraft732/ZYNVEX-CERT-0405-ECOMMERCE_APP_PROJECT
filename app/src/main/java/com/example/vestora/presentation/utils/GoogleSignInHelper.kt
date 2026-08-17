package com.example.vestora.presentation.utils

import android.content.Context
import android.util.Log
import com.example.vestora.R
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions

object GoogleSignInHelper {
    // This is Web Client ID (OAuth 2.0 client ID) from Firebase Console

    fun getGoogleSignInClient(context: Context): GoogleSignInClient {
        val webClientId = context.getString(R.string.default_web_client_id)

        Log.d("GoogleSignInHelper", "Creating GoogleSignInClient with web client ID: $webClientId")

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(webClientId)  // Request ID token for Firebase Auth
            .requestEmail()                  // Request email address
            .requestProfile()                // Request profile information
            .build()

        Log.d("GoogleSignInHelper", "GoogleSignInOptions configured successfully")
        return GoogleSignIn.getClient(context, gso)
    }
}