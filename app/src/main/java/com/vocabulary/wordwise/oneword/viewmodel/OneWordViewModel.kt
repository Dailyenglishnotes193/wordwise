package com.vocabulary.wordwise.oneword.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vocabulary.wordwise.oneword.data.OneWordRepository
import com.vocabulary.wordwise.oneword.network.FearResponseData
import com.vocabulary.wordwise.oneword.network.GroupResponseData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OneWordViewModel @Inject constructor(
    private val repository: OneWordRepository
): ViewModel() {

    private val _fearData = MutableLiveData<FearResponseData>()
    val fearData: LiveData<FearResponseData> = _fearData

    private val _groupData = MutableLiveData<GroupResponseData>()
    val groupData: LiveData<GroupResponseData> = _groupData

    fun loadData(itemId : Int){
        when(itemId) {
            5 -> loadGroupData()
            6 -> loadFearData()
        }
    }

    fun loadFearData() {
        viewModelScope.launch {
            try {
                val data = repository.getFearData()
                _fearData.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadGroupData() {
        viewModelScope.launch {
            try {
                val data = repository.getGroupData()
                _groupData.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}