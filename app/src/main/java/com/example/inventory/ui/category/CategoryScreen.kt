package com.example.inventory.ui.category

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventory.InventoryTopAppBar
import com.example.inventory.R
import com.example.inventory.data.Category
import com.example.inventory.data.CategoryIconsOption
import com.example.inventory.ui.AppViewModelProvider
import com.example.inventory.ui.navigation.NavigationDestination
import com.example.inventory.ui.theme.InventoryTheme

object CategoriesDestination : NavigationDestination {
    override val route = "categories"
    override val titleRes = R.string.app_name
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    navigateToHome: () -> Unit,
    navigateToCategoryEntry: () -> Unit,
    navigateToCategoryUpdate: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CategoryViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val categoriesScreenUiState by viewModel.categoriesMenuUiState.collectAsState()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            InventoryTopAppBar(
                title = stringResource(CategoriesDestination.titleRes),
                canNavigateBack = false,
                scrollBehavior = scrollBehavior
            )
        },
        // FloatingActionButton для экрана создания энтри
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToCategoryEntry,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .padding(
                        bottom = 70.dp,
                        end = WindowInsets.safeDrawing.asPaddingValues()
                            .calculateEndPadding(LocalLayoutDirection.current)
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.category_entry_title)
                )
            }
        }
    ) { innerPadding ->
        CategoriesBody(
            categoriesList = categoriesScreenUiState.categoriesList,
            //onCategoryClick = navigateToCategoryUpdate, // TODO: редактирование карт
            onCategoryClick = {},
            onNavigateToHome = navigateToHome,
            modifier = modifier.fillMaxSize(),
            contentPadding = innerPadding
        )
    }
}

@Composable
private fun CategoriesBody(
    categoriesList: List<Category>,
    onCategoryClick: (Int) -> Unit,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Box(
            contentAlignment = Alignment.TopCenter,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            if (categoriesList.isEmpty()) {
                Text(
                    text = stringResource(R.string.no_cat_description),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(contentPadding)
                )
            } else {
                PresentCategoriesList(
                    categoriesList = categoriesList,
                    onCategoryClick = { onCategoryClick(it.id) },
                    contentPadding = contentPadding,
                    modifier = Modifier.padding(horizontal = dimensionResource(id = R.dimen.padding_small))
                )
            }
        }

        NavigationBar {
            NavigationBarItem(
                selected = false,
                onClick = {
                    onNavigateToHome()
                    Log.d("CategoryScreen", "onNavigateToHome")
                },
                icon = {
                    Icon(
                        imageVector = Icons.Filled.Home,
                        contentDescription = "Главная"
                    )
                },
                label = { Text("Главная")}
            )
            NavigationBarItem(
                selected = true,
                onClick = { },
                icon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.List,
                        contentDescription = "Категории"
                    )
                },
                label = { Text("Категории")}
            )
        }
    }
}

@Composable
private fun PresentCategoriesList(
    categoriesList: List<Category>,
    onCategoryClick: (Category) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding
    ) {
        items(items = categoriesList, key = { it.id }) { item ->
            PresentCategoryItem(
                item = item,
                modifier = Modifier
                    .padding(dimensionResource(id = R.dimen.padding_small))
                    .clickable{ onCategoryClick(item) }
            )
        }
    }
}

@Composable
private fun PresentCategoryItem(
    item: Category, modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = {
            Toast.makeText(context, "Редактирование категории в разработке", Toast.LENGTH_SHORT).show()
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = 10.dp,
                    start = 5.dp,
                    bottom = 10.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = CategoryIconsOption.fromKey(item.iconKey).icon,
                contentDescription = stringResource(R.string.category_entry_title),
                modifier = modifier
            )
            Text(
                text = item.name,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategoriesBodyEmptyListPreview() {
    InventoryTheme {
        CategoriesBody(
            listOf(),
            onCategoryClick = {},
            onNavigateToHome = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CategoriesBodyPreview() {
    InventoryTheme {
        CategoriesBody(
            listOf(
                Category(id = 0, name = "Cars", iconKey = "car"),
                Category(id = 1, name = "Cars", iconKey = "car"),
                Category(id = 2, name = "Cars", iconKey = "car")
            ), onCategoryClick = {}, onNavigateToHome = {}
        )
    }
}