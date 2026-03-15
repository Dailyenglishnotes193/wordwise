package com.vocabulary.wordwise.home.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vocabulary.wordwise.home.data.HomeDataRepository
import com.vocabulary.wordwise.home.network.HomeDataResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeDataRepository
) : ViewModel() {
    private val _data = MutableLiveData<HomeDataResponse>()
    val data: LiveData<HomeDataResponse> = _data

    fun loadData() {
        viewModelScope.launch {
            try {
                val data = repository.getHomeData()
                _data.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}