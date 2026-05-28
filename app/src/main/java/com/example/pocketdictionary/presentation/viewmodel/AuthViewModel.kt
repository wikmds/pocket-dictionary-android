package com.example.pocketdictionary.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pocketdictionary.UserSession
import com.example.pocketdictionary.domain.repository.WordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthState(
    val isLoading: Boolean = false,
    val userId: Int? = null,
    val token: String? = null,
    val error: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: WordRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AuthState())
    val state: StateFlow<AuthState> = _state

    fun login(login: String, password: String) {
        viewModelScope.launch {
            _state.value = AuthState(isLoading = true)
            try {
                val user = repository.login(login, password)
                UserSession.login(user.userId, user.token)
                _state.value = AuthState(userId = user.userId, token = user.token)
            } catch (e: Exception) {
                _state.value = AuthState(error = "Неверный логин или пароль")
            }
        }
    }

    fun register(login: String, password: String) {
        viewModelScope.launch {
            _state.value = AuthState(isLoading = true)
            try {
                val user = repository.register(login, password)
                UserSession.login(user.userId, user.token)
                _state.value = AuthState(userId = user.userId, token = user.token)
            } catch (e: Exception) {
                _state.value = AuthState(error = "Ошибка: ${e.message}")
            }
        }
    }
}