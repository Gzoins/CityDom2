package com.sitidom.app.data

import com.sitidom.app.data.model.Meter
import com.sitidom.app.data.network.ApiService
import javax.inject.Inject

class MeterRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getMetersByUserId(userId: Long): List<Meter> {
        // Реализация получения счётчиков
        return emptyList()
    }
    
    suspend fun addMeterReading(meter: Meter): Boolean {
        // Реализация добавления показаний
        return true
    }
}