package com.sitidom.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sitidom.app.data.dao.MeterDao
import com.sitidom.app.data.dao.NewsDao
import com.sitidom.app.data.dao.PaymentDao
import com.sitidom.app.data.dao.UserDao
import com.sitidom.app.data.model.User
import com.sitidom.app.data.model.Meter
import com.sitidom.app.data.model.NewsItem
import com.sitidom.app.data.model.Payment

@Database(
    entities = [User::class, Meter::class, NewsItem::class, Payment::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun meterDao(): MeterDao
    abstract fun newsDao(): NewsDao
    abstract fun paymentDao(): PaymentDao
}