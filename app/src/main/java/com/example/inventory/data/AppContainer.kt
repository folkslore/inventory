package com.example.inventory.data

import android.content.Context

// Контейнер для инъекции зависимости
interface AppContainer {
    val itemsRepository: ItemsRepository
    val categoriesRepository: CategoriesRepository
}

// Реализация интерфейса с экземпляром OfflineItemsRepository
class AppDataContainer(private val context: Context) : AppContainer {
    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(InventoryDatabase.getDatabase(context).itemDao())
    }

    override val categoriesRepository: CategoriesRepository by lazy {
        OfflineCategoriesRepository(InventoryDatabase.getDatabase(context).categoryDao())
    }
}