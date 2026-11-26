
package com.example.vapor

fun Game.toEntity(): GameEntity {
    return GameEntity(
        index = index,
        name = name,
        platform = platform,
        tags = tags,
        howLongToBeat = howLongToBeat,
        review = review
    )
}

fun GameEntity.toGame(): Game {
    return Game(
        index = index,
        name = name,
        platform = platform,
        tags = tags,
        howLongToBeat = howLongToBeat,
        review = review
    )
}
