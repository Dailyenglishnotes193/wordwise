package com.vocabulary.wordwise.titlelist.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vocabulary.wordwise.titlelist.data.TitleListRepository
import com.vocabulary.wordwise.titlelist.network.AdvancedResponseData
import com.vocabulary.wordwise.titlelist.network.AlphabetResponseData
import com.vocabulary.wordwise.titlelist.network.CorporateResponseData
import com.vocabulary.wordwise.titlelist.network.IdiomResponseData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TitleListViewModel @Inject constructor(
    private val repository: TitleListRepository
) : ViewModel(){

    private val _idiomData = MutableLiveData<IdiomResponseData>()
    val idiomData: LiveData<IdiomResponseData> = _idiomData

    private val _corporateData = MutableLiveData<CorporateResponseData>()
    val corporateData: LiveData<CorporateResponseData> = _corporateData

    private val _alphabetData = MutableLiveData<AlphabetResponseData>()
    val alphabetData: LiveData<AlphabetResponseData> = _alphabetData

    private val _advancedData = MutableLiveData<AdvancedResponseData>()
    val advancedData: LiveData<AdvancedResponseData> = _advancedData

    fun loadTitleData(itemId : Int){
        when(itemId) {
            2 -> loadCorporateData()
            3 -> loadIdiomData()
            4 -> loadAlphabetData()
            7 -> loadAdvancedData()
        }
    }

    fun loadIdiomData() {
        viewModelScope.launch {
            try {
                val data = repository.getIdiomData()
                _idiomData.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadCorporateData() {
        viewModelScope.launch {
            try {
                val data = repository.getCorporateData()
                _corporateData.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadAdvancedData() {
        viewModelScope.launch {
            try {
                val data = repository.getAdvancedData()
                _advancedData.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadAlphabetData() {
        viewModelScope.launch {
            try {
                val data = repository.getAlphabetData()
                _alphabetData.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}