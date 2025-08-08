package com.example.simplesampleapp.ui.presentation

import android.util.Log
import androidx.annotation.VisibleForTesting
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplesampleapp.data.DataRepository
import com.example.simplesampleapp.network.NewsResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsArticleListScreenViewModel @Inject constructor(
    private val repository: DataRepository
): ViewModel() {
    companion object Companion {
        private val TAG = NewsArticleListScreenViewModel::class.java.simpleName
    }

    private val _newsApiResults = mutableStateOf(NewsResponse(emptyList()))
    val newsArticlesList: State<NewsResponse> = _newsApiResults

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading
        .onStart {
            fetchArticlesList()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    @VisibleForTesting
    fun fetchArticlesList() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                // this will not likely be visible under normal network conditions without adding delay
                _newsApiResults.value = repository.getTheNews()
            } catch (e: Exception) {
                throw IllegalStateException("Error fetching articles", e)
                Log.e(TAG, "there was an error: ${e.message}")
            } finally {
                _isLoading.value = false
            }
        }
    }
}