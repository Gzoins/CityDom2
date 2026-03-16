package com.sitidom.app.data.dao

import androidx.room.*
import com.sitidom.app.data.model.Meter
import kotlinx.coroutines.flow.Flow

@Dao
interface MeterDao {
    @Query("SELECT * FROM meters WHERE userId = :userId")
    fun getMetersByUserId(userId: Long): Flow<List<Meter>>

    @Query("SELECT * FROM meters WHERE id = :id")
    fun getMeterById(id: Long): Flow<Meter?>

    @Insert
    suspend fun insert(meter: Meter): Long

    @Insert
    suspend fun insertMeter(meter: Meter): Long

    @Update
    suspend fun update(meter: Meter)

    @Update
    suspend fun updateMeter(meter: Meter)

    @Delete
    suspend fun delete(meter: Meter)

    @Delete
    suspend fun deleteMeter(meter: Meter)

    @Query("DELETE FROM meters WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM meters")
    fun getAllMeters(): Flow<List<Meter>>

    @Query("SELECT * FROM meters WHERE type = :type AND userId = :userId ORDER BY date DESC LIMIT 1")
    fun getLatestMeterByType(type: String, userId: Long): Flow<Meter?>

    @Query("SELECT * FROM meters WHERE type = :type AND userId = :userId ORDER BY date DESC LIMIT 1")
    suspend fun getLatestMeterByTypeSync(type: String, userId: Long): Meter?

    @Query("SELECT * FROM meters WHERE type = :type AND userId = :userId ORDER BY date DESC")
    suspend fun getMeterHistoryByType(type: String, userId: Long): List<Meter>
}
