package com.example.rickandmorty.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rickandmorty.ui.characters.CharactersScreen
import com.example.rickandmorty.ui.detail.CharacterDetailScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "characters"
    ) {
        composable("characters") {
            CharactersScreen(
                onCharacterClick = { id ->
                    navController.navigate("character/$id")
                }
            )
        }
        composable(
            route = "character/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 1
            CharacterDetailScreen(
                characterId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}


