package com.example.vestora.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext


private val LightColorScheme = lightColorScheme(

    primary = Purple,
    onPrimary = Color.White,

    primaryContainer = SweetPurple,
    onPrimaryContainer = Purple,

    secondary = PurpleLight,
    onSecondary = Color.White,

    secondaryContainer = SweetPurple,
    onSecondaryContainer = Purple,

    tertiary = PurpleLight,
    onTertiary = Color.White,

    tertiaryContainer = SweetPurple,
    onTertiaryContainer = Purple,

    background = Color.White,
    onBackground = Color(0xFF1C1B1F),

    surface = Color.White,
    onSurface = Color(0xFF1C1B1F),

    surfaceVariant = Color(0xFFF5F5F5),
    onSurfaceVariant = Color(0xFF666666),

    outline = Color(0xFFE0E0E0),

    error = Color(0xFFB3261E),
    onError = Color.White,

    surfaceDim = Color(0xFF2E7D32),
    surfaceTint = Color(0xFFFFA000)


)
private val DarkColorScheme = darkColorScheme(

    primary = PurpleLight,
    onPrimary = Color.Black,

    primaryContainer = Purple,
    onPrimaryContainer = Color.White,

    secondary = SweetPurple,
    onSecondary = Color.Black,

    secondaryContainer = Purple,
    onSecondaryContainer = Color.White,

    tertiary = SweetPurple,
    onTertiary = Color.Black,

    tertiaryContainer = PurpleLight,
    onTertiaryContainer = Color.Black,

    background = Color(0xFF121212),
    onBackground = Color.White,

    surface = Color(0xFF1C1B1F),
    onSurface = Color.White,

    surfaceVariant = Color(0xFF2C2B2F),
    onSurfaceVariant = Color(0xFFBBBBBB),

    outline = Color(0xFF666666),

    error = Color(0xFFF2B8B5),
    onError = Color.Black,

    surfaceDim = Color(0xFF2E7D32),
    surfaceTint = Color(0xFFFFA000)
)

@Composable
fun VestoraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}