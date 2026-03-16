package com.sitidom.app.data.repository

import com.sitidom.app.data.dao.PaymentDao
import com.sitidom.app.data.model.Payment
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PaymentRepository @Inject constructor(
    private val paymentDao: PaymentDao
) {
    
    fun getAllPayments(): Flow<List<Payment>> = paymentDao.getAllPayments()
    
    fun getPaymentsByUserId(userId: Long): Flow<List<Payment>> = paymentDao.getPaymentsByUserId(userId)
    
    fun getPaymentById(id: Long): Flow<Payment?> = paymentDao.getPaymentById(id)
    
    suspend fun insertPayment(payment: Payment): Long = paymentDao.insertPayment(payment)
    
    suspend fun updatePayment(payment: Payment) = paymentDao.updatePayment(payment)
    
    suspend fun deletePayment(payment: Payment) = paymentDao.deletePayment(payment)
    
    suspend fun deletePaymentById(id: Long) = paymentDao.deletePaymentById(id)
    
    suspend fun getTotalDebt(userId: Long): Double {
        val payments = paymentDao.getPaymentsByUserIdSync(userId)
        return payments.filter { !it.paid }.sumOf { it.amount }
    }
}