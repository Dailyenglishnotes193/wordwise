package com.vocabulary.wordwise.oneword.network

import retrofit2.http.GET

interface OneWordApiService {

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/fear.json")
    suspend fun getFearData() : FearResponseData

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/group.json")
    suspend fun getGroupData() : GroupResponseData
}