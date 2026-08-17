package com.example.vestora.presentation.auth.signup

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vestora.R
import com.example.vestora.presentation.auth.components.CustomPasswordTextFeild
import com.example.vestora.presentation.auth.components.CustomTextField
import com.example.vestora.presentation.auth.components.SocialLoginSection
import com.example.vestora.presentation.auth.login.LogInEvent
import com.example.vestora.presentation.auth.login.rememberGoogleSignInLauncher
import com.example.vestora.presentation.utils.GoogleSignInHelper

@Composable
fun SignUpForm(
    state: SignUpState,
    onEvent: (SignUpEvent) -> Unit
) {
    val focusManager = LocalFocusManager.current
    var showError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val googleSignInLauncher = rememberGoogleSignInLauncher(
        onEvent = onEvent as (LogInEvent) -> Unit,
        onError = { message ->
            showError = true
            errorMessage = message
        }
    )
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        CustomTextField(
            value = state.email,
            onValueChange = { onEvent(SignUpEvent.EmailChange(it)) },
            contentDescription = "email",
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = Icons.Outlined.Email,
            isEnabled = !state.isLoading,
            placeholder = "Email Address",
            isError = state.emailError != null,
            errorMessage = state.emailError,
            keyboardOptions = KeyboardOptions(
                autoCorrectEnabled = false,
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Next) }
            )
        )

        CustomPasswordTextFeild(
            value = state.password,
            onValueChange = { onEvent(SignUpEvent.PasswordChange(it)) },
            leadingIcon = Icons.Outlined.Lock,
            isEnabled = !state.isLoading,
            isError = state.passwordError != null,
            errorMessage = state.passwordError,
            modifier = Modifier.fillMaxWidth(),
            placeholder = "Password",
            keyboardOptions = KeyboardOptions(
                autoCorrectEnabled = false,
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Next) }
            )
        )

        CustomPasswordTextFeild(
            value = state.confirmPassword,
            onValueChange = { onEvent(SignUpEvent.RepeatPasswordChange(it)) },
            leadingIcon = Icons.Outlined.Lock,
            isEnabled = !state.isLoading,
            isError = state.confirmPasswordError != null,
            errorMessage = state.confirmPasswordError,
            modifier = Modifier.fillMaxWidth(),
            placeholder = "Confirm Password",
            keyboardOptions = KeyboardOptions(
                autoCorrectEnabled = false,
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    focusManager.clearFocus()
                    onEvent(SignUpEvent.SignUp)
                }
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            enabled = !state.isLoading,
            onClick = { onEvent(SignUpEvent.SignUp) },
            modifier = Modifier.fillMaxWidth().height(55.dp),
            shape = RoundedCornerShape(12.dp),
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
                    text = stringResource(R.string.signUp),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))


        val context = LocalContext.current

        SocialLoginSection(
            onGoogleSignInClick = {
                val googleSignInClient = GoogleSignInHelper.getGoogleSignInClient(context)
                val signInIntent = googleSignInClient.signInIntent
                googleSignInLauncher.launch(signInIntent)
            }
        )

        Spacer(modifier = Modifier.height(18.dp))
        TextButton(
            onClick = { onEvent(SignUpEvent.LogIn) }
        ) {
            Text(
                text = buildAnnotatedString {
                    append("Already have an account? ")
                    withStyle(style = SpanStyle(fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onTertiary)) {
                        append("Sign In")
                    }
                },
                style = MaterialTheme.typography.labelMedium,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpFormPreview() {
    SignUpForm(
        state = SignUpState(
            password = "test"
        ),
        onEvent = {}
    )
}
