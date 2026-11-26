
package com.example.vapor

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GameViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val database =
        GameDatabase.getDatabase(application)

    private val repository = GameRepository(
        dao = database.gameDao(),
        api = RetrofitClient.api
    )

    // Tutti i giochi da Room
    val games: StateFlow<List<GameEntity>> =
        repository.getAllGames().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    // Giochi salvati da Room
    val savedGames: StateFlow<List<GameEntity>> =
        repository.getSavedGames().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    private val _errorMessage =
        MutableStateFlow<String?>(null)

    val errorMessage = _errorMessage.asStateFlow()

    private val _isRefreshing =
        MutableStateFlow(false)

    val isRefreshing = _isRefreshing.asStateFlow()

    init {
        refreshGames()
    }

    // Sincronizzazione con la rete
    fun refreshGames() {

        if (_isRefreshing.value) return

        viewModelScope.launch {

            _isRefreshing.value = true
            _errorMessage.value = null

            try {
                repository.refreshGames()

            } catch (e: Exception) {

                _errorMessage.value =
                    e.localizedMessage
                        ?: "Errore durante la sincronizzazione"

            } finally {
                _isRefreshing.value = false
            }
        }
    }

    // Salva o rimuove un gioco
    fun toggleSaved(game: GameEntity) {

        viewModelScope.launch {

            repository.setGameSaved(
                index = game.index,
                saved = !game.isSaved
            )
        }
    }
}
