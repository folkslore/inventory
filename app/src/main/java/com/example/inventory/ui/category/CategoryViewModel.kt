package com.example.inventory.ui.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventory.data.CategoriesRepository
import com.example.inventory.data.Category
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

// Хранение данных экрана
data class CategoriesMenuUiState(
    val categoriesList: List<Category> = listOf()
)

// Эта view-модель:
// 1) Получает все объекты из БД реактивно, пока активен экран
// 2) ne Содержит отдельное место для текущего Category
// Следовательно, один экземпляр view-модель вызывается для отрисовки экрана [и каждого объекта индивидуально]
// для этого нужно будет усложнять NavGraph

class CategoryViewModel(categoriesRepository: CategoriesRepository) : ViewModel() {
    val categoriesMenuUiState: StateFlow<CategoriesMenuUiState> =
        categoriesRepository.getAllCategoriesStream().map { CategoriesMenuUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = CategoriesMenuUiState()
            )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}