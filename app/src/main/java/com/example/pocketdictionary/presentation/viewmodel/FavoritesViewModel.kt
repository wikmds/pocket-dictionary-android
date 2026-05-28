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

data class FavoritesState(
    val isLoading: Boolean = false,
    val favorites: List<Word> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: WordRepository
) : ViewModel() {

    private val _state = MutableStateFlow(FavoritesState())
    val state: StateFlow<FavoritesState> = _state

    fun loadFavorites() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            try {
                val favorites = repository.getFavorites(UserSession.userId)
                _state.value = _state.value.copy(isLoading = false, favorites = favorites)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = "Ошибка загрузки избранного")
            }
        }
    }
}