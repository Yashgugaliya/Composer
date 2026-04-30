package com.soul.composer.utils.network

sealed interface RequestState<out T> {
    data object InProgress : RequestState<Nothing>
    data class Successful<T>(val data: T) : RequestState<T>
    data class Failed(val exception: ApiException) : RequestState<Nothing> {
        val message: String get() = exception.message ?: "Unknown error."
    }
}
