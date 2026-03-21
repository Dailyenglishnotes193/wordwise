package com.vocabulary.wordwise.utils

import android.graphics.Typeface
import android.text.Spannable
import android.text.SpannableString
import android.text.style.StyleSpan

object TextUtils {

    fun boldFirstWord(text: String): SpannableString {
        val firstWordEnd = text.indexOf(" ")
        val spannable = SpannableString(text)

        spannable.setSpan(
            StyleSpan(Typeface.BOLD),
            0,
            if (firstWordEnd == -1) text.length else firstWordEnd,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        return spannable
    }
}