package com.example.weatherapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // by lazy - dont build this until someone uses it; then reuse the same one
    val weatherApiService: WeatherApiService by lazy {
        Retrofit.Builder()
            .baseUrl(AppConstants.WEATHER_BASE_URL) // where the server is
            .addConverterFactory(GsonConverterFactory.create()) // JSON -> Kotlin
            .build()  // finish setup
            .create(WeatherApiService::class.java) // make the real menu
    }
}