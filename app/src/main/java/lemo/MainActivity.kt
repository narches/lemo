package com.example.lemo

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var menuExpanded by remember { mutableStateOf(false) }
            var filteredProducts by remember { mutableStateOf(ProductsWarehouse.productsList) }

            Box {
                ProductsGrid(
                    products = filteredProducts,
                    startProductActivity = { startProductActivity(it) },
                    onFilterClick = { menuExpanded = true },
                    onSortClick = { menuExpanded = true }
                )

                FilterSortMenu(
                    expanded = menuExpanded,
                    onDismiss = { menuExpanded = false },
                    onSortAZ = {
                        filteredProducts = filteredProducts.sortedBy { it.title }
                    },
                    onSortPriceAsc = {
                        filteredProducts = filteredProducts.sortedBy { it.price }
                    },
                    onSortPriceDesc = {
                        filteredProducts = filteredProducts.sortedByDescending { it.price }
                    },
                    onFilterAll = {
                        filteredProducts = ProductsWarehouse.productsList
                    },
                    onFilterDrinks = {
                        filteredProducts = ProductsWarehouse.productsList.filter { it.category == "Drinks" }
                    },
                    onFilterFood = {
                        filteredProducts = ProductsWarehouse.productsList.filter { it.category == "Food" }
                    },
                    onFilterDessert = {
                        filteredProducts = ProductsWarehouse.productsList.filter { it.category == "Dessert" }
                    }
                )
            }
        }
    }

    private fun startProductActivity(product: ProductItem) {
        val intent = Intent(this, ProductActivity::class.java)
        intent.putExtra(ProductActivity.KEY_TITLE, product.title)
        intent.putExtra(ProductActivity.KEY_PRICE, product.price)
        intent.putExtra(ProductActivity.KEY_CATEGORY, product.category)
        intent.putExtra(ProductActivity.KEY_IMAGE, product.image)
        startActivity(intent)
    }
}
