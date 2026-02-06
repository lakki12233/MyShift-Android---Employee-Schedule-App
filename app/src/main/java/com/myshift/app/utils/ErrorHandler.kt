package com.myshift.app.utils

import timber.log.Timber
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object ErrorHandler {
    
    fun getErrorMessage(exception: Exception): String {
        Timber.e(exception, "Error occurred")
        
        return when (exception) {
            is UnknownHostException -> {
                "No internet connection. Please check your network."
            }
            is SocketTimeoutException -> {
                "Request timed out. Please try again."
            }
            is IOException -> {
                "Network error occurred. Please check your connection."
            }
            else -> {
                exception.message ?: "An unexpected error occurred"
            }
        }
    }
    
    fun logPerformance(operationName: String, duration: Long) {
        when {
            duration < 1000 -> Timber.d("$operationName completed in ${duration}ms - FAST")
            duration < 3000 -> Timber.i("$operationName completed in ${duration}ms - NORMAL")
            else -> Timber.w("$operationName completed in ${duration}ms - SLOW")
        }
    }
}
