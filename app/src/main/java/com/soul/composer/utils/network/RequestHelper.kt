package com.soul.composer.utils.network

import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import retrofit2.Response
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLHandshakeException

private const val TAG = "RequestHelper"

fun <T> safeApiCall(apiCall: suspend () -> Response<T>): Flow<RequestState<T>> = flow {
    emit(RequestState.InProgress)
    try {
        val response = apiCall()
        val body = response.body()
        if (response.isSuccessful && body != null) {
            emit(RequestState.Successful(body))
        } else {
            emit(RequestState.Failed(handleApiException(HttpException(response))))
        }
    } catch (cancellation: CancellationException) {
        throw cancellation
    } catch (throwable: Throwable) {
        Log.w(TAG, "safeApiCall failed", throwable)
        emit(RequestState.Failed(handleApiException(throwable)))
    }
}

fun handleApiException(throwable: Throwable): ApiException = when (throwable) {
    is HttpException -> when (throwable.code()) {
        400 -> ApiException.BadRequest()
        401 -> ApiException.Unauthorized()
        403 -> ApiException.Forbidden()
        404 -> ApiException.NotFound()
        408 -> ApiException.Timeout()
        429 -> ApiException.TooManyRequests()
        500 -> ApiException.InternalServerError()
        503 -> ApiException.ServiceUnavailable()
        else -> ApiException.Unknown("HTTP ${throwable.code()}")
    }
    is UnknownHostException -> ApiException.NoInternetConnection()
    is SocketTimeoutException -> ApiException.Timeout()
    is SSLHandshakeException -> ApiException.SslHandshake()
    is java.io.IOException -> ApiException.NetworkError()
    else -> ApiException.Unknown(throwable.message)
}
