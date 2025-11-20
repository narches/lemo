package com.example.lemo

object FilterHelper {
    fun filterProducts(
        productsList: List<ProductItem>,
        filterType: FilterType
    ): List<ProductItem> {
        return when (filterType) {
            FilterType.All -> productsList
            FilterType.Drinks -> productsList.filter { it.category == "Drinks" }
            FilterType.Food -> productsList.filter { it.category == "Food" }
            FilterType.Dessert -> productsList.filter { it.category == "Dessert" }
        }
    }
}

enum class FilterType {
    All, Drinks, Food, Dessert
}
