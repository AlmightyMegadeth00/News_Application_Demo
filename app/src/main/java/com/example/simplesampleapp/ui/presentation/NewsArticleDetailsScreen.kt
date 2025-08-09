package com.example.simplesampleapp.ui.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.simplesampleapp.R
import com.example.simplesampleapp.TestTags
import com.example.simplesampleapp.network.NewsArticleDto

@Composable
@ExperimentalGlideComposeApi
fun NewsArticleDetailsScreen(newsArticleDto: NewsArticleDto?, modifier: Modifier) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(0.dp, 10.dp, 0.dp, 30.dp)
            .testTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top) {
            GlideImage(newsArticleDto?.urlToImage, "news image", modifier = modifier, contentScale = ContentScale.Crop)
            Spacer(modifier = Modifier.size(12.dp))
            Text(
                modifier = Modifier.padding(start = 16.dp, end = 16.dp).testTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN_TITLE_TEXT),
                text = "${newsArticleDto?.title}",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
            )
            Text(
                modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp),
                fontSize = 10.sp,
                textAlign = TextAlign.Start,
                text = stringResource(
                    R.string.article_details_screen_author_text,
                    "${newsArticleDto?.author}"
                )
            )
            Spacer(modifier = Modifier.size(12.dp))
            Text(modifier = Modifier.padding(start = 16.dp, end = 16.dp), text = "${newsArticleDto?.content} ${newsArticleDto?.content} ${newsArticleDto?.content} ${newsArticleDto?.content} ${newsArticleDto?.content} ${newsArticleDto?.content} ")
            Spacer(modifier = Modifier.size(16.dp))
            Text(
                fontSize = 10.sp,
                text = stringResource(R.string.article_details_screen_published_at_text, "${newsArticleDto?.publishedAt}"))
        }
}