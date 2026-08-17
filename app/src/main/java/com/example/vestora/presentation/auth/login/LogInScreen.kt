package com.example.vestora.presentation.auth.login

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext


@Composable
fun LogInScreen(
    navHostController: NavHostController,
    logInViewModel: LogInViewModel = hiltViewModel(),
    onLogin: () -> Unit,
    onForgot: () -> Unit,
    onSignUp: () -> Unit
) {
    val state = logInViewModel.state

    val context = LocalContext.current


    //it provide coroutine which helps with asynchronous programing
    //it runs once while the screen is running
    //when it triggers Unit state trigger change then it rerun otherwise it willnot
    // ONE-TIME event collection — Channel never replays, so no duplicate nav on rotation
    LaunchedEffect(Unit) {
        logInViewModel.navigationEvent.collect {
            Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
            onLogin()
        }
    }


    LogInScreenContent(
        state = state,
        onEvent = logInViewModel::onEvent,
        onLogin = onLogin,
        onForgot = onForgot,
        onSignUp = onSignUp
    )
}

@Composable
fun LogInScreenContent(
    state: LoginState,
    onEvent: (LogInEvent) -> Unit,
    onLogin: () -> Unit,
    onForgot: () -> Unit,
    onSignUp: () -> Unit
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

            Row(
                modifier = Modifier.padding(vertical = 18.dp, horizontal = 6.dp
                    )
            ) {
                Text(
                    text = "Login to Continue! ",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    lineHeight = 45.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            LoginForm(
                state = state,
                onEvent = onEvent,
                onForgot = onForgot,
                onSignUp = onSignUp
            )

        }
    }
}

@Preview
@Composable
fun LogInScreenPreview() {
    LogInScreenContent(
        state = LoginState(),
        onEvent = {},
        onLogin = {},
        onForgot = {},
        onSignUp = {}
    )
}
