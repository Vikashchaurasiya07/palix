package com.pali.palix.ui.theme

import BackgroundPink
import DarkPlum
import LightPeach
import LightPink
import Peach
import Pink
import Purple
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


private val DarkColorScheme = darkColorScheme(

    primary = Color(0xFFC477D5),
    onPrimary = Color(0xFF1D1520),

    secondary = Pink,
    onSecondary = Color(0xFF1D1520),

    tertiary = LightPink,
    onTertiary = Color(0xFF1D1520),

    background = Color(0xFF1D1520),
    onBackground = Color(0xFFF8EDF7),

    surface = Color(0xFF2B2030),
    onSurface = Color(0xFFF8EDF7),

    surfaceVariant = Color(0xFF453449),
    onSurfaceVariant = Color(0xFFD8C9D8),

    outline = Color(0xFF806080)
)

private val LightColorScheme = lightColorScheme(

    primary = Purple,
    onPrimary = Color.White,

    secondary = Pink,
    onSecondary = DarkPlum,

    tertiary = LightPink,
    onTertiary = DarkPlum,

    background = BackgroundPink,
    onBackground = DarkPlum,

    surface = Color.White,
    onSurface = DarkPlum,

    surfaceVariant = LightPeach,
    onSurfaceVariant = DarkPlum,

    outline = Peach
)

@Composable
fun PalixTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {

    val colorScheme = when {

        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = androidx.compose.ui.platform.LocalContext.current

            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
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