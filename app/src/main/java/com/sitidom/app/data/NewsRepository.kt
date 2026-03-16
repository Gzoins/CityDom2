package com.sitidom.app.data

import com.sitidom.app.data.model.NewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class NewsRepository(private val apiService: ApiService) {
    
    suspend fun fetchNews(urgentOnly: Boolean = false): Result<List<NewsItem>> {
        return try {
            val response = apiService.getNews(if (urgentOnly) "urgent" else null)
            if (response.isSuccessful) {
                response.body()?.let { newsList ->
                    Result.success(newsList)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("API error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}