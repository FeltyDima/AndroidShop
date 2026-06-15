// CartManager.kt
package com.example.lab

object CartManager {
    val cartItems = mutableListOf<CartItem>()

    fun addItem(item: CartItem) {
        val existingItem = cartItems.find { it.title == item.title }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(item)
        }
    }

    fun removeItem(item: CartItem) {
        cartItems.remove(item)
    }

    fun updateItem(item: CartItem) {
        // Обновление происходит автоматически, так как мы работаем с ссылками
    }

    fun clearCart() {
        cartItems.clear()
    }
}