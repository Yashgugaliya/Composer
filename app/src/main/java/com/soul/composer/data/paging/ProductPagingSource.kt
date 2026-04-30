package com.soul.composer.data.paging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import coil3.network.HttpException
import com.soul.composer.data.api.ApiService
import com.soul.composer.data.model.Product
import com.soul.composer.utils.network.handleApiException
import kotlinx.coroutines.CancellationException

class ProductPagingSource(
    private val apiService: ApiService,
) : PagingSource<Int, Product>() {
    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(PAGE_SIZE)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(PAGE_SIZE)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Product> {
        val skip = params.key ?: 0
        return try {
            val response = apiService.getProducts(skip, PAGE_SIZE)
            val body = response.body()
            if (!response.isSuccessful || body == null) {
                return LoadResult.Error(handleApiException(retrofit2.HttpException(response)))
            }
            Log.d("", "Yash called ")
            val data = body.products
            LoadResult.Page(
                data = data,
                prevKey = if (skip == 0) null else skip - PAGE_SIZE,
                nextKey = if (data.isEmpty()) null else skip + PAGE_SIZE
            )

        } catch (c: CancellationException) {
            throw c
        } catch (t: Throwable) {
            LoadResult.Error(handleApiException(t))
        }
    }

    companion object {
        const val PAGE_SIZE = 20
    }
}