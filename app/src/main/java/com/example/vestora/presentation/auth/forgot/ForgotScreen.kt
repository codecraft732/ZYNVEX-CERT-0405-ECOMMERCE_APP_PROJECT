package com.example.vestora.presentation.auth.forgot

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vestora.R


@Composable
fun ForgotScreen(
    forgotViewModel: ForgotViewModel,
    onLogin: () -> Unit
) {
    val state = forgotViewModel.state


    LaunchedEffect(Unit) {
        forgotViewModel.navigationEvent.collect {
            onLogin()
        }
    }

//    LaunchedEffect(state.logIn) {
//        if (state.logIn) onLogin()
//    }

    ForgotScreenContent(
        state = state,
        onEvent = forgotViewModel::onEvent
    )
}

@Composable
fun ForgotScreenContent(
    state: ForgotState,
    onEvent: (ForgotEvent) -> Unit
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
        ) {
            Spacer(modifier = Modifier.height(60.dp))


            Row(
                modifier = Modifier.padding(vertical = 18.dp, horizontal = 6.dp
                )
            ) {
                Text(
                    text = stringResource(id = R.string.forgotPassword) + "?",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
//                    lineHeight = 45.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }
//            Spacer(modifier = Modifier.height(48.dp))

            ForgotForm(state, onEvent)
        }
    }
}

@Preview
@Composable
fun ForgotScreenPreview() {
    ForgotScreenContent(
        state = ForgotState(),
        onEvent = {}
    )
}
