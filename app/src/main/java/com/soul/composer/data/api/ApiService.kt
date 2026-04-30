package com.soul.composer.data.api

import com.soul.composer.data.model.ProductResp
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("products")
    suspend fun getProducts(
        @Query("skip") skip: Int,
        @Query("limit")limit: Int
    ): Response<ProductResp>
}