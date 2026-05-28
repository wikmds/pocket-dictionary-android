package com.example.pocketdictionary.domain.repository

import com.example.pocketdictionary.domain.model.HistoryItem
import com.example.pocketdictionary.domain.model.User
import com.example.pocketdictionary.domain.model.Word

interface WordRepository {

    suspend fun searchWords(query: String): List<Word>

    suspend fun getWordById(id: Int): Word

    suspend fun getFavorites(userId: Int): List<Word>

    suspend fun addFavorite(userId: Int, wordId: Int)

    suspend fun removeFavorite(userId: Int, wordId: Int)

    suspend fun isFavorite(userId: Int, wordId: Int): Boolean

    suspend fun getHistory(userId: Int): List<HistoryItem>

    suspend fun register(login: String, password: String): User

    suspend fun login(login: String, password: String): User
}