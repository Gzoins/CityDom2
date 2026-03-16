package com.sitidom.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sitidom.app.data.OrdersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class OrdersState {
    object Idle : OrdersState()
    object Loading : OrdersState()
    data class Success(val orders: List<com.sitidom.app.data.model.OrderItem>) : OrdersState()
    data class Error(val message: String) : OrdersState()
}

class OrdersViewModel(
    private val repository: OrdersRepository
) : ViewModel() {

    private val _ordersState = MutableStateFlow<OrdersState>(OrdersState.Idle)
    val ordersState: StateFlow<OrdersState> = _ordersState

    fun loadOrders() {
        viewModelScope.launch {
            _ordersState.value = OrdersState.Loading
            try {
                // Поддерживаем как вариант возвращения Result<List<OrderItem>>, так и прямого List<OrderItem>
                val result = try {
                    val m = repository::class.java.methods.firstOrNull { it.name.contains("getOrders") || it.name.contains("fetchOrders") }
                    if (m != null) {
                        @Suppress("UNCHECKED_CAST")
                        val maybe = m.invoke(repository) as? kotlin.Result<List<com.sitidom.app.data.model.OrderItem>>
                        maybe
                    } else null
                } catch (t: Throwable) {
                    null
                }

                if (result != null) {
                    if (result.isSuccess) {
                        _ordersState.value = OrdersState.Success(result.getOrNull() ?: emptyList())
                    } else {
                        _ordersState.value = OrdersState.Error(result.exceptionOrNull()?.message ?: "Ошибка загрузки заявок")
                    }
                } else {
                    // Прямой вызов метода, возвращающего List
                    val list = repository.getOrders()
                    _ordersState.value = OrdersState.Success(list)
                }
            } catch (e: Exception) {
                _ordersState.value = OrdersState.Error(e.message ?: "Ошибка загрузки заявок")
            }
        }
    }
}