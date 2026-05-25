package com.patel.farmplustech.core.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import timber.log.Timber

/**
 * A boilerplate template for a RemoteMediator.
 * Subclass this to sync paginated data from an API into Room database.
 */
@OptIn(ExperimentalPagingApi::class)
abstract class BaseRemoteMediator<Entity : Any> : RemoteMediator<Int, Entity>() {

    protected abstract suspend fun fetchFromApi(page: Int): List<Entity>
    protected abstract suspend fun saveToDb(items: List<Entity>, clearOldData: Boolean)
    protected abstract suspend fun getRemoteKeyForFirstItem(state: PagingState<Int, Entity>): Int?
    protected abstract suspend fun getRemoteKeyForLastItem(state: PagingState<Int, Entity>): Int?
    protected abstract suspend fun getRemoteKeyClosestToCurrentPosition(state: PagingState<Int, Entity>): Int?

    @Suppress("ReturnCount")
    override suspend fun load(loadType: LoadType, state: PagingState<Int, Entity>): MediatorResult {
        val page = when (loadType) {
            LoadType.REFRESH -> {
                val remoteKey = getRemoteKeyClosestToCurrentPosition(state)
                remoteKey ?: 1
            }
            LoadType.PREPEND -> {
                val remoteKey = getRemoteKeyForFirstItem(state)
                val prevKey = remoteKey ?: return MediatorResult.Success(endOfPaginationReached = true)
                prevKey
            }
            LoadType.APPEND -> {
                val remoteKey = getRemoteKeyForLastItem(state)
                val nextKey = remoteKey ?: return MediatorResult.Success(endOfPaginationReached = true)
                nextKey
            }
        }

        return try {
            val response = fetchFromApi(page)
            val endOfPaginationReached = response.isEmpty()
            
            saveToDb(response, loadType == LoadType.REFRESH)

            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Timber.e(e, "RemoteMediator failed to sync page $page")
            MediatorResult.Error(e)
        }
    }
}
