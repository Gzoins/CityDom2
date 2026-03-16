package com.sitidom.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sitidom.app.data.SessionManager
import com.sitidom.app.data.repository.UserRepository
import com.sitidom.app.data.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModel() {
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    val isLoggedIn = sessionManager.isLoggedIn
    val userEmail = sessionManager.userEmail
    val userName = sessionManager.userName
    val selectedTheme = sessionManager.selectedTheme
    
    init {
        loadCurrentUser()
    }
    
    private fun loadCurrentUser() {
        viewModelScope.launch {
            sessionManager.userEmail.collect { email ->
                if (email != null) {
                    repository.getUserByEmail(email).collect { user ->
                        _currentUser.value = user
                    }
                }
            }
        }
    }
    
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = repository.login(email, password)
            result.onSuccess { user ->
                _currentUser.value = user
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            
            _isLoading.value = false
        }
    }
    
    fun register(
        fullName: String,
        email: String,
        password: String,
        confirmPassword: String,
        address: String,
        phone: String
    ) {
        viewModelScope.launch {
            if (fullName.isBlank() || email.isBlank() || password.isBlank()) {
                _errorMessage.value = "Заполните все обязательные поля"
                return@launch
            }
            
            if (password != confirmPassword) {
                _errorMessage.value = "Пароли не совпадают"
                return@launch
            }
            
            if (password.length < 6) {
                _errorMessage.value = "Пароль должен содержать минимум 6 символов"
                return@launch
            }
            
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = repository.register(fullName, email, password, address, phone)
            result.onSuccess { user ->
                _currentUser.value = user
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            
            _isLoading.value = false
        }
    }
    
    fun updateProfile(
        fullName: String,
        address: String,
        phone: String
    ) {
        viewModelScope.launch {
            _currentUser.value?.let { user ->
                val updatedUser = user.copy(
                    fullName = fullName,
                    address = address,
                    phone = phone
                )
                repository.updateUser(updatedUser)
                _currentUser.value = updatedUser
            }
        }
    }
    
    fun logout() {
        viewModelScope.launch {
            repository.logout()
            _currentUser.value = null
        }
    }
    
    fun setTheme(themeId: Int) {
        viewModelScope.launch {
            sessionManager.setTheme(themeId)
        }
    }
    
    fun clearError() {
        _errorMessage.value = null
    }
}