package com.example.simplesampleapp.ui

import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.test.internal.runner.junit4.statement.UiThreadStatement.runOnUiThread
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.example.simplesampleapp.MainActivity
import com.example.simplesampleapp.TestTags
import com.example.simplesampleapp.dependency_injection.AppModule
import com.example.simplesampleapp.network.NewsArticleDto
import com.example.simplesampleapp.ui.navigation.Screens
import com.example.simplesampleapp.ui.presentation.NewsArticleDetailsScreen
import com.example.simplesampleapp.ui.presentation.NewsArticleListScreen
import com.example.simplesampleapp.ui.theme.SimpleSampleAppTheme
import com.hilt.TestAppModule
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.UninstallModules
import org.assertj.core.api.Assertions
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalMaterial3Api::class, ExperimentalGlideComposeApi::class)

@HiltAndroidTest
@UninstallModules(AppModule::class)
class NavigationTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    lateinit var navController: NavHostController

    @Before
    fun setupAppNavHost() {
        hiltRule.inject()
        composeTestRule.activity.setContent {
            navController = rememberNavController()
            SimpleSampleAppTheme {
                NavHost(navController, startDestination = Screens.NewsArticleListScreen.route) {
                    composable(route = Screens.NewsArticleListScreen.route) {
                        NewsArticleListScreen(navController)
                    }
                    composable(
                        route = Screens.ItemDetailsScreen.route + "?text={text}",
                        arguments = listOf(
                            navArgument("news_item") {
                                type = NavType.ParcelableType(NewsArticleDto::class.java)
                                nullable = true
                            }
                        )
                    ) {
                        val result = navController.previousBackStackEntry?.savedStateHandle?.get<NewsArticleDto>("news_item")
                        NewsArticleDetailsScreen(result, Modifier.safeContentPadding())
                    }
                }
            }
        }
    }

    @Test
    fun verify_the_starting_point_is_correct() {
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_LIST_SCREEN).assertIsDisplayed()
        composeTestRule.onNodeWithTag(TestTags.IS_LOADING_BOX_LAYOUT).assertIsNotDisplayed()
    }

    @Test
    fun navigate_to_details_without_data_verify_no_crashes() {
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN).assertIsNotDisplayed()
        runOnUiThread {
            navController.navigate(Screens.ItemDetailsScreen.route)
        }
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN).assertIsDisplayed()
    }

    @Test
    fun navigate_and_load_details_with_mocked_data() {
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_LIST_SCREEN).assertIsDisplayed()

        val articleData = TestAppModule.getNewsResponseWithMockedData().articles[0]
        Assertions.assertThat(articleData.title).isEqualTo("Decline By Degrees")
        runOnUiThread {
            navController.currentBackStackEntry?.savedStateHandle?.set("news_item",
                TestAppModule.getNewsResponseWithMockedData().articles[0]
            )
            navController.navigate(Screens.ItemDetailsScreen.route)
        }
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN).assertIsDisplayed()
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN_TITLE_TEXT).assertTextEquals("Decline By Degrees")
    }

    @Test
    fun navigate_to_details_with_mocked_data_and_back_to_home() {
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_LIST_SCREEN).assertIsDisplayed()

        // step 1: navigate to details with mocked data
        val articleData = TestAppModule.getNewsResponseWithMockedData().articles[0]
        Assertions.assertThat(articleData.title).isEqualTo("Decline By Degrees")
        runOnUiThread {
            navController.currentBackStackEntry?.savedStateHandle?.set("news_item",
                TestAppModule.getNewsResponseWithMockedData().articles[0]
            )
            navController.navigate(Screens.ItemDetailsScreen.route)
        }

        // validate step 1
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN).assertIsDisplayed()
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN_TITLE_TEXT).assertTextEquals("Decline By Degrees")

        // step 2: navigate back to home
        composeTestRule.activityRule.scenario.onActivity { activity ->
            activity.onBackPressedDispatcher.onBackPressed()
        }

        // validate step 2
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_LIST_SCREEN).assertIsDisplayed()
    }

    @Test
    fun navigate_to_details_without_mocked_data_and_back_to_home() {
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_LIST_SCREEN).assertIsDisplayed()

        // step 1: navigate to details without mocked data
        runOnUiThread {
            navController.navigate(Screens.ItemDetailsScreen.route)
        }

        // validate step 1
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_DETAILS_SCREEN).assertIsDisplayed()

        // step 2: navigate back to home
        composeTestRule.activityRule.scenario.onActivity { activity ->
            activity.onBackPressedDispatcher.onBackPressed()
        }

        // validate step 2
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(TestTags.NEWS_ARTICLE_LIST_SCREEN).assertIsDisplayed()
    }

}