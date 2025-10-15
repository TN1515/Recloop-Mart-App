package com.example.recloopmart.data

class ProductRepository {
    fun getProducts(): List<Product> = listOf(
        Product(
            id = "1",
            name = "Cây trầu bà lá xé",
            priceDisplay = "VND",
            quantityDisplay = "15 sản phẩm",
            status = ProductStatus.PUBLISHED,
            imageResId = android.R.drawable.ic_menu_gallery
        ),
        Product(
            id = "2",
            name = "Chậu cây lưỡi hổ mini",
            priceDisplay = "VND",
            quantityDisplay = "30 sản phẩm",
            status = ProductStatus.PUBLISHED,
            imageResId = android.R.drawable.ic_menu_gallery
        ),
        Product(
            id = "3",
            name = "Hạt giống hoa hướng dương",
            priceDisplay = "VND",
            quantityDisplay = "200 sản phẩm",
            status = ProductStatus.PUBLISHED,
            imageResId = android.R.drawable.ic_menu_gallery
        ),
        Product(
            id = "4",
            name = "Bình tưới cây phun sương",
            priceDisplay = "VND",
            quantityDisplay = "8 sản phẩm",
            status = ProductStatus.DRAFT,
            imageResId = android.R.drawable.ic_menu_gallery
        ),
        Product(
            id = "5",
            name = "Đất hữu cơ trồng rau",
            priceDisplay = "VND",
            quantityDisplay = "50 sản phẩm",
            status = ProductStatus.PUBLISHED,
            imageResId = android.R.drawable.ic_menu_gallery
        )
    )

    fun getProductById(id: String): Product? = getProducts().firstOrNull { it.id == id }
}



