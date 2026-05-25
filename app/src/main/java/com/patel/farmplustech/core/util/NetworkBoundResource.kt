package com.patel.farmplustech.core.util

import com.patel.farmplustech.domain.model.AppResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

/**
 * A generic utility to build offline-first repositories.
 * It coordinates fetching from the local database, deciding whether to fetch from the network,
 * fetching from the network, and saving the result back to the local database.
 *
 * @param ResultType The type of data stored in the local database.
 * @param RequestType The type of data returned by the network API.
 */
@Suppress("RethrowCaughtException", "TooGenericExceptionCaught")
inline fun <ResultType, RequestType> networkBoundResource(
    crossinline query: () -> Flow<ResultType>,
    crossinline fetch: suspend () -> RequestType,
    crossinline saveFetchResult: suspend (RequestType) -> Unit,
    crossinline onFetchFailed: (Throwable) -> Unit = { },
    crossinline shouldFetch: (ResultType) -> Boolean = { true }
): Flow<AppResult<ResultType>> = flow {
    // 1. Emit loading state
    emit(AppResult.Loading)

    val data = query().first()

    try {
        // 2. Decide if we need to fetch fresh data from the network
        if (shouldFetch(data)) {
            // Fetch from network
            val fetchResult = fetch()
            // Save to database
            saveFetchResult(fetchResult)
            
            // 3. Emit success state with the newly updated local data
            // We use emitAll to continuously observe the local DB for future changes
            emitAll(query().map { AppResult.Success(it) })
        } else {
            // 4. If no fetch needed, just emit the local data as success
            emitAll(query().map { AppResult.Success(it) })
        }
    } catch (e: Exception) {
        // 5. If network or save fails, emit error state
        onFetchFailed(e)
        emit(AppResult.Error(e, e.message ?: "An unknown error occurred"))
    }
}
