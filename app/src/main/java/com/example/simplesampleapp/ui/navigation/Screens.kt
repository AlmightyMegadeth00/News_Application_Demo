package com.example.simplesampleapp.ui.navigation

sealed class Screens(val route: String) {
    object NewsArticleListScreen: Screens("news_items_list_screen")
    object ItemDetailsScreen: Screens("detail_screen")
}