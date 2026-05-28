package com.example.pocketdictionary.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pocketdictionary.presentation.screens.FavoritesScreen
import com.example.pocketdictionary.presentation.screens.LoginScreen
import com.example.pocketdictionary.presentation.screens.RegisterScreen
import com.example.pocketdictionary.presentation.screens.SearchScreen
import com.example.pocketdictionary.presentation.screens.WordDetailScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController = navController)
        }
        composable(Screen.Search.route) {
            SearchScreen(navController = navController)
        }
        composable(
            route = Screen.WordDetail.route,
            arguments = listOf(navArgument("wordId") { type = NavType.IntType })
        ) { backStackEntry ->
            WordDetailScreen(
                navController = navController,
                wordId = backStackEntry.arguments?.getInt("wordId") ?: 0
            )
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(navController = navController)
        }
    }
}