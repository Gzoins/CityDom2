package com.sitidom.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsManager(private val context: Context) {
    private val dataStore = context.dataStore

    // Ключи настроек
    companion object {
        val IS_AGREEMENT_ACCEPTED = booleanPreferencesKey("is_agreement_accepted")
        val CURRENT_USER_ID = longPreferencesKey("current_user_id")
        val SELECTED_THEME = intPreferencesKey("selected_theme")
        val USER_FULL_NAME = stringPreferencesKey("user_full_name")
        val USER_EMAIL = stringPreferencesKey("user_email")
        val USER_ADDRESS = stringPreferencesKey("user_address")
        val USER_PHONE = stringPreferencesKey("user_phone")
        val AVATAR_URI = stringPreferencesKey("avatar_uri")
    }

    // Соглашение
    suspend fun setAgreementAccepted(accepted: Boolean) {
        dataStore.edit { settings ->
            settings[IS_AGREEMENT_ACCEPTED] = accepted
        }
    }

    fun getAgreementAccepted(): Flow<Boolean> {
        return dataStore.data.map { settings ->
            settings[IS_AGREEMENT_ACCEPTED] ?: false
        }
    }

    // Текущая сессия пользователя
    suspend fun setCurrentUserId(userId: Long?) {
        dataStore.edit { settings ->
            settings[CURRENT_USER_ID] = userId ?: -1
        }
    }

    fun getCurrentUserId(): Flow<Long> {
        return dataStore.data.map { settings ->
            settings[CURRENT_USER_ID] ?: -1
        }
    }

    // Тема
    suspend fun setSelectedTheme(theme: Int) {
        dataStore.edit { settings ->
            settings[SELECTED_THEME] = theme
        }
    }

    fun getSelectedTheme(): Flow<Int> {
        return dataStore.data.map { settings ->
            settings[SELECTED_THEME] ?: 0 // 0 - светлая, 1 - тёмная, 2 - зелёная, 3 - голубая
        }
    }

    // Профиль пользователя
    suspend fun setProfile(fullName: String?, email: String?, address: String?, phone: String?) {
        dataStore.edit { settings ->
            settings[USER_FULL_NAME] = fullName ?: ""
            settings[USER_EMAIL] = email ?: ""
            settings[USER_ADDRESS] = address ?: ""
            settings[USER_PHONE] = phone ?: ""
        }
    }

    fun getProfile(): Flow<Map<String, String>> {
        return dataStore.data.map { settings ->
            mapOf(
                "fullName" to (settings[USER_FULL_NAME] ?: ""),
                "email" to (settings[USER_EMAIL] ?: ""),
                "address" to (settings[USER_ADDRESS] ?: ""),
                "phone" to (settings[USER_PHONE] ?: "")
            )
        }
    }

    // Аватар
    suspend fun setAvatarUri(uri: String?) {
        dataStore.edit { settings ->
            settings[AVATAR_URI] = uri ?: ""
        }
    }

    fun getAvatarUri(): Flow<String> {
        return dataStore.data.map { settings ->
            settings[AVATAR_URI] ?: ""
        }
    }
}