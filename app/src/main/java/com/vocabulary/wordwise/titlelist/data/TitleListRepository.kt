package com.vocabulary.wordwise.titlelist.data

import com.vocabulary.wordwise.titlelist.network.IdiomResponseData
import com.vocabulary.wordwise.titlelist.network.TitleListApiService
import javax.inject.Inject

class TitleListRepository @Inject constructor(
    private val apiService: TitleListApiService
) {

    suspend fun getIdiomData(): IdiomResponseData {
        return apiService.getIdiomsData()
    }
}