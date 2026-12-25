package com.example.inventory.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventory.data.CategoriesRepository
import com.example.inventory.data.Category
import com.example.inventory.data.Item
import com.example.inventory.data.ItemsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class ItemWithCategory(
    val item: Item,
    val category: Category?
)
data class HomeUiState(val itemsList: List<ItemWithCategory> = listOf())

// view-модель для получения всех объектов из БД
class HomeViewModel(
    itemsRepository: ItemsRepository,
    categoriesRepository: CategoriesRepository
) : ViewModel() {
    // Содержит состояние в потоке
    val homeUiState: StateFlow<HomeUiState> =
        combine(
            itemsRepository.getAllItemsStream(),
            categoriesRepository.getAllCategoriesStream()
        ) { items, categories ->

            // List<Category> to Map<Int, Category>
            // 10 -> Category(id = 10, ..., iconKey = "car")
            val categoriesMap = categories.associateBy { it.id }

            // Item(..., categoryId = 10) + Category(id = 10, ...) = ItemWithCategory(Item, Category)
            val itemsWithCategories = items.map { item ->
                ItemWithCategory(
                    item = item,
                    category = categoriesMap[item.categoryId]
                )
            }
            HomeUiState(itemsWithCategories)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = HomeUiState()
        )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}