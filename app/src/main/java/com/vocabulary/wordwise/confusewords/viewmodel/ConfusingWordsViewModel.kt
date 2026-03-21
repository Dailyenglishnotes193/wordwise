package com.vocabulary.wordwise.confusewords.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vocabulary.wordwise.confusewords.data.ConfusingWordsRepository
import com.vocabulary.wordwise.confusewords.network.ConfusingWordsData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConfusingWordsViewModel @Inject constructor(
    private val repository: ConfusingWordsRepository
) : ViewModel() {

    private val _confusingWordsData = MutableLiveData<ConfusingWordsData>()
    val confusingWordsData: LiveData<ConfusingWordsData> = _confusingWordsData

    fun loadConfusingData() {
        viewModelScope.launch {
            try {
                val data = repository.getConfusingData()
                _confusingWordsData.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}