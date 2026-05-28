package com.example.pocketdictionary.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pocketdictionary.UserSession
import com.example.pocketdictionary.domain.model.Word
import com.example.pocketdictionary.domain.repository.WordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WordDetailState(
    val isLoading: Boolean = false,
    val word: Word? = null,
    val isFavorite: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class WordDetailViewModel @Inject constructor(
    private val repository: WordRepository
) : ViewModel() {

    private val _state = MutableStateFlow(WordDetailState())
    val state: StateFlow<WordDetailState> = _state

    fun loadWord(wordId: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            try {
                val word = repository.getWordById(wordId)
                val isFavorite = repository.isFavorite(UserSession.userId, wordId)
                _state.value = _state.value.copy(
                    isLoading = false,
                    word = word,
                    isFavorite = isFavorite
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = "Ошибка загрузки слова")
            }
        }
    }

    fun toggleFavorite() {
        val word = _state.value.word ?: return
        viewModelScope.launch {
            try {
                if (_state.value.isFavorite) {
                    repository.removeFavorite(UserSession.userId, word.id)
                    _state.value = _state.value.copy(isFavorite = false)
                } else {
                    repository.addFavorite(UserSession.userId, word.id)
                    _state.value = _state.value.copy(isFavorite = true)
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = "Ошибка обновления избранного")
            }
        }
    }
}