package com.vocabulary.wordwise.confusewords.data

import com.vocabulary.wordwise.confusewords.network.ConfusingWordsApiService
import com.vocabulary.wordwise.confusewords.network.ConfusingWordsData
import javax.inject.Inject

class ConfusingWordsRepository @Inject constructor(
    private val apiService: ConfusingWordsApiService
) {

    suspend fun getConfusingData(): ConfusingWordsData {
        return apiService.getConfusingData()
    }
}