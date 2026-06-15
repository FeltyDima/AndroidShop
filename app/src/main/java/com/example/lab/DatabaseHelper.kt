package com.example.lab

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "shop.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE products(
                id INTEGER PRIMARY KEY,
                title TEXT,
                price TEXT,
                description TEXT,
                imageResId INTEGER
            )
        """)

        insertInitialProducts(db)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS products")
        onCreate(db)
    }

    private fun insertInitialProducts(db: SQLiteDatabase) {

        val products = listOf(

            Product(
                1,
                "Колье Vivienne Westwood Mini Bas",
                "21000",
                "Колье из коллекции Mini Bas с культовым орнаментом Vivienne Westwood. Металл с покрытием, длина регулируется.",
                R.drawable.item1
            ),

            Product(
                2,
                "Подвеска Vivienne Westwood Petite Orb",
                "29000",
                "Подвеска Petite Orb — символ британского панк-стиля. Идеально подходит для подарка.",
                R.drawable.item2
            ),

            Product(
                3,
                "Серьги Vivienne Westwood Mini Bas",
                "23000",
                "Легендарные серьги из серии Mini Bas. Прекрасно подойдут как для повседневного, так и вечернего образа.",
                R.drawable.item3
            ),

            Product(
                4,
                "Кольцо Vivienne Westwood WARWICK",
                "9000",
                "Кольцо WARWICK — сдержаный и элегантный стиль с фирменной гравировкой бренда.",
                R.drawable.item4
            )
        )

        products.forEach {

            val cv = ContentValues()

            cv.put("id", it.id)
            cv.put("title", it.title)
            cv.put("price", it.price)
            cv.put("description", it.description)
            cv.put("imageResId", it.imageResId)

            db.insert("products", null, cv)
        }
    }

    fun getProducts(): MutableList<Product> {

        val products = mutableListOf<Product>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM products",
            null
        )

        while (cursor.moveToNext()) {

            products.add(
                Product(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4)
                )
            )
        }

        cursor.close()

        return products
    }
}