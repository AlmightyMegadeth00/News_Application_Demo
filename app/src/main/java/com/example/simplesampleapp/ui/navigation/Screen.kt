package com.example.simplesampleapp.ui.navigation

sealed class Screen(val route: String) {
    object ItemsListScreen: Screen("news_items_list_screen")
    object ItemDetailsScreen: Screen("detail_screen")
}