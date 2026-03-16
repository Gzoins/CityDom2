package com.sitidom.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val success: Boolean,
    val userId: String?,
    val isSpecialUser: Boolean,
    val error: String?,
    val token: String?
)
