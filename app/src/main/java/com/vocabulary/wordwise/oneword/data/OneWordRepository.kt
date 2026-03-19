package com.vocabulary.wordwise.oneword.data

import com.vocabulary.wordwise.oneword.network.FearResponseData
import com.vocabulary.wordwise.oneword.network.GroupResponseData
import com.vocabulary.wordwise.oneword.network.OneWordApiService
import javax.inject.Inject

class OneWordRepository @Inject constructor(
    private val apiService: OneWordApiService
) {

    suspend fun getFearData(): FearResponseData {
        return apiService.getFearData()
    }

    suspend fun getGroupData(): GroupResponseData {
        return apiService.getGroupData()
    }
}