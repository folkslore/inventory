package com.example.inventory.ui.category

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.inventory.data.CategoriesRepository
import com.example.inventory.data.Category
import com.example.inventory.ui.item.ItemDetails

// Хранение одной позиции
data class CategoryUiState(
    val categoryDetails: CategoryDetails = CategoryDetails(),
    val isEntryValid: Boolean = false
)
data class CategoryDetails(
    val id: Int = 0,
    val name: String = "",
    val iconKey: String = ""
)

// Функции для преобразования объектов одного типа в другой
fun CategoryDetails.toCategory(): Category = Category(
    id = id,
    name = name,
    iconKey = iconKey
)
fun Category.toCategoryUiState(): CategoryUiState = CategoryUiState(
    categoryDetails = this.toCategoryDetails()
)
fun Category.toCategoryDetails(): CategoryDetails = CategoryDetails(
    id = id,
    name = name,
    iconKey = iconKey
)

class CategoryEntryViewModel(private val categoriesRepository: CategoriesRepository) : ViewModel() {
    // Текущее состояние Category
    var categoryUiState by mutableStateOf(CategoryUiState())

    fun updateUiState(categoryDetails: CategoryDetails) {
        categoryUiState =
            CategoryUiState(categoryDetails = categoryDetails, isEntryValid = validateInput())
    }

    suspend fun saveCategory() {
        if (validateInput()) {
            categoriesRepository.insertCategory(categoryUiState.categoryDetails.toCategory())
        }
    }

    private fun validateInput(uiState: CategoryDetails = categoryUiState.categoryDetails): Boolean {
        return with(uiState) {
            name.isNotBlank()
        }
    }
}