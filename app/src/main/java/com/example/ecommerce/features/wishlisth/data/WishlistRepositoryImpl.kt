package com.example.ecommerce.features.wishlisth.data

import com.example.ecommerce.core.utils.safeApiCall
import com.example.ecommerce.features.wishlisth.domain.WishlistRepository
import javax.inject.Inject

class WishlistRepositoryImpl @Inject constructor(
    private val api: WishlistApi
) : WishlistRepository {

    override suspend fun getWishlist() = safeApiCall {
        api.getWishlist().data.orEmpty().map { it.toDomain() }
    }

    override suspend fun remove(productId: String) = safeApiCall {
        api.remove(productId)
    }

    override suspend fun addToCart(productId: String) = safeApiCall {
        api.addToCart(AddToCartRequest(productId))
    }
}