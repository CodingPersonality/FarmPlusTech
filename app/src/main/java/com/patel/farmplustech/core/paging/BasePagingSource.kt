package com.patel.farmplustech.core.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import timber.log.Timber

/**
 * A boilerplate template for a generic PagingSource.
 * Subclass this to load pages of data from a remote API without caching.
 */
abstract class BasePagingSource<Value : Any> : PagingSource<Int, Value>() {

    protected abstract suspend fun loadPage(page: Int): List<Value>

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Value> {
        val page = params.key ?: 1
        return try {
            val response = loadPage(page)
            
            LoadResult.Page(
                data = response,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.isEmpty()) null else page + 1
            )
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Timber.e(e, "PagingSource failed to load page $page")
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Value>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}
