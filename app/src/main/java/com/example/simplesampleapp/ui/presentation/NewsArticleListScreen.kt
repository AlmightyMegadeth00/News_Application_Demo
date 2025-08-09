package com.example.simplesampleapp.ui.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.simplesampleapp.TestTags
import com.example.simplesampleapp.network.NewsArticleDto
import com.example.simplesampleapp.ui.navigation.Screens

@Composable
fun NewsArticleListScreen(navController: NavController, modifier: Modifier = Modifier) {
    val viewModel: NewsArticleListScreenViewModel = hiltViewModel()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    if (isLoading) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().testTag(TestTags.IS_LOADING_BOX_LAYOUT)) {
            CircularProgressIndicator()
        }
    } else {
        NewsItemsList(viewModel, modifier, navController)
    }
}

@Composable
fun NewsItemsList(viewModel: NewsArticleListScreenViewModel, modifier: Modifier, navController: NavController) {
    val newsArticles by viewModel.newsArticlesList
    val scrollState = rememberLazyListState()
    LazyColumn(
        state = scrollState,
        contentPadding = PaddingValues(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier.padding(4.dp).testTag(TestTags.NEWS_ARTICLE_LIST_SCREEN)
    ) {
        items(newsArticles.articles, key = { newsArticles.articles.indexOf(it) }) {
            if (it.urlToImage.isNullOrEmpty()) return@items
            NewsItem(it) { clickedItem ->
                navController.currentBackStackEntry?.savedStateHandle?.set("news_item", clickedItem)
                navController.navigate(Screens.ItemDetailsScreen.route)
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun NewsItem(newsArticleDto: NewsArticleDto, onItemClick: (NewsArticleDto) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onItemClick(newsArticleDto) },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        GlideImage(
            newsArticleDto.urlToImage,
            "news image",
            modifier = Modifier.height(200.dp),
            contentScale = ContentScale.Crop
        )
        Text(modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
            .heightIn(min = 60.dp),
            text = newsArticleDto.title.toString(),
            color = Color.Black)
    }
}