package com.example.inventory.data

import kotlinx.coroutines.flow.Flow

interface ItemsRepository {
    // Вытащить все объекты item из полученного источника данных
    fun getAllItemsStream(): Flow<List<Item>>

    // Вытащить объект item из источника данных по совпадающему id
    fun getItemStream(id: Int): Flow<Item?>

    // Добавить объект item в источник данных
    suspend fun insertItem(item: Item)

    // Удалить объект item в источнике данных
    suspend fun deleteItem(item: Item)

    // Обновить объект item в источнике данных
    suspend fun updateItem(item: Item)
}