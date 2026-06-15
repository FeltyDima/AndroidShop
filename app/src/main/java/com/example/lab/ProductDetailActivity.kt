package com.example.lab

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ProductDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val image = findViewById<ImageView>(R.id.productImage)
        val price = findViewById<TextView>(R.id.productPrice)
        val descriptionView = findViewById<TextView>(R.id.productDescription)
        val titleView = findViewById<TextView>(R.id.productTitle)
        val addToCartButton = findViewById<MaterialButton>(R.id.addToCartButton)

        val description = intent.getStringExtra("description")
        val imageResId = intent.getIntExtra("imageResId", 0)
        val priceText = intent.getStringExtra("price")
        val title = intent.getStringExtra("title")

        image.setImageResource(imageResId)
        price.text = priceText
        descriptionView.text = description
        titleView.text = title

        addToCartButton.setOnClickListener {
            val item = CartItem(
                title = title ?: "",
                price = priceText ?: "",
                imageResId = imageResId,
                description = description ?: ""
            )
            CartManager.addItem(item)
            addToCartButton.text = "Добавлено в корзину"
            addToCartButton.isEnabled = false
        }

        // Обработчик для иконки корзины в верхнем меню
        findViewById<ImageView>(R.id.cartIcon).setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.homeIcon).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }
}