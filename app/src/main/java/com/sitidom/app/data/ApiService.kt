package com.sitidom.app.data

import com.sitidom.app.data.model.LoginRequest
import com.sitidom.app.data.model.LoginResponse
import com.sitidom.app.data.model.NewsItem
import com.sitidom.app.data.model.OrderItem
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
    
    @GET("api/news")
    suspend fun getNews(@Query("tag") tag: String?): Response<List<NewsItem>>
    
    @GET("api/orders")
    suspend fun getOrders(): Response<List<OrderItem>>
    
    @POST("api/orders")
    suspend fun submitOrder(@Body order: OrderItem): Response<OrderItem>
}