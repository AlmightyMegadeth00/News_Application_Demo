package com.example.simplesampleapp.network

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class NewsArticleDto(
    val author: String?,
    val title: String?,
    val description: String?,
    val url: String,
    val urlToImage: String?,
    val publishedAt: String,
    val content: String?
): Parcelable

fun NewsArticleDto.updatedDescription(title:String?, description: String): NewsArticleDto {
    return this.copy(title = title, description = description)
}