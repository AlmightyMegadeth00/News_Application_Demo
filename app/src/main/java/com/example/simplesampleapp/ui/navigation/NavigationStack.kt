package com.example.simplesampleapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.example.simplesampleapp.network.NewsArticleDto
import com.example.simplesampleapp.ui.presentation.NewsArticleDetailsScreen
import com.example.simplesampleapp.ui.presentation.NewsArticleListScreen


@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun NavigationStack(modifier: Modifier, navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screens.NewsArticleListScreen.route
    ) {
        composable(route = Screens.NewsArticleListScreen.route) {
            NewsArticleListScreen(navController = navController, modifier = modifier)
        }
        composable(
            route = Screens.ItemDetailsScreen.route + "?text={text}",
            arguments = listOf(
                navArgument("news_item") {
                    type = NavType.ParcelableType(NewsArticleDto::class.java)
                    nullable = true
                }
            )
        ) {
            val result = navController.previousBackStackEntry?.savedStateHandle?.get<NewsArticleDto>("news_item")
            NewsArticleDetailsScreen(result, modifier)
        }
    }
}