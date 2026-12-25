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
    val id: Int,
    val key: String,
    val icon: ImageVector
) {
    CART(1, "cart", Icons.Filled.ShoppingCart),
    HOME(2, "home",  Icons.Filled.Home),
    BUILD(3, "tools",  Icons.Filled.Build),
    STAR(4, "star",  Icons.Filled.Star),
    FACE(5, "personal", Icons.Filled.Add),
    PHONE(6, "phone", Icons.Filled.Phone),
    MAIL(7, "mail",  Icons.Filled.MailOutline),
    FAVOURITE(8, "favs",  Icons.Filled.FavoriteBorder);

    companion object {
        fun fromKey(key: String): CategoryIconsOption =
            entries.find{ it.key == key } ?: STAR

        fun fromId(id: Int): CategoryIconsOption =
            entries.find{ it.id == id } ?: STAR
    }
}