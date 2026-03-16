package com.sitidom.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sitidom.app.data.repository.PaymentRepository
import com.sitidom.app.data.model.Payment
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val repository: PaymentRepository
) : ViewModel() {
    
    private val _payments = MutableStateFlow<List<Payment>>(emptyList())
    val payments: StateFlow<List<Payment>> = _payments.asStateFlow()
    
    private val _totalDebt = MutableStateFlow(0.0)
    val totalDebt: StateFlow<Double> = _totalDebt.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    fun loadPayments(userId: Long) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = repository.getPayments(userId)
            result.onSuccess { payments ->
                _payments.value = payments
                _totalDebt.value = payments.filter { !it.paid }.sumOf { it.amount }
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            
            _isLoading.value = false
        }
    }
    
    fun addPayment(
        userId: Long,
        amount: Double,
        description: String
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val payment = Payment(
                userId = userId,
                amount = amount,
                description = description,
                date = Date(),
                paid = false
            )
            
            repository.insertPayment(payment)
            _isLoading.value = false
        }
    }
    
    fun markAsPaid(payment: Payment) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = repository.markAsPaid(payment)
            result.onSuccess {
                _payments.value = _payments.value.map { p ->
                    if (p.id == payment.id) p.copy(paid = true) else p
                }
                _totalDebt.value = _totalDebt.value - payment.amount
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            
            _isLoading.value = false
        }
    }
    
    fun deletePayment(payment: Payment) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = repository.deletePayment(payment)
            result.onSuccess {
                _payments.value = _payments.value.filter { it.id != payment.id }
            }
            result.onFailure { exception ->
                _errorMessage.value = exception.message
            }
            
            _isLoading.value = false
        }
    }
    
    fun clearError() {
        _errorMessage.value = null
    }
}