package com.example.vapor

import retrofit2.http.GET

interface GameApi {

    @GET("games")
    suspend fun getGames(): List<Game>

}
