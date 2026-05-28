package com.example.pocketdictionary.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pocketdictionary.domain.model.Word
import com.example.pocketdictionary.domain.repository.WordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SearchState(
    val isLoading: Boolean = false,
    val words: List<Word> = emptyList(),
    val error: String? = null,
    val query: String = "",
    val history: List<String> = emptyList(),
    val isHistoryVisible: Boolean = false
)

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: WordRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SearchState())
    val state: StateFlow<SearchState> = _state

    private val maxHistorySize = 10

    fun onQueryChange(query: String) {
        _state.value = _state.value.copy(
            query = query,
            isHistoryVisible = query.isEmpty()
        )
    }

    fun search(query: String) {
        if (query.isBlank()) return
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null, isHistoryVisible = false)
            try {
                val results = repository.searchWords(query)
                addToHistory(query)
                _state.value = _state.value.copy(isLoading = false, words = results)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = "Ошибка поиска")
            }
        }
    }

    fun clearQuery() {
        _state.value = _state.value.copy(query = "", words = emptyList(), isHistoryVisible = false)
    }

    fun showHistory() {
        _state.value = _state.value.copy(isHistoryVisible = true)
    }

    fun hideHistory() {
        _state.value = _state.value.copy(isHistoryVisible = false)
    }

    fun clearHistory() {
        _state.value = _state.value.copy(history = emptyList())
    }

    private fun addToHistory(query: String) {
        val currentHistory = _state.value.history.toMutableList()
        currentHistory.remove(query)
        currentHistory.add(0, query)
        if (currentHistory.size > maxHistorySize) {
            currentHistory.removeAt(currentHistory.size - 1)
        }
        _state.value = _state.value.copy(history = currentHistory)
    }
}