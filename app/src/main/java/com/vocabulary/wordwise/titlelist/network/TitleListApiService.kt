package com.vocabulary.wordwise.titlelist.network

import retrofit2.http.GET

interface TitleListApiService {

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/idioms.json")
    suspend fun getIdiomsData() : IdiomResponseData

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/corporate.json")
    suspend fun getCorporateData() : CorporateResponseData

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/advanced.json")
    suspend fun getAdvancedData() : AdvancedResponseData

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/alphabet.json")
    suspend fun getAlphabetData() : AlphabetResponseData
}