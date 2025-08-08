package com.example.simplesampleapp.data

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.simplesampleapp.network.NewsArticleDto
import com.example.simplesampleapp.network.NewsResponse
import com.hilt.TestAppModule
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.assertj.core.api.Assertions
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class DataRepositoryImplTest {

    @get:Rule(order = 1)
    var hiltRule = HiltAndroidRule(this)

    @Inject lateinit var dataRepository: DataRepository

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun dataRepository_getSomeData_provides_expected_mock() = runTest {
        Assertions.assertThat(dataRepository.getSomeData()).isEqualTo("test_data")
    }

    @Test
    fun dataRepository_getTheNews_provides_expected_mock() = runTest {
        val expectedDataArticleTitle = "Decline By Degrees"
        val testData = TestAppModule.getNewsResponseWithMockedData().articles
        val actualData = dataRepository.getTheNews().articles

        Assertions.assertThat(actualData.size).isEqualTo(1)
        Assertions.assertThat(actualData[0].title).isEqualTo(testData.first().title)
        Assertions.assertThat(actualData[0].title).isEqualTo(expectedDataArticleTitle)
    }

}