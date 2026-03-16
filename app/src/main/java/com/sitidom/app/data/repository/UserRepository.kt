package com.sitidom.app.data.repository

import com.sitidom.app.data.ApiService
import com.sitidom.app.data.SessionManager
import com.sitidom.app.data.dao.UserDao
import com.sitidom.app.data.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userDao: UserDao,
    private val apiService: ApiService,
    private val sessionManager: SessionManager
) {
    
    fun getAllUsers(): Flow<List<User>> = userDao.getAllUsers()
    
    fun getUserById(id: Long): Flow<User?> = userDao.getUserById(id)
    
    fun getUserByEmail(email: String): Flow<User?> = userDao.getUserByEmail(email)
    
    suspend fun insertUser(user: User): Long = userDao.insertUser(user)
    
    suspend fun updateUser(user: User) = userDao.updateUser(user)
    
    suspend fun deleteUser(user: User) = userDao.deleteUser(user)
    
    // Auth methods
    suspend fun login(email: String, password: String): Result<User> {
        return try {
            // Simple hash for demo (in production use BCrypt)
            val passwordHash = password.hashCode().toString()
            val user = userDao.getUserByEmailSync(email)
            
            if (user != null && user.passwordHash == passwordHash) {
                sessionManager.saveUserSession(
                    userId = user.id.toString(),
                    email = user.email,
                    name = user.fullName
                )
                Result.success(user)
            } else {
                Result.failure(Exception("Неверный email или пароль"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun register(
        fullName: String,
        email: String,
        password: String,
        address: String,
        phone: String
    ): Result<User> {
        return try {
            // Check if user exists
            val existingUser = userDao.getUserByEmailSync(email)
            if (existingUser != null) {
                return Result.failure(Exception("Пользователь с таким email уже существует"))
            }
            
            // Simple hash for demo (in production use BCrypt)
            val passwordHash = password.hashCode().toString()
            
            val user = User(
                fullName = fullName,
                email = email,
                passwordHash = passwordHash,
                address = address,
                phone = phone
            )
            
            val userId = userDao.insertUser(user)
            val createdUser = user.copy(id = userId)
            
            sessionManager.saveUserSession(
                userId = userId.toString(),
                email = email,
                name = fullName
            )
            
            Result.success(createdUser)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun logout() {
        sessionManager.clearUserSession()
    }
}