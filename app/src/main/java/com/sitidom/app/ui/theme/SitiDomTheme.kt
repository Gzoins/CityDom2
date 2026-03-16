package com.sitidom.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF2196F3),
    secondary = Color(0xFF4CAF50),
    tertiary = Color(0xFFFF9800),
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
    error = Color(0xFFEF5350)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFBBDEFB),
    secondary = Color(0xFFA5D6A7),
    tertiary = Color(0xFFFFE0B2),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color(0xFF121212),
    onSecondary = Color(0xFF121212),
    onTertiary = Color(0xFF121212),
    onBackground = Color(0xFFE0E0E0),
    onSurface = Color(0xFFE0E0E0),
    error = Color(0xFFFFCDD2)
)

private val GreenColorScheme = ColorScheme(
    primary = Color(0xFF4CAF50),
    secondary = Color(0xFF2196F3),
    tertiary = Color(0xFFFF9800),
    background = Color(0xFFf0fff4),
    surface = Color(0xFFe8f5e8),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
    error = Color(0xFFEF5350)
)

private val BlueColorScheme = ColorScheme(
    primary = Color(0xFF2196F3),
    secondary = Color(0xFF4CAF50),
    tertiary = Color(0xFFFF9800),
    background = Color(0xFFe3f2fd),
    surface = Color(0xFFbbdefb),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
    error = Color(0xFFEF5350)
)

@Composable
fun SitiDomTheme(
    colorScheme: ColorScheme = LightColorScheme,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = colorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

enum class AppTheme {
    LIGHT, DARK, GREEN, BLUE
}

fun getThemeColorScheme(theme: AppTheme): ColorScheme = when (theme) {
    AppTheme.LIGHT -> LightColorScheme
    AppTheme.DARK -> DarkColorScheme
    AppTheme.GREEN -> GreenColorScheme
    AppTheme.BLUE -> BlueColorScheme
}