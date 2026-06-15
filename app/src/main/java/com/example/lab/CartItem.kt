// CartItem.kt
package com.example.lab

data class CartItem(
    val title: String,
    val price: String,
    val imageResId: Int,
    val description: String,
    var quantity: Int = 1
)