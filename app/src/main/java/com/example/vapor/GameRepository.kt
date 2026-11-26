
package com.example.vapor

import kotlinx.coroutines.flow.Flow

class GameRepository(
    private val dao: GameDao,
    private val api: GameApi
) {

    // La UI legge sempre dal database locale
    fun getAllGames(): Flow<List<GameEntity>> {
        return dao.getAllGames()
    }

    // La pagina Home legge solo i preferiti
    fun getSavedGames(): Flow<List<GameEntity>> {
        return dao.getSavedGames()
    }

    // Recupera i dati dalla rete e aggiorna Room
    suspend fun refreshGames() {

        val remoteGames = api.getGames()

        val entities = remoteGames.map {
            it.toEntity()
        }

        dao.refreshGames(entities)
    }

    // Aggiunge o rimuove un gioco dai preferiti
    suspend fun setGameSaved(
        index: Int,
        saved: Boolean
    ) {
        dao.setGameSaved(index, saved)
    }
}
