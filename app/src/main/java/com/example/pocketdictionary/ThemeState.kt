package com.example.pocketdictionary

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object ThemeState {
    var isDarkTheme by mutableStateOf(false)
        private set

    fun toggle() {
        isDarkTheme = !isDarkTheme
    }
}