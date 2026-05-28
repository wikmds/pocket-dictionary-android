package com.example.pocketdictionary.domain.model

data class Word(
    val id: Int,
    val term: String,
    val transcription: String,
    val partOfSpeech: String,
    val translation: String,
    val example: String,
    val exampleTranslation: String
)

data class HistoryItem(
    val id: Int,
    val userId: Int,
    val query: String,
    val searchedAt: String
)

data class User(
    val userId: Int,
    val token: String
)