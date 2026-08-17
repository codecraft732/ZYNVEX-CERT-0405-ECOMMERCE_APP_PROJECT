package com.example.vestora.presentation.auth.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.vestora.R
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


@Composable
fun SocialLoginSection(
    modifier: Modifier = Modifier,
    onGoogleSignInClick: () -> Unit,
    onFacebookSignInClick: () -> Unit = {},
    onAppleSignInClick: () -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "- OR Continue with -",
            style = MaterialTheme.typography.labelLarge,
            color = Color.White.copy(alpha = 0.7f)
        )
        Spacer(modifier = Modifier.height(22.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SocialLoginIcon(
                R.drawable.googleicon,
                "Google",
                onClick = onGoogleSignInClick,
                size = 52.dp
            )
            SocialLoginIcon(
                R.drawable.facbookicon,
                "Facebook",
                onFacebookSignInClick,
                size = 52.dp
            )
            SocialLoginIcon(
                R.drawable.appleiphone,
                "Apple",
                onAppleSignInClick,
                size = 52.dp
            )
        }
    }
}


@Composable
private fun SocialLoginIcon(
    iconRes: Int,
    contentDesc: String,
    onClick: () -> Unit,
    size: Dp = 52.dp
) {


    Box(
        modifier = Modifier
            .clip(CircleShape)
            .size(size)
            .border(2.dp, Color(0xFFD0BCFF), CircleShape)
            .clickable {
                onClick()
            }, contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(iconRes),
            contentDescription = contentDesc,
            modifier = Modifier.align(Alignment.Center).size(size * 0.85f)
        )
    }
}





