// CartActivity.kt
package com.example.lab

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {
    private lateinit var cartAdapter: CartAdapter
    private lateinit var cartRecyclerView: RecyclerView
    private lateinit var totalPriceTextView: TextView
    private lateinit var checkoutButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // Инициализация элементов UI
        cartRecyclerView = findViewById(R.id.cartRecyclerView)
        totalPriceTextView = findViewById(R.id.totalPriceTextView)
        checkoutButton = findViewById(R.id.checkoutButton)

        // Настройка кнопки "Назад"
        findViewById<ImageView>(R.id.backButton).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }

        // Настройка RecyclerView
        cartAdapter = CartAdapter(CartManager.cartItems) { item, position ->
            updateTotalPrice()
        }
        cartRecyclerView.layoutManager = LinearLayoutManager(this)
        cartRecyclerView.adapter = cartAdapter

        // Обновление общей суммы
        updateTotalPrice()

        // Обработчик кнопки оформления заказа
        checkoutButton.setOnClickListener {
            // Здесь можно добавить логику оформления заказа
            if (CartManager.cartItems.isNotEmpty()) {
                CartManager.clearCart()
                cartAdapter.notifyDataSetChanged()
                updateTotalPrice()
                // Показать сообщение об успешном оформлении
            }
        }
    }

    private fun updateTotalPrice() {
        val total = CartManager.cartItems.sumOf {
            it.price.replace(" руб.", "").replace(" ", "").toInt() * it.quantity
        }
        totalPriceTextView.text = "Итого: ${total} руб."
    }

    override fun onResume() {
        super.onResume()
        cartAdapter.notifyDataSetChanged()
        updateTotalPrice()
    }
}