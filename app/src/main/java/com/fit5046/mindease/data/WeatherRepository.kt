package com.fit5046.mindease.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object WeatherRepository {
    private val api = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(WeatherApiService::class.java)

    suspend fun fetchMelbourneWeather(): WeatherResponse {
        return api.getWeather(
            latitude = -37.8136,
            longitude = 144.9631
        )
    }
}