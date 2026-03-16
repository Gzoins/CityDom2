package com.sitidom.app.data.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class NewsItem(
    @SerialName("id")
    val id: Int,
    
    @SerialName("title")
    val title: String,
    
    @SerialName("content")
    val content: String,
    
    @SerialName("created_at")
    val createdAt: String,
    
    @SerialName("is_urgent")
    val isUrgent: Boolean,
    
    @SerialName("image_url")
    val imageUrl: String?
)
