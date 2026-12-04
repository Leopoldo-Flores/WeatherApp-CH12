package com.example.weatherapp.network

import com.example.weatherapp.data.WeatherResponse
import retrofit2.Response   // the envelope: status code + data
import retrofit2.http.GET    // the @GET sticky note
import retrofit2.http.Query  // the @Query sticky note

// interface = a menu. It lists WHAT we can ask for, not HOW.
// Retrofit writes the HOW for us.
interface WeatherApiService {

    // GET = "please give me data". The text is added after the base URL.
    @GET("data/2.5/weather")
    suspend fun getWeather(
        @Query("q") city: String,       // adds ?q=London
        @Query("appid") apiKey: String, // adds &appid=YOUR_KEY
        @Query("units") units: String   // adds &units=metric
    ): Response<WeatherResponse>
    // .isSuccessful = true for codes 200-299
    // .body()       = the filled-in WeatherResponse (or null)
    // .code()       = the status number: 200, 401, 404 ...
    //https://api.openweathermap.org/      <- WEATHER_BASE_URL (Step 2)
    //data/2.5/weather                     <- @GET path (this step)
    //?q=London&appid=KEY&units=metric     <- the three @Query blanks (this step)
    //https://api.openweathermap.org/data/2.5/weather?q=London&appid=KEY&units=metric
}