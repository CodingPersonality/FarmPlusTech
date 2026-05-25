package com.patel.farmplustech.domain.model



/**
 * A generic class that holds a value with its loading status.
 * Used throughout the app to represent the state of an operation (Network, DB, UseCase).
 */
sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>
    
    data class Error(
        val exception: Throwable,
        val message: String? = null
    ) : AppResult<Nothing>
    
    data object Loading : AppResult<Nothing>
}

/**
 * Extension property to check if the result is a Success
 */
val <T> AppResult<T>.succeeded: Boolean
    get() = this is AppResult.Success && data != null
