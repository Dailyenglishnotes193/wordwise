package com.vocabulary.wordwise.main

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class WordwiseApplication : Application(){

    override fun onCreate() {
        super.onCreate()
    }
}