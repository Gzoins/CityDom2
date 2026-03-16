package com.sitidom.app.data

import com.sitidom.app.data.model.User
import com.sitidom.app.data.network.ApiService
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun registerUser(user: User): Boolean {
        // Реализация регистрации пользователя
        return true
    }
    
    suspend fun getUserById(userId: Long): User? {
        // Реализация получения пользователя
        return null
    }
}