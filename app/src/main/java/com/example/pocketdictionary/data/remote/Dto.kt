package com.example.pocketdictionary.data.remote

import com.google.gson.annotations.SerializedName

data class WordDto(
    val id: Int,
    val term: String,
    val transcription: String,
    @SerializedName("partOfSpeech") val part_of_speech: String,
    val translation: String,
    val example: String,
    @SerializedName("exampleTranslation") val example_translation: String
)

data class HistoryDto(
    val id: Int,
    @SerializedName("userId") val user_id: Int,
    val query: String,
    @SerializedName("searchedAt") val searched_at: String
)

data class FavoriteRequest(
    @SerializedName("userId") val user_id: Int,
    @SerializedName("wordId") val word_id: Int
)

data class AuthRequest(
    val login: String,
    val password: String
)

data class AuthResponse(
    val token: String,
    val userId: Int
)