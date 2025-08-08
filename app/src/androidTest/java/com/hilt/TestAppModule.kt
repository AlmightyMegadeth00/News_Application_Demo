package com.hilt

import com.example.simplesampleapp.data.DataRepository
import com.example.simplesampleapp.data.DataRepositoryImpl
import com.example.simplesampleapp.dependency_injection.AppModule
import com.example.simplesampleapp.network.HeaderInterceptor
import com.example.simplesampleapp.network.NewsArticleDto
import com.example.simplesampleapp.network.NewsResponse
import com.example.simplesampleapp.network.RestApiClient
import com.example.simplesampleapp.network.RestApiClient.Companion.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@TestInstallIn(components = [SingletonComponent::class], replaces = [AppModule::class])
object TestAppModule {

    @Singleton
    @Provides
    fun provideMockedRetrofit() : RestApiClient {
        // TODO: set up MockWebServer
        /*return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(OkHttpClient().newBuilder().addInterceptor(HeaderInterceptor()).build())
            .build()
            .create(RestApiClient::class.java)*/
        val mockedRestApiClient = mockk<RestApiClient>()
        coEvery { mockedRestApiClient.getSomeData() } returns "test_data"
        coEvery { mockedRestApiClient.getNews() } returns getNewsResponseWithMockedData()
        return mockedRestApiClient
    }

    @Singleton
    @Provides
    fun provideMockedDataRepository(mockedRestApiClient: RestApiClient): DataRepository {
        val testDataRepository = DataRepositoryImpl(mockedRestApiClient)
        return testDataRepository
    }

    fun getNewsResponseWithMockedData(): NewsResponse {
        val author = "Rich Karlgaard, Senior Contributor, \\n Rich Karlgaard, Senior Contributor\\n https://www.forbes.com/sites/richkarlgaard-asia/"
        val title = "Decline By Degrees"
        val description = "Policymakers take heed: Smart regulation is the path to steady growth."
        val url = "\"https://www.forbes.com/sites/richkarlgaard/2025/08/07/decline-by-degrees/\""
        val urlToImage = "\"https://imageio.forbes.com/specials-images/imageserve/6891a9dc04940e9976be804f/0x0.jpg?format=jpg&height=900&width=1600&fit=bounds\""
        val publishedAt = "2025-08-08T02:30:04Z"
        val content = "Policymakers take heed: Smart regulation is the path to steady growth.\r\nThrough the first half of 2025, European stocks boomed, with the MSCI Europe index up about 20%. That was a welcome respite for… [+4351 chars]"
        return NewsResponse(listOf(NewsArticleDto(author, title, description, url, urlToImage, publishedAt, content)))
    }
}