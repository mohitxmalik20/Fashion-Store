package com.example.fashionstore.data

data class NewItem(
    val title: String,
    val price: Double,
        )

val newinList = listOf(
    NewItem("Premium Winter Hoodie", 185.00),
    NewItem("Classic Leather Boots", 299.00),
    NewItem("Oversized Graphic Tee", 45.00),
    NewItem("Urban Tech Backpack", 120.00),
    NewItem("Slim Fit Denim Jeans", 75.00),
    NewItem("Sport Fleece Joggers", 60.00),
    NewItem("Minimalist Wristwatch", 150.00),
    NewItem("Knitted Cotton Beanie", 125.00)
)