package com.soul.composer.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Product(
    @SerialName("id") val id: Int? = null,
    @SerialName("title") val title: String? = null,
    @SerialName("discountPercentage") val discountPercentage: Double? = null,
    @SerialName("thumbnail") val thumbnail: String? = null,
    @SerialName("price") val price: Double? = null,
    @SerialName("rating") val rating: Double? = null,
)
