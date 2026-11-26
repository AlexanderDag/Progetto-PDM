
package com.example.vapor

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class GameEntity(

    @PrimaryKey
    val index: Int,

    val name: String,

    val platform: List<String>,

    val tags: List<String>,

    val howLongToBeat: String,

    val review: String,

    val isSaved: Boolean = false
)
