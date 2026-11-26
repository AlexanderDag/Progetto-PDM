package com.example.vaporfinal.userinterfac

data class Game(
    val index: Int,
    val name: String,
    val platform: List<String>,
    val tags: List<String>,
    val howLongToBeat: String,
    val review: String
)
