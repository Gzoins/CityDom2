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

// Extension to create DataStore
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "session_prefs")

class SessionManager(private val context: Context) {
    
    companion object {
        val IS_AGREEMENT_ACCEPTED = booleanPreferencesKey("is_agreement_accepted")
        val USER_ID = stringPreferencesKey("user_id")
        val USER_EMAIL = stringPreferencesKey("user_email")
        val USER_NAME = stringPreferencesKey("user_name")
        val SELECTED_THEME = intPreferencesKey("selected_theme")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
    }
    
    // Agreement
    val isAgreementAccepted: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[IS_AGREEMENT_ACCEPTED] ?: false
        }
    
    suspend fun setAgreementAccepted(accepted: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[IS_AGREEMENT_ACCEPTED] = accepted
        }
    }
    
    // User Session
    val isLoggedIn: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[IS_LOGGED_IN] ?: false
        }
    
    val userId: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[USER_ID]
        }
    
    val userEmail: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[USER_EMAIL]
        }
    
    val userName: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[USER_NAME]
        }
    
    suspend fun saveUserSession(
        userId: String,
        email: String,
        name: String
    ) {
        context.dataStore.edit { preferences ->
            preferences[USER_ID] = userId
            preferences[USER_EMAIL] = email
            preferences[USER_NAME] = name
            preferences[IS_LOGGED_IN] = true
        }
    }
    
    suspend fun clearUserSession() {
        context.dataStore.edit { preferences ->
            preferences[USER_ID] = ""
            preferences[USER_EMAIL] = ""
            preferences[USER_NAME] = ""
            preferences[IS_LOGGED_IN] = false
        }
    }
    
    // Theme
    val selectedTheme: Flow<Int> = context.dataStore.data
        .map { preferences ->
            preferences[SELECTED_THEME] ?: 0
        }
    
    suspend fun setTheme(themeId: Int) {
        context.dataStore.edit { preferences ->
            preferences[SELECTED_THEME] = themeId
        }
    }
}