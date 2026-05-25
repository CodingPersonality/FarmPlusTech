// File: app/src/main/java/com/patel/farmplustech/core/util/SafeApiCall.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.core.util

import com.patel.farmplustech.domain.model.AppResult
import retrofit2.HttpException
import timber.log.Timber
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Executes a network [apiCall] safely, mapping all exceptions to [AppResult].
 *
 * Catch order:
 * 1. [CancellationException] — always rethrow; never swallow coroutine cancellation.
 * 2. [IOException] — covers all network I/O issues (no connection, timeout, etc.).
 *    NOTE: [HttpException] extends [IOException], so it is caught here. The Retrofit
 *    HttpException check is done inside via type checking to give specific HTTP error info.
 * 3. [Exception] — fallback for all other unexpected errors.
 */
@Suppress("RethrowCaughtException", "TooGenericExceptionCaught")
suspend fun <T> safeApiCall(
    apiCall: suspend () -> T
): AppResult<T> {
    return try {
        AppResult.Success(apiCall())
    } catch (e: CancellationException) {
        // Rule 1: Always rethrow CancellationException — never swallow it
        throw e
    } catch (e: HttpException) {
        // Rule 2a: HttpException (specific HTTP errors — 4xx, 5xx) — caught before IOException
        // because HttpException IS an IOException; this catch must precede the IOException catch
        Timber.e(e, "HTTP error: ${e.code()}")
        AppResult.Error(
            exception = e,
            message = "Server error ${e.code()}: ${e.message()}"
        )
    } catch (e: IOException) {
        // Rule 2b: Generic IO/network errors (no connection, timeout, etc.)
        Timber.e(e, "Network IO error")
        AppResult.Error(
            exception = e,
            message = "Network error. Check your connection and try again."
        )
    } catch (e: Exception) {
        // Rule 3: Fallback for all other unexpected failures
        Timber.e(e, "Unexpected API call failure")
        AppResult.Error(
            exception = e,
            message = e.localizedMessage ?: "An unexpected error occurred."
        )
    }
}


