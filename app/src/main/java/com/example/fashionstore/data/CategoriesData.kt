package com.example.fashionstore.data

import android.icu.text.ListFormatter
import com.example.fashionstore.R

data class CategoryItem(
    val item : String,
    val imageRes: Int
)

val categoriesList = listOf(
    CategoryItem("Hoodies", R.drawable.hoodie),
    CategoryItem("T-Shirts", R.drawable.tshirts),
    CategoryItem("Shorts", R.drawable.shorts),
    CategoryItem("Shoes", R.drawable.shoes),
    CategoryItem("Bag", R.drawable.bag),

)