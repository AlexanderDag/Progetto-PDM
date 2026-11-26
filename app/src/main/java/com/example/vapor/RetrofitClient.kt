
package com.example.vapor

import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType

object RetrofitClient {

    private const val BASE_URL = "http://192.168.1.8:3000/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    val api: GameApi by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                json.asConverterFactory(
                    "application/json".toMediaType()
                )
            )
            .build()
            .create(GameApi::class.java)
    }
}
