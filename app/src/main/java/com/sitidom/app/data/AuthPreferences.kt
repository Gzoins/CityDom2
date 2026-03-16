package com.sitidom.app.data

import android.content.Context
import android.content.SharedPreferences
import com.sitidom.app.data.PreferencesKeys.USER_ID
import com.sitidom.app.data.PreferencesKeys.AUTH_TOKEN
import com.sitidom.app.data.PreferencesKeys.IS_SPECIAL_USER

class AuthPreferences(private val context: Context) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
    
    fun saveAuthData(userId: String, token: String, isSpecialUser: Boolean) {
        prefs.edit()
            .putString(USER_ID, userId)
            .putString(AUTH_TOKEN, token)
            .putBoolean(IS_SPECIAL_USER, isSpecialUser)
            .apply()
    }
    
    fun clearAuthData() {
        prefs.edit()
            .remove(USER_ID)
            .remove(AUTH_TOKEN)
            .remove(IS_SPECIAL_USER)
            .apply()
    }
    
    fun getUserId(): String? {
        return prefs.getString(USER_ID, null)
    }
    
    fun getToken(): String? {
        return prefs.getString(AUTH_TOKEN, null)
    }
    
    fun getIsSpecialUser(): Boolean {
        return prefs.getBoolean(IS_SPECIAL_USER, false)
    }
}