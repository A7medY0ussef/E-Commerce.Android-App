package com.example.ecommerce.core.utils

import kotlin.coroutines.cancellation.CancellationException

sealed interface Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>
    data class Error(val message: String) : Resource<Nothing>
}

suspend fun <T> safeApiCall(call: suspend () -> T): Resource<T> =
    try {
        Resource.Success(call())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Resource.Error(e.message ?: "Something went wrong")
    }