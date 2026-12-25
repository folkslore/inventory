package com.example.inventory.ui.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.inventory.ui.category.CategoriesDestination
import com.example.inventory.ui.category.CategoriesScreen
import com.example.inventory.ui.category.CategoryEntryDestination
import com.example.inventory.ui.category.CategoryEntryScreen
import com.example.inventory.ui.home.HomeDestination
import com.example.inventory.ui.home.HomeScreen
import com.example.inventory.ui.item.ItemDetailsDestination
import com.example.inventory.ui.item.ItemDetailsScreen
import com.example.inventory.ui.item.ItemEditDestination
import com.example.inventory.ui.item.ItemEditScreen
import com.example.inventory.ui.item.ItemEntryDestination
import com.example.inventory.ui.item.ItemEntryScreen

@Composable
fun InventoryNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination.route,
        modifier = modifier
    ) {
        composable(route = HomeDestination.route) {
            HomeScreen(
                navigateToCategories = {
                    navController.navigate(CategoriesDestination.route)
                    Log.d("InventoryNavGraph", "HomeScreen->CategoriesScreen")
                },
                navigateToItemEntry = { navController.navigate(ItemEntryDestination.route) },
                navigateToItemUpdate = { navController.navigate("${ItemDetailsDestination.route}/${it}") }
            )
        }
        composable(route = ItemEntryDestination.route) {
            ItemEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(
            route = ItemDetailsDestination.routeWithArgs,
            arguments = listOf(
                navArgument(ItemDetailsDestination.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            ItemDetailsScreen(
                navigateToEditItem = { navController.navigate("${ItemEditDestination.route}/$it") },
                navigateBack = { navController.navigateUp() }
            )
        }
        composable(
            route = ItemEditDestination.routeWithArgs,
            arguments = listOf(
                navArgument(ItemEditDestination.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            ItemEditScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(route = CategoriesDestination.route) {
            CategoriesScreen(
                navigateToHome = {
                    navController.navigate(HomeDestination.route)
                    Log.d("InventoryNavGraph", "CategoriesScreen->HomeScreen")
                },
                navigateToCategoryEntry = { navController.navigate(CategoryEntryDestination.route) },
                navigateToCategoryUpdate = {} // TODO: экран редактора
            )
        }
        composable(route = CategoryEntryDestination.route) {
            CategoryEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}