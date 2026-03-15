package com.vocabulary.wordwise.home.network

import retrofit2.http.GET

interface HomeApiService {

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/home_page.json")
    suspend fun getHomeData() : HomeDataResponse
}