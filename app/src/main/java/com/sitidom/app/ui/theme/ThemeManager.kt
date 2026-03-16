package com.sitidom.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF1976D2),
    secondary = Color(0xFF03DAC6),
    tertiary = Color(0xFF18A0FB),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White
)

val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1976D2),
    secondary = Color(0xFF03DAC6),
    tertiary = Color(0xFF18A0FB),
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black
)

@Composable
fun SitiDomTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    colorScheme: ColorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val systemDarkMode = isSystemInDarkTheme()
    
    val colors = colorScheme.copy(
        background = if (darkTheme) Color(0xFF0D1117) else Color(0xFFFFFBFE),
        surface = if (darkTheme) Color(0xFF0D1117) else Color(0xFFFFFBFE),
        onBackground = if (darkTheme) Color.White else Color.Black,
        onSurface = if (darkTheme) Color.White else Color.Black
    )
    
    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}

enum class AppTheme(val id: Int, val name: String, val colorScheme: ColorScheme) {
    LIGHT(0, "Светлая", LightColorScheme),
    DARK(1, "Темная", DarkColorScheme),
    SYSTEM(2, "Системная", LightColorScheme)
}

@Composable
fun getCurrentTheme(darkTheme: Boolean): AppTheme {
    return if (darkTheme) AppTheme.DARK else AppTheme.LIGHT
}