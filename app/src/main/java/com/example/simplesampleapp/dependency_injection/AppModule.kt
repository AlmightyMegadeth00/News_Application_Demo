package com.example.simplesampleapp.dependency_injection

import com.example.simplesampleapp.data.DataRepository
import com.example.simplesampleapp.data.DataRepositoryImpl
import com.example.simplesampleapp.network.HeaderInterceptor
import com.example.simplesampleapp.network.RestApiClient
import com.example.simplesampleapp.network.RestApiClient.Companion.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
// SingletonComponent lives as long as the Application Context.  There are many other alternatives.
// https://developer.android.com/training/dependency-injection/hilt-android#generated-components
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton // scope annotation
    fun provideRetrofit() : RestApiClient {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(OkHttpClient().newBuilder().addInterceptor(HeaderInterceptor()).build())
            .build()
            .create(RestApiClient::class.java)
    }

    @Provides
    @Singleton
    fun provideDataRepository(restApiClient: RestApiClient): DataRepository {
        return DataRepositoryImpl(restApiClient)
    }
}