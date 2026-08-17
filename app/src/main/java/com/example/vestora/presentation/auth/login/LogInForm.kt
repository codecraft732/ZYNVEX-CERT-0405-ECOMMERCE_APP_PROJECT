package com.example.vestora.presentation.auth.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.vestora.presentation.auth.components.CustomPasswordTextFeild
import com.example.vestora.presentation.auth.components.CustomTextField
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.example.vestora.presentation.auth.components.SocialLoginSection
import com.example.vestora.presentation.utils.GoogleSignInHelper

@Composable
fun LoginForm(
    state: LoginState,
    onEvent: (LogInEvent) -> Unit,
    onForgot: () -> Unit,
    onSignUp: () -> Unit,

) {
    val focusManager = LocalFocusManager.current
    var showError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val googleSignInLauncher = rememberGoogleSignInLauncher(
        onEvent = onEvent,
        onError = { message ->
            showError = true
            errorMessage = message
        }
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        CustomTextField(
            value = state.email,
            onValueChange = { onEvent(LogInEvent.EmailChange(email = it)) },
            leadingIcon = Icons.Outlined.Email,
            modifier = Modifier.fillMaxWidth(),
            isError = state.emailError != null,
            keyboardOptions = KeyboardOptions(
                autoCorrectEnabled = false,
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(onNext = {
                focusManager.moveFocus(FocusDirection.Next)
            }),
            errorMessage = state.emailError,
            placeholder = "Enter Email",
            contentDescription = "email"
        )

        CustomPasswordTextFeild(
            value = state.password,
            onValueChange = { onEvent(LogInEvent.PasswordChange(password = it)) },
            placeholder = "Enter Password",
            leadingIcon = Icons.Outlined.Lock,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = {
                focusManager.clearFocus()
                onEvent(LogInEvent.Login)
            }),
            isError = state.passwordError != null,
            errorMessage = state.passwordError,
        )

        // Forgot Password
        TextButton(
            modifier = Modifier.align(Alignment.End),
            onClick = { onForgot() },
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = "Forgot password?",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White
            )
        }


        // Login Button
        Button(
            enabled = !state.isLoading,
            onClick = { onEvent(LogInEvent.Login) },
            modifier = Modifier.fillMaxWidth().height(55.dp),
            shape = RoundedCornerShape(size = 12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            )
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.onSecondary
                )
            } else {
                Text(
                    text = "Login",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Error message
        state.loginError?.let { error ->
            // Google Sign-In error message
            if (showError) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))


        val context = LocalContext.current

        SocialLoginSection(
            onGoogleSignInClick = {
                val googleSignInClient = GoogleSignInHelper.getGoogleSignInClient(context)
                val signInIntent = googleSignInClient.signInIntent
                googleSignInLauncher.launch(signInIntent) // Launch it from LoginForm where it's defined!
            }
        )

        Spacer(modifier = Modifier.height(18.dp))

        TextButton(
            onClick = { onSignUp()  }
        ) {
            Text(
                text = buildAnnotatedString {
                    append("Don't have an account? ")
                    withStyle(style = SpanStyle(fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onTertiary)) {
                        append("Sign Up")
                    }
                },
                style = MaterialTheme.typography.labelMedium,
                color = Color.White
            )
        }

    }
}
