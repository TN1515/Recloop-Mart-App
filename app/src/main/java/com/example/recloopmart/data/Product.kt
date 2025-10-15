package com.example.recloopmart.data

import androidx.annotation.DrawableRes

enum class ProductStatus {
    PUBLISHED,
    DRAFT
}

data class Product(
    val id: String,
    val name: String,
    val priceDisplay: String,
    val quantityDisplay: String,
    val status: ProductStatus,
    @DrawableRes val imageResId: Int
)



