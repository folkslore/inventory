package com.example.inventory.data

import kotlinx.coroutines.flow.Flow

interface CategoriesRepository {
    // Вытащить все объекты category из полученного источника данных
    fun getAllCategoriesStream(): Flow<List<Category>>

    // Вытащить объект category из источника данных по совпадающему id
    fun getCategoryByNameStream(name: String): Flow<Category?>

    // Добавить объект category в источник данных
    suspend fun insertCategory(category: Category)

    // Удалить объект category в источнике данных
    suspend fun deleteCategory(category: Category)

    // Обновить объект category в источнике данных
    suspend fun updateCategory(category: Category)
}