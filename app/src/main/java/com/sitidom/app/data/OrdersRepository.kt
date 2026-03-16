package com.sitidom.app.data

import com.sitidom.app.data.model.OrderItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class OrdersRepository(private val apiService: ApiService) {
    
    suspend fun getOrders(): List<OrderItem> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getOrders()
                if (response.isSuccessful) {
                    response.body() ?: emptyList()
                } else {
                    emptyList()
                }
            } catch (e: Exception) {
                emptyList()
            }
        }
    }
    
    suspend fun submitOrder(order: OrderItem): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.submitOrder(order)
                response.isSuccessful
            } catch (e: Exception) {
                false
            }
        }
    }
}