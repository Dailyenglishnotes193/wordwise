package com.vocabulary.wordwise.home.network

data class HomeDataResponse(
    val wordOfTheDay: WordOfTheDay,
    val categories: ArrayList<Category>
)


data class WordOfTheDay(
    val word: String,
    val meaning: String,
    val example: String,
    val image: String
)

data class Category(
    val id: Int,
    val title: String,
    val image: String
)