package com.example.pocketdictionary

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object UserSession {
    var userId by mutableStateOf(0)
    var token by mutableStateOf("")

    fun login(userId: Int, token: String) {
        this.userId = userId
        this.token = token
    }

    fun logout() {
        userId = 0
        token = ""
    }
}