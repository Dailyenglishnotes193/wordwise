package com.vocabulary.wordwise.titlelist.data

import com.vocabulary.wordwise.titlelist.network.AdvancedResponseData
import com.vocabulary.wordwise.titlelist.network.AlphabetResponseData
import com.vocabulary.wordwise.titlelist.network.CorporateResponseData
import com.vocabulary.wordwise.titlelist.network.IdiomResponseData
import com.vocabulary.wordwise.titlelist.network.TitleListApiService
import javax.inject.Inject

class TitleListRepository @Inject constructor(
    private val apiService: TitleListApiService
) {

    suspend fun getIdiomData(): IdiomResponseData {
        return apiService.getIdiomsData()
    }

    suspend fun getCorporateData(): CorporateResponseData {
        return apiService.getCorporateData()
    }

    suspend fun getAdvancedData(): AdvancedResponseData {
        return apiService.getAdvancedData()
    }

    suspend fun getAlphabetData(): AlphabetResponseData {
        return apiService.getAlphabetData()
    }
}