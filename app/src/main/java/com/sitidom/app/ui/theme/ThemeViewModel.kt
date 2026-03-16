package com.sitidom.app.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sitidom.app.data.SettingsManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ThemeViewModel(
    private val settingsManager: SettingsManager
) : ViewModel() {

    // Текущая выбранная тема
    private val _selectedTheme = MutableStateFlow(0)
    val selectedTheme: StateFlow<Int> = _selectedTheme

    // Инициализация
    init {
        viewModelScope.launch {
            settingsManager.getSelectedTheme().collect { theme ->
                _selectedTheme.value = theme
            }
        }
    }

    // Изменение темы
    fun setTheme(theme: Int) {
        viewModelScope.launch {
            settingsManager.setSelectedTheme(theme)
            _selectedTheme.value = theme
        }
    }

    // Получение цветовой схемы
    fun getColorScheme(): Flow<ColorScheme> = selectedTheme.map { theme ->
        when (theme) {
            0 -> MaterialTheme.colorScheme
            1 -> MaterialTheme.colorScheme.copy(
                primary = MaterialTheme.colorScheme.primary,
                secondary = MaterialTheme.colorScheme.secondary,
                tertiary = MaterialTheme.colorScheme.tertiary,
                background = MaterialTheme.colorScheme.background,
                surface = MaterialTheme.colorScheme.surface,
                onPrimary = MaterialTheme.colorScheme.onPrimary,
                onSecondary = MaterialTheme.colorScheme.onSecondary,
                onTertiary = MaterialTheme.colorScheme.onTertiary,
                onBackground = MaterialTheme.colorScheme.onBackground,
                onSurface = MaterialTheme.colorScheme.onSurface,
                error = MaterialTheme.colorScheme.error
            )
            2 -> MaterialTheme.colorScheme.copy(
                primary = Color(0xFF4CAF50),
                secondary = Color(0xFF2196F3),
                tertiary = Color(0xFFFF9800),
                background = Color(0xFFf0fff4),
                surface = Color(0xFFe8f5e8)
            )
            3 -> MaterialTheme.colorScheme.copy(
                primary = Color(0xFF2196F3),
                secondary = Color(0xFF4CAF50),
                tertiary = Color(0xFFFF9800),
                background = Color(0xFFe3f2fd),
                surface = Color(0xFFbbdefb)
            )
            else -> MaterialTheme.colorScheme
        }
    }
}