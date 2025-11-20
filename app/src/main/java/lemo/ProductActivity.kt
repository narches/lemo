package com.example.lemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.lemo.ProductDetails   // <-- IMPORTANT IMPORT
import com.example.lemo.ProductItem

class ProductActivity : ComponentActivity() {

    companion object {
        const val KEY_TITLE = "title"
        const val KEY_PRICE = "price"
        const val KEY_IMAGE = "image"
        const val KEY_CATEGORY = "category"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = intent.getStringExtra(KEY_TITLE) ?: ""
        val price = intent.getDoubleExtra(KEY_PRICE, 0.0)
        val image = intent.getIntExtra(KEY_IMAGE, 0)
        val category = intent.getStringExtra(KEY_CATEGORY) ?: ""

        val productItem = ProductItem(title, price, category, image)

        setContent {
            ProductDetails(productItem)
        }
    }
}
