package com.example.ecommerce.features.wishlisth.domain

data class Product(
    val id: String,
    val title: String,
    val imageUrl: String,
    val price: Int,
    val oldPrice: Int?
)
