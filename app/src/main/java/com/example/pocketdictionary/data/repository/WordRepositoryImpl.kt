package com.example.pocketdictionary.data.repository

import com.example.pocketdictionary.data.remote.ApiService
import com.example.pocketdictionary.data.remote.AuthRequest
import com.example.pocketdictionary.data.remote.FavoriteRequest
import com.example.pocketdictionary.domain.model.HistoryItem
import com.example.pocketdictionary.domain.model.User
import com.example.pocketdictionary.domain.model.Word
import com.example.pocketdictionary.domain.repository.WordRepository
import javax.inject.Inject

class WordRepositoryImpl @Inject constructor(
    private val api: ApiService
) : WordRepository {

    override suspend fun searchWords(query: String): List<Word> {
        return api.searchWords(query).map {
            Word(
                id = it.id,
                term = it.term,
                transcription = it.transcription,
                partOfSpeech = it.part_of_speech,
                translation = it.translation,
                example = it.example,
                exampleTranslation = it.example_translation
            )
        }
    }

    override suspend fun getWordById(id: Int): Word {
        val dto = api.getWordById(id)
        return Word(
            id = dto.id,
            term = dto.term,
            transcription = dto.transcription,
            partOfSpeech = dto.part_of_speech,
            translation = dto.translation,
            example = dto.example,
            exampleTranslation = dto.example_translation
        )
    }

    override suspend fun getFavorites(userId: Int): List<Word> {
        return api.getFavorites(userId).map {
            Word(
                id = it.id,
                term = it.term,
                transcription = it.transcription,
                partOfSpeech = it.part_of_speech,
                translation = it.translation,
                example = it.example,
                exampleTranslation = it.example_translation
            )
        }
    }

    override suspend fun addFavorite(userId: Int, wordId: Int) {
        api.addFavorite(FavoriteRequest(userId, wordId))
    }

    override suspend fun removeFavorite(userId: Int, wordId: Int) {
        api.removeFavorite(userId, wordId)
    }

    override suspend fun isFavorite(userId: Int, wordId: Int): Boolean {
        val result = api.isFavorite(userId, wordId)
        return result["isFavorite"] ?: false
    }

    override suspend fun getHistory(userId: Int): List<HistoryItem> {
        return api.getHistory(userId).map {
            HistoryItem(
                id = it.id,
                userId = it.user_id,
                query = it.query,
                searchedAt = it.searched_at
            )
        }
    }

    override suspend fun register(login: String, password: String): User {
        val response = api.register(AuthRequest(login, password))
        return User(userId = response.userId, token = response.token)
    }

    override suspend fun login(login: String, password: String): User {
        val response = api.login(AuthRequest(login, password))
        return User(userId = response.userId, token = response.token)
    }
}