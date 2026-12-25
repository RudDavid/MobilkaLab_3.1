package com.example.mycity.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mycity.data.LocalPlacesDataSource
import com.example.mycity.model.PlaceCategory

sealed class PlaceRoute(val route: String) {
    data object Categories : PlaceRoute("categories")
    data object PlacesList : PlaceRoute("places_list")
    data object PlaceDetails : PlaceRoute("place_details")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KemerovoApp(
    windowWidth: WindowWidthSizeClass,
    viewModel: PlacesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val places = LocalPlacesDataSource.placesFor(uiState.currentCategory)

    when (windowWidth) {
        WindowWidthSizeClass.Expanded -> {
            PermanentNavigationDrawer(
                drawerContent = {
                    PermanentDrawerSheet(modifier = Modifier.width(230.dp)) {
                        Text(
                            text = "Места Кемерово",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(16.dp)
                        )
                        PlaceCategory.entries.forEach { category ->
                            NavigationDrawerItem(
                                label = { Text(category.label) },
                                icon = { Icon(category.icon, contentDescription = category.label) },
                                selected = category == uiState.currentCategory,
                                onClick = { viewModel.chooseCategory(category) },
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            ) {
                Row(modifier = Modifier.fillMaxSize()) {
                    PlacesFeedScreen(
                        places = places,
                        selectedId = uiState.selectedPlace.id,
                        onPlaceSelected = { viewModel.choosePlace(it) },
                        modifier = Modifier.weight(1f)
                    )
                    PlaceDetailsScreen(
                        place = uiState.selectedPlace,
                        onBack = {},
                        handleBackPress = false,
                        modifier = Modifier.weight(1.2f)
                    )
                }
            }
        }

        WindowWidthSizeClass.Medium -> {
            val selectedTabIndex = PlaceCategory.entries.indexOf(uiState.currentCategory)
            Column(modifier = Modifier.fillMaxSize()) {
                ScrollableTabRow(selectedTabIndex = selectedTabIndex) {
                    PlaceCategory.entries.forEach { category ->
                        Tab(
                            selected = category == uiState.currentCategory,
                            onClick = { viewModel.chooseCategory(category) },
                            text = { Text(category.label) },
                            icon = { Icon(category.icon, contentDescription = category.label) }
                        )
                    }
                }
                Row(modifier = Modifier.weight(1f)) {
                    PlacesFeedScreen(
                        places = places,
                        selectedId = uiState.selectedPlace.id,
                        onPlaceSelected = { viewModel.choosePlace(it) },
                        modifier = Modifier.weight(1f)
                    )
                    PlaceDetailsScreen(
                        place = uiState.selectedPlace,
                        onBack = {},
                        handleBackPress = false,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        else -> {
            val navController = rememberNavController()
            val backStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = backStackEntry?.destination?.route ?: PlaceRoute.Categories.route

            val title = when (currentRoute) {
                PlaceRoute.PlacesList.route -> uiState.currentCategory.label
                PlaceRoute.PlaceDetails.route -> uiState.selectedPlace.name
                else -> "Места Кемерово"
            }

            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(title) },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        navigationIcon = {
                            if (navController.previousBackStackEntry != null) {
                                IconButton(onClick = { navController.navigateUp() }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Назад"
                                    )
                                }
                            }
                        }
                    )
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = PlaceRoute.Categories.route,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable(PlaceRoute.Categories.route) {
                        CategoriesGridScreen(
                            onCategorySelected = { category ->
                                viewModel.chooseCategory(category)
                                navController.navigate(PlaceRoute.PlacesList.route)
                            }
                        )
                    }
                    composable(PlaceRoute.PlacesList.route) {
                        PlacesFeedScreen(
                            places = places,
                            onPlaceSelected = { place ->
                                viewModel.choosePlace(place)
                                navController.navigate(PlaceRoute.PlaceDetails.route)
                            }
                        )
                    }
                    composable(PlaceRoute.PlaceDetails.route) {
                        PlaceDetailsScreen(
                            place = uiState.selectedPlace,
                            onBack = { navController.navigateUp() },
                            handleBackPress = true
                        )
                    }
                }
            }
        }
    }
}
