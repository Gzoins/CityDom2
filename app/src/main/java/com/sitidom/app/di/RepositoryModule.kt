package com.sitidom.app.di

import com.sitidom.app.data.ApiService
import com.sitidom.app.data.SessionManager
import com.sitidom.app.data.network.RetrofitClient
import com.sitidom.app.data.repository.UserRepository
import com.sitidom.app.data.repository.MeterRepository
import com.sitidom.app.data.repository.NewsRepository
import com.sitidom.app.data.repository.PaymentRepository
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
object RepositoryModule {

    @Provides
    @Singleton
    fun provideApiService(): ApiService {
        return RetrofitClient.apiService
    }

    @Provides
    @Singleton
    fun provideSessionManager(@ApplicationContext context: Context): SessionManager {
        return SessionManager(context)
    }

    @Provides
    @Singleton
    fun provideUserRepository(
        userDao: UserDao,
        apiService: ApiService,
        sessionManager: SessionManager
    ): UserRepository {
        return UserRepository(userDao, apiService, sessionManager)
    }

    @Provides
    @Singleton
    fun provideMeterRepository(meterDao: MeterDao): MeterRepository {
        return MeterRepository(meterDao)
    }

    @Provides
    @Singleton
    fun provideNewsRepository(
        newsDao: NewsDao,
        apiService: ApiService
    ): NewsRepository {
        return NewsRepository(newsDao, apiService)
    }

    @Provides
    @Singleton
    fun providePaymentRepository(paymentDao: PaymentDao): PaymentRepository {
        return PaymentRepository(paymentDao)
    }
}