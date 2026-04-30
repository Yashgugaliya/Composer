package com.soul.composer.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductResp(
    @SerialName("products") val products: ArrayList<Product> = arrayListOf(),
    @SerialName("total") val total: Int? = null,
    @SerialName("skip") val skip: Int? = null,
    @SerialName("limit") val limit: Int? = null
)
