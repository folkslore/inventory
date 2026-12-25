package com.example.inventory.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// @Dao - Database access object для доступа к Inventory БД
@Dao
interface ItemDao {

    @Query("SELECT * FROM Items ORDER BY name ASC")
    fun getAllItems(): Flow<List<Item>>

    @Query("SELECT * FROM Items WHERE id = :id")
    fun getItem(id: Int): Flow<Item>

    // Обработка конфликтов при CRUD операциях
    // Игнор при попытке повторного добавления существующего элемента
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: Item)

    @Update
    suspend fun update(item: Item)

    @Delete
    suspend fun delete(item: Item)
}