package com.example.vestora.presentation.auth.forgot

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.vestora.R
import com.example.vestora.presentation.auth.components.CustomTextField


import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun ForgotForm(
    state: ForgotState,
    onEvent: (ForgotEvent) -> Unit,
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        CustomTextField(
            value = state.email,
            onValueChange = { onEvent(ForgotEvent.EmailChange(it)) },
            leadingIcon = Icons.Outlined.Email,
            modifier = Modifier.fillMaxWidth(),
            isEnabled = !state.isLoading,
            isError = state.emailError != null,
            keyboardOptions = KeyboardOptions(
                autoCorrect = false,
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onAny = {
                focusManager.clearFocus()
                onEvent(ForgotEvent.recover)
            }),
            errorMessage = state.emailError,
            placeholder = "Enter Email Address",
            contentDescription = "Email",
        )


        Text(
            text = "we will send you a message to reset your new password",
            style = MaterialTheme.typography.titleSmall,
            color = Color.Green.copy(alpha = 0.50f),
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(start = 8.dp, end = 8.dp)
        )

        Button(
            enabled = !state.isLoading,
            onClick = { onEvent(ForgotEvent.recover) },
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
                    text = stringResource(id = R.string.resetPassword),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        TextButton(onClick = { onEvent(ForgotEvent.LogIn) }) {
            Text(
                text = stringResource(id = R.string.returnToLogIn),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}
