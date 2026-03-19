package com.vocabulary.wordwise.titlelist.network

data class IdiomResponseData(
    val idioms: ArrayList<WordData>
)

data class CorporateResponseData(
    val corporate : ArrayList<WordData>
)

data class AdvancedResponseData(
    val advanced : ArrayList<WordData>
)

data class AlphabetResponseData(
    val alphabet : ArrayList<WordData>
)

data class WordData(
    val id : Int,
    val title: String,
    val meaning: String,
    val example: String,
    val image: String
)
