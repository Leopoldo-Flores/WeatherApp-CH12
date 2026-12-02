package com.example.weatherapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// object = only ONE RetrofitClient in the whole app
object RetrofitClient {

    // "by lazy" = don't build this until the first time someone uses it.
    // After that, reuse the same one forever.
    val weatherApiService: WeatherApiService by lazy {
        Retrofit.Builder()
            .baseUrl(AppConstants.WEATHER_BASE_URL)   // where the server is
            .addConverterFactory(GsonConverterFactory.create())  // JSON -> Kotlin
            .build()                                  // finish setup
            .create(WeatherApiService::class.java)    // make the real menu
    }
}