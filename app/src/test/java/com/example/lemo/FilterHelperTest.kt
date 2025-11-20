package com.example.lemo

import org.junit.Test
import org.junit.Assert.*
import com.example.lemo.FilterHelper
import com.example.lemo.FilterType

class FilterHelperTest {

    @Test
    fun filterProducts_filterTypeDessert_croissantReturned() {
        // Arrange
        val sampleProductsList = listOf(
            ProductItem(title = "Black tea", price = 3.00, category = "Drinks", R.drawable.black_tea),
            ProductItem(title = "Croissant", price = 7.00, category = "Dessert", R.drawable.croissant),
            ProductItem(title = "Bouillabaisse", price = 20.00, category = "Food", R.drawable.bouillabaisse)
        )

        // Act
        val result = FilterHelper.filterProducts(sampleProductsList, FilterType.Dessert)

        // Assert
        assertEquals(1, result.size)
        assertEquals("Croissant", result[0].title)
        assertEquals("Dessert", result[0].category)
    }
}