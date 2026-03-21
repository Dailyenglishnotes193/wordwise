package com.vocabulary.wordwise.confusewords.view

import com.vocabulary.wordwise.confusewords.network.WordItem

interface ItemClickListener {

    fun onItemClick(data : ArrayList<WordItem>)
}