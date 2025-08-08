package com.example.simplesampleapp.network

import androidx.compose.runtime.Immutable

@Immutable
data class NewsResponse(val articles: List<NewsArticleDto>)