package com.example.weatherapp.network

// "object" = only ONE AppConstants exists in the whole app.
// We never write AppConstants() -- we just use AppConstants.API_KEY
object AppConstants {

    // The start of every weather address. MUST end with "/"
    const val WEATHER_BASE_URL = "https://api.openweathermap.org/"

    // Paste your own key between the quotes. Keep the quotes.
    const val API_KEY = "e275afad81908887d9b24b05ab98fe6f"

    // "metric" = Celsius + m/s.  "imperial" = Fahrenheit + mph.
    const val UNITS = "metric"
}