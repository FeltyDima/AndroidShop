package com.example.lab

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        db = DatabaseHelper(this)
        val products = db.getProducts()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Обработчик для иконки корзины в верхнем меню
        findViewById<ImageView>(R.id.cartIcon).setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        val card1 = findViewById<LinearLayout>(R.id.productCard1)
        card1.setOnClickListener {
            val intent = Intent(this, ProductDetailActivity::class.java)
            val product = products[0]

            intent.putExtra("title", product.title)
            intent.putExtra("price", product.price)
            intent.putExtra("imageResId", product.imageResId)
            intent.putExtra("description", product.description)

            startActivity(intent)
        }

        val card2 = findViewById<LinearLayout>(R.id.productCard2)
        card2.setOnClickListener {
            val intent = Intent(this, ProductDetailActivity::class.java)
            val product = products[1]

            intent.putExtra("title", product.title)
            intent.putExtra("price", product.price)
            intent.putExtra("imageResId", product.imageResId)
            intent.putExtra("description", product.description)

            startActivity(intent)
        }

        val card3 = findViewById<LinearLayout>(R.id.productCard3)
        card3.setOnClickListener {
            val intent = Intent(this, ProductDetailActivity::class.java)
            val product = products[2]

            intent.putExtra("title", product.title)
            intent.putExtra("price", product.price)
            intent.putExtra("imageResId", product.imageResId)
            intent.putExtra("description", product.description)

            startActivity(intent)
        }

        val card4 = findViewById<LinearLayout>(R.id.productCard4)
        card4.setOnClickListener {
            val intent = Intent(this, ProductDetailActivity::class.java)
            val product = products[3]

            intent.putExtra("title", product.title)
            intent.putExtra("price", product.price)
            intent.putExtra("imageResId", product.imageResId)
            intent.putExtra("description", product.description)

            startActivity(intent)
        }

    }
}
