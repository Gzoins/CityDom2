package com.sitidom.app.data.dao

import androidx.room.*
import com.sitidom.app.data.model.Payment
import kotlinx.coroutines.flow.Flow

@Dao
interface PaymentDao {
    @Query("SELECT * FROM payments WHERE userId = :userId ORDER BY date DESC")
    fun getPaymentsByUserId(userId: Long): Flow<List<Payment>>

    @Query("SELECT * FROM payments WHERE userId = :userId ORDER BY date DESC")
    suspend fun getPaymentsByUserIdSync(userId: Long): List<Payment>

    @Query("SELECT * FROM payments WHERE id = :id")
    fun getPaymentById(id: Long): Flow<Payment?>

    @Insert
    suspend fun insert(payment: Payment): Long

    @Insert
    suspend fun insertPayment(payment: Payment): Long

    @Update
    suspend fun update(payment: Payment)

    @Update
    suspend fun updatePayment(payment: Payment)

    @Delete
    suspend fun delete(payment: Payment)

    @Delete
    suspend fun deletePayment(payment: Payment)

    @Query("DELETE FROM payments WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM payments WHERE id = :id")
    suspend fun deletePaymentById(id: Long)

    @Query("SELECT * FROM payments")
    fun getAllPayments(): Flow<List<Payment>>

    @Query("SELECT SUM(amount) FROM payments WHERE userId = :userId")
    suspend fun getTotalPayments(userId: Long): Double?
}
