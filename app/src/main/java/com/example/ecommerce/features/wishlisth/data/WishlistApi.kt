package com.example.ecommerce.features.wishlisth.data

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface WishlistApi {
    @GET("wishlist")
    suspend fun getWishlist(): WishlistResponse

    @DELETE("wishlist/{id}")
    suspend fun remove(@Path("id") productId: String)

    @POST("cart")
    suspend fun addToCart(@Body body: AddToCartRequest)
}