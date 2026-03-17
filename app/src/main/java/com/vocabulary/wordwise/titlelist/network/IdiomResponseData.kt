package com.vocabulary.wordwise.titlelist.network

data class IdiomResponseData(
    val idioms: ArrayList<Idiom>
)

data class Idiom(
    val title: String,
    val meaning: String,
    val example: String,
    val image: String
)
