package com.example.ecommerce.features.wishlisth.domain

import com.example.ecommerce.core.utils.Resource

interface WishlistRepository {
    suspend fun getWishlist(): Resource<List<Product>>
    suspend fun remove(productId: String): Resource<Unit>
    suspend fun addToCart(productId: String): Resource<Unit>
}