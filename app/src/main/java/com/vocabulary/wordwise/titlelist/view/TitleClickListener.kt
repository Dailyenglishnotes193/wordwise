package com.vocabulary.wordwise.titlelist.view

import com.vocabulary.wordwise.titlelist.network.WordData

interface TitleClickListener {

    fun onItemClick(data : WordData)
}