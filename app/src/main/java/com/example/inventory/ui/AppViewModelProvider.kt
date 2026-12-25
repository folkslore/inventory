package com.example.inventory.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.inventory.InventoryApplication
import com.example.inventory.ui.category.CategoryEntryViewModel
import com.example.inventory.ui.category.CategoryViewModel
import com.example.inventory.ui.home.HomeViewModel
import com.example.inventory.ui.item.ItemDetailsViewModel
import com.example.inventory.ui.item.ItemEditViewModel
import com.example.inventory.ui.item.ItemEntryViewModel

// Предоставит фабрику для экземпляра view-модели для всего приложения
object AppViewModelProvider {
    val Factory = viewModelFactory {
        // Инициализатор для ItemEditViewModel - изменение карточки
        initializer {
            ItemEditViewModel(
                this.createSavedStateHandle(),
                inventoryApplication().container.itemsRepository,
                inventoryApplication().container.categoriesRepository
            )
        }
        // Инициализатор для ItemEntryViewModel - создание карточки
        initializer {
            ItemEntryViewModel(
                inventoryApplication().container.itemsRepository,
                inventoryApplication().container.categoriesRepository
            )
        }

        // Инициализатор для ItemDetailsViewModel - просмотр деталей
        initializer {
            ItemDetailsViewModel(
                this.createSavedStateHandle(),
                inventoryApplication().container.itemsRepository,
                inventoryApplication().container.categoriesRepository
            )
        }

        // Инициализатор для HomeViewModel
        initializer {
            HomeViewModel(
                inventoryApplication().container.itemsRepository,
                inventoryApplication().container.categoriesRepository
            )
        }

        // Инициализатор для CategoryViewModel
        initializer {
            CategoryViewModel(inventoryApplication().container.categoriesRepository)
        }

        initializer {
            CategoryEntryViewModel(inventoryApplication().container.categoriesRepository)
        }
    }

}

fun CreationExtras.inventoryApplication(): InventoryApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as InventoryApplication)