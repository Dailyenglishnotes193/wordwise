package com.vocabulary.wordwise.confusewords.network

import retrofit2.http.GET

interface ConfusingWordsApiService {

    @GET("Dailyenglishnotes193/vocabulary-data/main/json/confusing_words.json")
    suspend fun getConfusingData() : ConfusingWordsData

}