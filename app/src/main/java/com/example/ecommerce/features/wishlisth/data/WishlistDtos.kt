package com.example.ecommerce.features.wishlisth.data

import com.example.ecommerce.features.wishlisth.domain.Product
import com.google.gson.annotations.SerializedName

data class WishlistResponse(
    val data: List<ProductDto>?
)

data class ProductDto(
    @SerializedName("_id") val id: String,
    val title: String?,
    val imageCover: String?,
    val price: Int?,
    val priceAfterDiscount: Int?
)

data class AddToCartRequest(
    val productId: String
)

fun ProductDto.toDomain() = Product(
    id = id,
    title = title.orEmpty(),
    imageUrl = imageCover.orEmpty(),
    price = priceAfterDiscount ?: price ?: 0,
    oldPrice = if (priceAfterDiscount != null) price else null
)