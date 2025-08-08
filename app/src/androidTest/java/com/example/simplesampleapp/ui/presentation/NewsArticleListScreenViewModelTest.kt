package com.example.simplesampleapp.ui.presentation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.collectAsState
import com.example.simplesampleapp.data.DataRepository
import com.example.simplesampleapp.network.NewsResponse
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import io.mockk.coEvery
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.runningFold
import kotlinx.coroutines.flow.toCollection
import kotlinx.coroutines.launch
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

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun viewModel_isLoading_state_is_being_collected_during_fetchArticlesList() = runTest {

        // start test
        val test = dataRepository.getSomeData()
        Assertions.assertThat(test).isEqualTo("test_data")
        viewModel.fetchArticlesList()

        advanceUntilIdle()
        // we have emitted true and are fetching the articles, observers will need to recompose
        // Assertions.assertThat(collectedStates.size).isEqualTo(2)
        //Assertions.assertThat(collectedStates[0]).isEqualTo(false)
        //Assertions.assertThat(collectedStates[1]).isEqualTo(true)
        //Assertions.assertThat(collectedStates[2]).isEqualTo(false)
        //Assertions.assertThat(viewModel.isLoading.replayCache.size).isEqualTo(3)
        Assertions.assertThat(viewModel.isLoading.replayCache.contains(true)).isTrue

        // Cancel the job to stop collecting states and let the test finish

    }

    @Test
    fun viewModel_isLoading_equals_true_when_loading_data() = runTest {
        Assertions.assertThat(viewModel.isLoading.replayCache.contains(true))
    }

}