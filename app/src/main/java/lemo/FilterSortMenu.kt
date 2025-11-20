package com.example.lemo

import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun FilterSortMenu(
    expanded: Boolean,
    onDismiss: () -> Unit,
    onSortAZ: () -> Unit,
    onSortPriceAsc: () -> Unit,
    onSortPriceDesc: () -> Unit,
    onFilterAll: () -> Unit,
    onFilterDrinks: () -> Unit,
    onFilterFood: () -> Unit,
    onFilterDessert: () -> Unit
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismiss
    ) {
        DropdownMenuItem(
            text = { Text("Sort: A–Z") },
            onClick = { onSortAZ(); onDismiss() }
        )
        DropdownMenuItem(
            text = { Text("Sort: Price ascending") },
            onClick = { onSortPriceAsc(); onDismiss() }
        )
        DropdownMenuItem(
            text = { Text("Sort: Price descending") },
            onClick = { onSortPriceDesc(); onDismiss() }
        )

        Divider()

        DropdownMenuItem(
            text = { Text("Filter: All") },
            onClick = { onFilterAll(); onDismiss() }
        )
        DropdownMenuItem(
            text = { Text("Filter: Drinks") },
            onClick = { onFilterDrinks(); onDismiss() }
        )
        DropdownMenuItem(
            text = { Text("Filter: Food") },
            onClick = { onFilterFood(); onDismiss() }
        )
        DropdownMenuItem(
            text = { Text("Filter: Dessert") },
            onClick = { onFilterDessert(); onDismiss() }
        )
    }
}
