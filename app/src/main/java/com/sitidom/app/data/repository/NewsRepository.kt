package com.sitidom.app.data.repository

import com.sitidom.app.data.ApiService
import com.sitidom.app.data.dao.NewsDao
import com.sitidom.app.data.model.NewsItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NewsRepository @Inject constructor(
    private val newsDao: NewsDao,
    private val apiService: ApiService
) {
    
    fun getAllNews(): Flow<List<NewsItem>> = newsDao.getAllNews()
    
    fun getNewsById(id: Long): Flow<NewsItem?> = newsDao.getNewsById(id)
    
    suspend fun insertNews(news: NewsItem) = newsDao.insertNews(news)
    
    suspend fun deleteNews(news: NewsItem) = newsDao.deleteNews(news)
    
    suspend fun deleteAllNews() = newsDao.deleteAllNews()
    
    suspend fun fetchNewsFromNetwork(): Result<List<NewsItem>> {
        return try {
            // Using mock data for demo since real API may not be available
            val mockNews = listOf(
                NewsItem(
                    title = "Обновление системы оплаты ЖКХ",
                    description = "С 1 апреля внедрена новая система онлайн-оплаты услуг ЖКХ через приложение.",
                    link = "https://example.com/news/1",
                    pubDate = System.currentTimeMillis() - 86400000,
                    imageUrl = null
                ),
                NewsItem(
                    title = "Плановое отключение воды",
                    description = "В связи с ремонтными работами будет временно отключено водоснабжение по адресу ул. Ленина, 15-17.",
                    link = "https://example.com/news/2",
                    pubDate = System.currentTimeMillis() - 172800000,
                    imageUrl = null
                ),
                NewsItem(
                    title = "Новые тарифы на отопление",
                    description = "Утверждены новые тарифы на отопление для жилых помещений. Подробности в приложении.",
                    link = "https://example.com/news/3",
                    pubDate = System.currentTimeMillis() - 259200000,
                    imageUrl = null
                )
            )
            
            // Clear old news and insert new
            deleteAllNews()
            mockNews.forEach { insertNews(it) }
            
            Result.success(mockNews)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}