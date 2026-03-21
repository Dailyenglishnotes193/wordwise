package com.vocabulary.wordwise.oneword.network

data class FearResponseData (
    val fearVocab : ArrayList<OneWordData>
)

data class GroupResponseData (
    val groupVocab : ArrayList<OneWordData>
)

data class OneWordData(
    val word: String,
    val meaning: String
)