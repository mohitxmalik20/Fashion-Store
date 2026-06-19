package com.example.fashionstore.data

data class TopProduct(
    val title: String,
    val price: Double,
    val originalPrice: Double
)
val itemsList = listOf(
    TopProduct("Men's Harrington Jacket", 148.00, 169.99),
    TopProduct("Max Cirro Men's Slides", 55.00, 100.97),
    TopProduct("Men's Leather Jacket", 200.00, 249.99),
    TopProduct("Max Oversized Men's T-Shirt", 155.00, 166.97)

)