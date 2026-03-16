package com.sitidom.app.data.dao

import androidx.room.*
import com.sitidom.app.data.model.NewsItem
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM news ORDER BY pubDate DESC")
    fun getAllNews(): Flow<List<NewsItem>>

    @Query("SELECT * FROM news WHERE id = :id")
    fun getNewsById(id: Long): Flow<NewsItem?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(news: NewsItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(news: NewsItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(news: List<NewsItem>)

    @Update
    suspend fun update(news: NewsItem)

    @Delete
    suspend fun delete(news: NewsItem)

    @Delete
    suspend fun deleteNews(news: NewsItem)

    @Query("DELETE FROM news WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM news")
    suspend fun deleteAll()
}
