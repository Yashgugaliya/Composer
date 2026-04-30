package com.soul.composer.utils.network

sealed class ApiException(message: String) : Exception(message) {

    class BadRequest : ApiException("Bad request.")
    class Unauthorized : ApiException("Unauthorized. Please check your credentials.")
    class Forbidden : ApiException("Access forbidden.")
    class NotFound : ApiException("Not found.")
    class Timeout : ApiException("Request timed out. Please try again.")
    class TooManyRequests : ApiException("Too many requests. Please slow down.")

    class InternalServerError : ApiException("Internal server error.")
    class ServiceUnavailable : ApiException("Service unavailable. Please try again later.")

    class NoInternetConnection : ApiException("No internet connection.")
    class NetworkError : ApiException("Network error.")
    class SslHandshake : ApiException("Secure connection failed.")

    class Unknown(detail: String? = null) : ApiException(detail ?: "An unknown error occurred.")
}