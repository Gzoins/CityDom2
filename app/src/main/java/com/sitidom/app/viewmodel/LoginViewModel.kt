package com.sitidom.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sitidom.app.data.LoginRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val userId: String) : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(
    val repository: LoginRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    fun loginByAccount(accountNumber: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val result = repository.loginByAccount(accountNumber)
                if (result.isSuccess) {
                    val userId = result.getOrNull()?.userId ?: ""
                    _loginState.value = LoginState.Success(userId)
                } else {
                    _loginState.value = LoginState.Error(result.exceptionOrNull()?.message ?: "Ошибка входа")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "Ошибка входа")
            }
        }
    }

    fun loginByAddress(
        city: String,
        street: String,
        house: String,
        apartment: String,
        contract: String
    ) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val result = repository.loginByAddress(city, street, house, apartment, contract)
                if (result.isSuccess) {
                    val userId = result.getOrNull()?.userId ?: ""
                    _loginState.value = LoginState.Success(userId)
                } else {
                    _loginState.value = LoginState.Error(result.exceptionOrNull()?.message ?: "Ошибка входа")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "Ошибка входа")
            }
        }
    }
}