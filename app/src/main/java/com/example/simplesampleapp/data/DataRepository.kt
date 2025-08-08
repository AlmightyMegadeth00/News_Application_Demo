package com.example.simplesampleapp.data

import com.example.simplesampleapp.network.NewsResponse
import com.example.simplesampleapp.network.RestApiClient

interface DataRepository {
    suspend fun getSomeData(): String
    suspend fun getTheNews(): NewsResponse
}

class DataRepositoryImpl(
    private val restApiClient: RestApiClient
): DataRepository {
    override suspend fun getSomeData(): String {
        return restApiClient.getSomeData()
    }

    override suspend fun getTheNews(): NewsResponse {
        return restApiClient.getNews()
    }
}