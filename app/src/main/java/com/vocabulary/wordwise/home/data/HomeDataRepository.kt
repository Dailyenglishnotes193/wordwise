package com.vocabulary.wordwise.home.data

import com.vocabulary.wordwise.home.network.HomeApiService
import com.vocabulary.wordwise.home.network.HomeDataResponse
import javax.inject.Inject

class HomeDataRepository @Inject constructor(
    private val apiService : HomeApiService
) {

    suspend fun getHomeData(): HomeDataResponse {
        return apiService.getHomeData()
    }
}