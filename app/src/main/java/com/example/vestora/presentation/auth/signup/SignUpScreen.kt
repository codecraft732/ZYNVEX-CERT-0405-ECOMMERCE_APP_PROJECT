package com.example.vestora.presentation.auth.signup


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable
fun SignUpScreen(
    signUpViewModel: SignUpViewModel,
    state: SignUpState,
    onSignUp: () -> Unit,
    onForgot: () -> Unit,
    onLogIn: () -> Unit
) {

    LaunchedEffect(Unit) {
        signUpViewModel.navEvent.collect { event ->
            when (event) {
                is SignUpEvent.SignUp -> onSignUp()   // signup successful → home
                is SignUpEvent.LogIn -> onLogIn()     // "Sign In" tap → login screen
                else -> Unit                          // baaki events yahan kabhi aayenge nahi
            }
        }
    }


    SignUpScreenContent(
        state = state,
        onEvent = signUpViewModel::onEvent,
        onSignUp = onSignUp,
        onLogIn = onLogIn
    )
}

@Composable
fun SignUpScreenContent(
    state: SignUpState,
    onEvent: (SignUpEvent) -> Unit,
    onSignUp: () -> Unit,
    onLogIn: () -> Unit
) {
    val scrollState = rememberScrollState()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0E0B34),
                        Color(0xFF382788),
                        Color(0xFF6650a4)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .verticalScroll(scrollState)
            ,

            verticalArrangement = Arrangement.Center
        ) {


//            Spacer(modifier = Modifier.weight(0.5f))
            Row(
                modifier = Modifier.padding(vertical = 18.dp, horizontal = 6.dp
                )
            ) {
                Text(
                    text = "Create an Account! ",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    lineHeight = 45.sp,
                    modifier = Modifier.fillMaxWidth()
                )

            }
            SignUpForm(state, onEvent)


        }
    }
}

@Preview
@Composable
fun SignUpScreenPreview() {
    SignUpScreenContent(
        state = SignUpState(),
        onEvent = {},
        onSignUp = {},
        onLogIn = {}
    )
}
