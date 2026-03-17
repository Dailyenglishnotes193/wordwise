package com.vocabulary.wordwise.titlelist.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vocabulary.wordwise.titlelist.data.TitleListRepository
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
}