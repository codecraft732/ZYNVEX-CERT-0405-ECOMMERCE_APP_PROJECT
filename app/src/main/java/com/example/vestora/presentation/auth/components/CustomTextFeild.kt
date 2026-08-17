package com.example.vestora.presentation.auth.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun CustomPasswordTextFeild(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String = "Password",
    leadingIcon: ImageVector? = Icons.Outlined.Lock,
    isEnabled: Boolean = true,
    isError: Boolean = false,
    errorMessage: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions(autoCorrectEnabled = false),
    keyboardActions: KeyboardActions = KeyboardActions(),
) {
    CustomTextField(
        value = value,
        onValueChange = onValueChange,
        leadingIcon = leadingIcon,
        modifier = modifier,
        isEnabled = isEnabled,
        isError = isError,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        isPassword = true,
        errorMessage = errorMessage,
        placeholder = placeholder,
        label = label,
    )
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    isEnabled: Boolean = true,
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions(autoCorrectEnabled = false),
    keyboardActions: KeyboardActions = KeyboardActions(),
    isPassword: Boolean = false,
    errorMessage: String? = null,
    placeholder: String,
    label: String? = null,
    suffix: @Composable (() -> Unit)? = null,
    contentDescription: String? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    var passwordVisible by remember { mutableStateOf(false) }

    val actualVisualTransformation = if (isPassword) {
        if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation()
    } else {
        VisualTransformation.None
    }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        enabled = isEnabled,
        singleLine = true,
        isError = isError,
        shape = RoundedCornerShape(12.dp),
        textStyle = MaterialTheme.typography.bodyLarge,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        visualTransformation = actualVisualTransformation,
        label = label?.let { { Text(text = it, style = MaterialTheme.typography.labelMedium) } },
        placeholder = {
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodyLarge,
                fontFamily = FontFamily.SansSerif
            )
        },
        leadingIcon = leadingIcon?.let {
            {
                Icon(
                    imageVector = it,
                    contentDescription = contentDescription ?: "Leading Icon",
                    tint = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary
                )
            }
        },
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                        contentDescription = if (passwordVisible) "Hide password" else "Show password",
                        tint = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        } else null,
        suffix = suffix,
        supportingText = if (isError && errorMessage != null) {
            {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        } else null,

        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color(0xFF0E0B34),
            unfocusedTextColor = Color(0xFF0E0B34).copy(alpha = 0.2f),
            focusedContainerColor = Color(0xFFFDEEF4),
            unfocusedContainerColor = Color(0xFFFDEEF4),
            errorContainerColor = Color(0xFFFDEEF4),
            focusedLeadingIconColor = Color(0xFFD0BCFF),
            unfocusedLeadingIconColor = Color(0xFFD0BCFF),
            focusedTrailingIconColor = Color(0xFFD0BCFF),
            unfocusedPlaceholderColor = Color(0xFF0E0B34).copy(alpha = 0.5f),
            focusedPlaceholderColor = Color(0xFF0E0B34).copy(alpha = 0.5f),
            focusedBorderColor = Color(0xFF382788),
            unfocusedBorderColor = Color.Transparent,
            errorBorderColor = Color.White,
            cursorColor = Color(0xFF382788),
            focusedLabelColor = Color(0xFF382788),
            unfocusedLabelColor = Color(0xFF0E0B34).copy(alpha = 0.6f),
            errorLabelColor = Color.Red,
            errorLeadingIconColor = Color(0xFFD0BCFF),
            errorTrailingIconColor = Color(0xFFD0BCFF),
            errorSupportingTextColor = Color.Red
        )
    )
}
