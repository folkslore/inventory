package com.example.inventory.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

// Только для использования в CategoryEntryScreen для создания
// категорий для БД. В БД хранятся ключи от объектов data-класса,
// потому что тащить ImageVector в БД это очень сложно
enum class CategoryIconsOption(
    val key: String,
    val id: Int,
    val icon: ImageVector
) {
    CART("cart", 1, Icons.Filled.ShoppingCart),
    HOME("home", 2, Icons.Filled.Home),
    BUILD("tools", 3, Icons.Filled.Build),
    STAR("star", 4, Icons.Filled.Star),
    FACE("personal", 5, Icons.Filled.Add),
    PHONE("phone", 6, Icons.Filled.Phone),
    MAIL("mail", 7, Icons.Filled.MailOutline),
    FAVOURITE("favs", 8, Icons.Filled.FavoriteBorder);

    companion object {
        fun fromKey(key: String): CategoryIconsOption =
            entries.find{ it.key == key } ?: STAR

        fun fromId(id: Int): CategoryIconsOption =
            entries.find{ it.id == id } ?: STAR
    }
}