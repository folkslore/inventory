package com.example.inventory.ui.navigation

// Интерфейс для описания пунктов навигации для приложения
interface NavigationDestination {
    // Уникальное имя для пути composable
    val route: String

    // stringResource id для заголовка на экране
    val titleRes: Int
}