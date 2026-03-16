package com.sitidom.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

// Типы для тем
sealed class AppThemeType {
    object Light : AppThemeType()
    object Dark : AppThemeType()
    object Green : AppThemeType()
    object Blue : AppThemeType()
}

// Фабрика для создания цветовых схем
fun createColorScheme(themeType: AppThemeType): ColorScheme = when (themeType) {
    AppThemeType.Light -> lightColorScheme(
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
    AppThemeType.Dark -> darkColorScheme(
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
    AppThemeType.Green -> ColorScheme(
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
    AppThemeType.Blue -> ColorScheme(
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
}