package com.example.weatherapp.network

// "object" = only ONE AppConstants exists in the whole app.
// We never write AppConstants() -- we just use AppConstants.API_KEY
object AppConstants {

    // The start of every weather address. MUST end with "/"
    const val WEATHER_BASE_URL = "https://api.openweathermap.org/"

    // Paste your own key between the quotes. Keep the quotes.
    const val API_KEY = "YOUR_API_KEY_HERE"

    // "metric" = Celsius + m/s.  "imperial" = Fahrenheit + mph.
    const val UNITS = "metric"
}