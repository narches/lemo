package com.example.lemo




object SortHelper {

    fun sortProducts(productsList: List<ProductItem>, sortType: SortType): List<ProductItem> {
        return when (sortType) {
            SortType.None -> productsList
            SortType.PriceAsc -> productsList.sortedBy { it.price }
            SortType.PriceDesc -> productsList.sortedByDescending { it.price }
            SortType.TitleAsc -> productsList.sortedBy { it.title }
        }
    }
}

enum class SortType {
    None, PriceAsc, PriceDesc, TitleAsc
}
