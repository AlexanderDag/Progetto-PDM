
package com.example.vapor

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {

    // Tutti i giochi presenti nel database
    @Query("SELECT * FROM games ORDER BY name ASC")
    fun getAllGames(): Flow<List<GameEntity>>

    // Solo i giochi salvati dall'utente
    @Query("SELECT * FROM games WHERE isSaved = 1 ORDER BY name ASC")
    fun getSavedGames(): Flow<List<GameEntity>>

    // Salva un gioco ricevuto dall'API, senza duplicarlo
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertGames(games: List<GameEntity>)

    // Aggiorna i dati del gioco senza modificare isSaved
    @Query("""
        UPDATE games
        SET name = :name,
            platform = :platform,
            tags = :tags,
            howLongToBeat = :howLongToBeat,
            review = :review
        WHERE `index` = :index
    """)
    suspend fun updateGameData(
        index: Int,
        name: String,
        platform: List<String>,
        tags: List<String>,
        howLongToBeat: String,
        review: String
    )

    // Sincronizza i giochi provenienti dall'API
    @Transaction
    suspend fun refreshGames(games: List<GameEntity>) {

        insertGames(games)

        games.forEach { game ->
            updateGameData(
                index = game.index,
                name = game.name,
                platform = game.platform,
                tags = game.tags,
                howLongToBeat = game.howLongToBeat,
                review = game.review
            )
        }
    }

    // Salva o rimuove un gioco dai preferiti
    @Query("UPDATE games SET isSaved = :saved WHERE `index` = :index")
    suspend fun setGameSaved(
        index: Int,
        saved: Boolean
    )

}
