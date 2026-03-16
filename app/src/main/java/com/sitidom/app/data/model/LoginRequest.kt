package com.sitidom.app.data.model

import kotlinx.serialization.Serializable

@Serializable
sealed class LoginRequest {
    data class ByAccount(
        val accountNumber: String
    ) : LoginRequest()

    data class ByAddress(
        val city: String,
        val street: String,
        val house: String,
        val apartment: String,
        val contract: String
    ) : LoginRequest()
}
