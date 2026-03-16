package com.sitidom.app.di

import android.content.Context
import androidx.room.Room
import com.sitidom.app.data.database.AppDatabase
import com.sitidom.app.data.dao.UserDao
import com.sitidom.app.data.dao.MeterDao
import com.sitidom.app.data.dao.NewsDao
import com.sitidom.app.data.dao.PaymentDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "sitidom_database"
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    fun provideUserDao(database: AppDatabase): UserDao = database.userDao()

    @Provides
    fun provideMeterDao(database: AppDatabase): MeterDao = database.meterDao()

    @Provides
    fun provideNewsDao(database: AppDatabase): NewsDao = database.newsDao()

    @Provides
    fun providePaymentDao(database: AppDatabase): PaymentDao = database.paymentDao()
}