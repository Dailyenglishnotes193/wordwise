package com.vocabulary.wordwise.titlelist.network

import retrofit2.http.GET

interface TitleListApiService {

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/idioms.json")
    suspend fun getIdiomsData() : IdiomResponseData
}