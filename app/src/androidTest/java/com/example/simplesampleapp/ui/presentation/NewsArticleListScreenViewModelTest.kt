package com.example.simplesampleapp.ui.presentation

import android.annotation.SuppressLint
import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.simplesampleapp.data.DataRepository
import com.example.simplesampleapp.network.NewsResponse
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.assertj.core.api.Assertions
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject

@OptIn(ExperimentalMaterial3Api::class)
@HiltAndroidTest
class NewsArticleListScreenViewModelTest {

    @get:Rule(order = 1)
    var hiltRule = HiltAndroidRule(this)

    @Inject lateinit var dataRepository: DataRepository

    lateinit var viewModel: NewsArticleListScreenViewModel

    @Before
    fun setUp() {
        hiltRule.inject()
        viewModel = NewsArticleListScreenViewModel(dataRepository)
    }

    @Test
    fun the_hilt_test_setup_works() = runTest {
        // a mocked version of DataRepository is being provided in the TestAppModule
        Assertions.assertThat(dataRepository).isNotNull
        // and it is sharing the data that we have specified in the TestAppModule class
        val test = dataRepository.getSomeData()
        Assertions.assertThat(test).isEqualTo("test_data")
    }

    @SuppressLint("CheckResult")
    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun viewModel_isLoading_replays_true_when_the_viewmodel_has_loaded_data() = runTest {
        Assertions.assertThat(viewModel.isLoading.value).isEqualTo(false)
        Assertions.assertThat(viewModel.isLoading.replayCache.isEmpty())

        Assertions.assertThat(viewModel.newsArticlesList.value).isEqualTo(NewsResponse(emptyList()))

        viewModel.fetchArticlesList()

        advanceUntilIdle()
        Assertions.assertThat(viewModel.isLoading.replayCache.contains(true))
        Assertions.assertThat(viewModel.isLoading.value).isEqualTo(false)
    }

}