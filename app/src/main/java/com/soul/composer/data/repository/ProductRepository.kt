package com.soul.composer.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.soul.composer.data.api.ApiService
import com.soul.composer.data.model.Product
import com.soul.composer.data.paging.ProductPagingSource
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class ProductRepository @Inject constructor(
    private val apiService: ApiService,
) {
    fun getProducts():Flow<PagingData<Product>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            prefetchDistance = 5,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { ProductPagingSource(apiService)}
    ).flow


}
