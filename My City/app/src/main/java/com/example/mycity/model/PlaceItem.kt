package com.example.mycity.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.LocalMovies
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.ui.graphics.vector.ImageVector

enum class PlaceCategory(
    val label: String,
    val icon: ImageVector
) {
    RESTAURANTS("Рестораны", Icons.Filled.RestaurantMenu),
    PARKS("Парки", Icons.Filled.Forest),
    COFFEE("Кофейни", Icons.Filled.Coffee),
    CINEMAS("Кинотеатры", Icons.Filled.LocalMovies),
    MALLS("ТЦ", Icons.Filled.Storefront)
}

data class PlaceItem(
    val id: Int,
    val name: String,
    val address: String,
    val workingHours: String,
    val description: String,
    @DrawableRes val imageRes: Int,
    val category: PlaceCategory
)
