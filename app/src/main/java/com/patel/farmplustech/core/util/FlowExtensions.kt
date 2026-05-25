// File: app/src/main/java/com/patel/farmplustech/core/util/FlowExtensions.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.core.util

import com.patel.farmplustech.domain.model.AppResult

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn

private const val STOP_TIMEOUT_MILLIS = 5_000L

/**
 * Converts a [Flow] to a [StateFlow] using [SharingStarted.WhileSubscribed] with a 5-second
 * stop timeout. This pattern preserves state across recompositions and configuration changes
 * while freeing resources when there are no active subscribers for more than 5 seconds.
 */
fun <T> Flow<T>.stateInWhileSubscribed(
    scope: CoroutineScope,
    initialValue: T
): StateFlow<T> = stateIn(
    scope = scope,
    started = SharingStarted.WhileSubscribed(stopTimeoutMillis = STOP_TIMEOUT_MILLIS),
    initialValue = initialValue
)

/**
 * Executes [action] when the [Flow] emits an [AppResult.Success] value.
 * Does not interfere with downstream collection.
 */
fun <T> Flow<AppResult<T>>.onSuccess(action: suspend (T) -> Unit): Flow<AppResult<T>> =
    onEach { result ->
        if (result is AppResult.Success) {
            action(result.data)
        }
    }

/**
 * Executes [action] when the [Flow] emits an [AppResult.Error] value.
 * Does not interfere with downstream collection.
 */
fun <T> Flow<AppResult<T>>.onError(
    action: suspend (exception: Throwable, message: String?) -> Unit
): Flow<AppResult<T>> =
    onEach { result ->
        if (result is AppResult.Error) {
            action(result.exception, result.message)
        }
    }

/**
 * Executes [action] when the [Flow] emits [AppResult.Loading].
 * Does not interfere with downstream collection.
 */
fun <T> Flow<AppResult<T>>.onLoading(action: suspend () -> Unit): Flow<AppResult<T>> =
    onEach { result ->
        if (result is AppResult.Loading) {
            action()
        }
    }
