package com.sitidom.app.data.repository

import com.sitidom.app.data.dao.MeterDao
import com.sitidom.app.data.model.Meter
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MeterRepository @Inject constructor(
    private val meterDao: MeterDao
) {
    
    fun getAllMeters(): Flow<List<Meter>> = meterDao.getAllMeters()
    
    fun getMetersByUserId(userId: Long): Flow<List<Meter>> = meterDao.getMetersByUserId(userId)
    
    fun getMeterById(id: Long): Flow<Meter?> = meterDao.getMeterById(id)
    
    fun getLatestMeterByType(userId: Long, type: String): Flow<Meter?> = 
        meterDao.getLatestMeterByType(userId, type)
    
    suspend fun insertMeter(meter: Meter): Long = meterDao.insertMeter(meter)
    
    suspend fun updateMeter(meter: Meter) = meterDao.updateMeter(meter)
    
    suspend fun deleteMeter(meter: Meter) = meterDao.deleteMeter(meter)
    
    suspend fun deleteMeterById(id: Long) = meterDao.deleteMeterById(id)
    
    suspend fun getPreviousMeterValue(userId: Long, type: String): Double {
        val meter = meterDao.getLatestMeterByTypeSync(userId, type)
        return meter?.value ?: 0.0
    }
}