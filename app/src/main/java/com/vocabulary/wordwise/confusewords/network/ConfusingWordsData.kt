package com.vocabulary.wordwise.confusewords.network

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class ConfusingWordsData(
    val confusing: List<ConfusingWordSet>
)

data class ConfusingWordSet(
    val category: String,
    val items: ArrayList<WordItem>
)


@Parcelize
data class WordItem(
    val title: String,
    val meaning: String,
    val example: String
) : Parcelable
