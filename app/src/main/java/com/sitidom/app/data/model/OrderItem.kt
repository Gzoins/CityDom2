package com.sitidom.app.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class OrderItem(
    val service: String,
    val date: String,
    val status: String,
    val comment: String?,
    val cancelReason: String?,
    val icon: ImageVector
)
