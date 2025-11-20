package com.example.lemo

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.lemo.helpers.FilterHelper
import com.example.lemo.helpers.FilterType
import com.example.lemo.helpers.SortHelper
import com.example.lemo.helpers.SortType
import com.example.lemo.ui.FilterRow
import com.example.lemo.ui.ProductsGrid
import com.example.lemo.ui.SortRow
import com.example.lemo.ui.theme.LemoTheme
import com.example.lemo.model.ProductItem

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemoTheme {
                // Explicitly define types
                var activeFilter by remember { mutableStateOf<FilterType>(FilterType.All) }
                var activeSort by remember { mutableStateOf<SortType>(SortType.AZ) }

                // Compute filtered products
                val filteredProducts = remember(activeFilter, activeSort) {
                    SortHelper.sort(
                        FilterHelper.filter(ProductsWarehouse.productsList, activeFilter),
                        activeSort
                    )
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        topBar = {
                            CenterAlignedTopAppBar(
                                title = { Text("Little Lemon Menu") }
                            )
                        }
                    ) { paddingValues ->
                        Column(modifier = Modifier.fillMaxSize()) {
                            FilterRow(
                                activeFilter = activeFilter,
                                onFilterSelected = { activeFilter = it }
                            )
                            SortRow(
                                activeSort = activeSort,
                                onSortSelected = { activeSort = it }
                            )
                            ProductsGrid(
                                products = filteredProducts,
                                onProductClick = { startProductActivity(it) }
                            )
                        }
                    }
                }
            }
        }
    }

    private fun startProductActivity(product: ProductItem) {
        val intent = Intent(this, ProductActivity::class.java).apply {
            putExtra(ProductActivity.KEY_TITLE, product.title)
            putExtra(ProductActivity.KEY_PRICE, product.price)
            putExtra(ProductActivity.KEY_IMAGE, product.image)
            putExtra(ProductActivity.KEY_CATEGORY, product.category)
        }
        startActivity(intent)
    }
}
