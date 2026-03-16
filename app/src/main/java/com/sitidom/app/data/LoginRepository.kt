package com.sitidom.app.data

import android.content.SharedPreferences
import com.google.gson.Gson
import com.sitidom.app.data.model.LoginResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import java.lang.Exception
import java.lang.IllegalStateException

/**
 * Универсальный репозиторий для логина.
 *
 * Реализован устойчивый вызов api.login(...) через reflection, чтобы корректно работать
 * с разными возможными сигнатурами ApiService (Map / LoginRequest / Response<LoginResponse> / Result<...>).
 *
 * prefs — обычный SharedPreferences (передаётся из Activity).
 */
class LoginRepository(
    private val api: Any, // здесь передаётся экземпляр ApiService
    private val prefs: SharedPreferences
) {

    companion object {
        const val KEY_USER_ID = "USER_ID"
        const val KEY_IS_SPECIAL = "IS_SPECIAL_USER"
        const val KEY_AUTH_TOKEN = "AUTH_TOKEN"
    }

    /**
     * Подготовка "payload" в виде map.
     * Используется как основа для преобразования в нужный тип аргумента.
     */
    private fun buildLoginMapForAccount(accountNumber: String): Map<String, String> {
        return mapOf("loginType" to "account", "accountNumber" to accountNumber)
    }

    private fun buildLoginMapForAddress(
        city: String,
        street: String,
        house: String,
        apartment: String,
        contract: String
    ): Map<String, String> {
        return mapOf(
            "loginType" to "address",
            "city" to city,
            "street" to street,
            "house" to house,
            "apartment" to apartment,
            "contract" to contract
        )
    }

    /**
     * Универсальный вызов метода login у ApiService через reflection.
     * Возвращает "сырое" значение (Any?) — которое затем нормализуется в LoginResponse.
     */
    private suspend fun invokeLoginApi(payload: Map<String, String>): Any? {
        return withContext(Dispatchers.IO) {
            try {
                val svcClass = api::class.java
                val method = svcClass.methods.firstOrNull { m ->
                    m.name.equals("login", ignoreCase = true) && m.parameterTypes.size == 1
                } ?: throw NoSuchMethodException("ApiService.login(...) not found")

                val paramType = method.parameterTypes[0]
                val gson = Gson()

                // Если параметр — Map, передаём map напрямую
                val arg: Any = when {
                    Map::class.java.isAssignableFrom(paramType) ||
                            java.util.Map::class.java.isAssignableFrom(paramType) -> {
                        // Если ожидается конкретно Map<*,*>, передаём LinkedHashMap
                        HashMap(payload)
                    }
                    else -> {
                        // Попробуем сериализовать payload в JSON и десериализовать в требуемый тип
                        val json = gson.toJson(payload)
                        gson.fromJson(json, paramType)
                    }
                }

                // Вызов метода
                val raw = method.invoke(api, arg)
                raw
            } catch (e: Exception) {
                throw e
            }
        }
    }

    /**
     * Нормализует "сырое" значение ответа в LoginResponse?:
     * Поддерживает:
     *  - LoginResponse
     *  - retrofit2.Response<LoginResponse>
     *  - kotlin.Result<...> с внутренним Response/LoginResponse
     */
    private fun normalizeToLoginResponse(raw: Any?): LoginResponse? {
        return when (raw) {
            is LoginResponse -> raw
            is Response<*> -> raw.body() as? LoginResponse
            is kotlin.Result<*> -> {
                val inner = raw.getOrNull()
                when (inner) {
                    is LoginResponse -> inner
                    is Response<*> -> inner.body() as? LoginResponse
                    else -> null
                }
            }
            else -> null
        }
    }

    /**
     * Логин по лицевому счёту.
     */
    suspend fun loginByAccount(accountNumber: String): Result<LoginResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val payload = buildLoginMapForAccount(accountNumber)
                val raw = invokeLoginApi(payload)
                val resp = normalizeToLoginResponse(raw)

                if (resp != null && resp.success && resp.userId != null) {
                    // Сохраняем авторизационные данные
                    prefs.edit()
                        .putString(KEY_USER_ID, resp.userId)
                        .putBoolean(KEY_IS_SPECIAL, resp.isSpecialUser)
                        .putString(KEY_AUTH_TOKEN, resp.token ?: "")
                        .apply()
                    Result.success(resp)
                } else {
                    val err = resp?.error ?: "Неизвестная ошибка авторизации"
                    Result.failure(Exception(err))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Логин по адресу.
     */
    suspend fun loginByAddress(
        city: String,
        street: String,
        house: String,
        apartment: String,
        contract: String
    ): Result<LoginResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val payload = buildLoginMapForAddress(city, street, house, apartment, contract)
                val raw = invokeLoginApi(payload)
                val resp = normalizeToLoginResponse(raw)

                if (resp != null && resp.success && resp.userId != null) {
                    prefs.edit()
                        .putString(KEY_USER_ID, resp.userId)
                        .putBoolean(KEY_IS_SPECIAL, resp.isSpecialUser)
                        .putString(KEY_AUTH_TOKEN, resp.token ?: "")
                        .apply()
                    Result.success(resp)
                } else {
                    val err = resp?.error ?: "Неизвестная ошибка авторизации"
                    Result.failure(Exception(err))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}