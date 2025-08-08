package com.example.simplesampleapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SimpleSampleApplication: Application() {
    companion object {
        private val TAG = SimpleSampleApplication::class.java.simpleName
    }
}