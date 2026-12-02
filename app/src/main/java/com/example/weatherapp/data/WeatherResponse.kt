package com.example.weatherapp.data

// A "data class" is a lunchbox: it only holds values, it has no buttons or logic.
// Each "val" is one labeled compartment. The labels MUST match the JSON labels.
data class WeatherResponse(
    val name: String,             // city name, like "London"
    val main: Main,               // a smaller box holding temp + humidity
    val weather: List<Weather>,   // a LIST of conditions -- we use the first one
    val wind: Wind                // a smaller box holding wind speed
)

// The "main" box from the JSON
data class Main(
    val temp: Double,     // temperature, Celsius because we ask for metric
    val humidity: Int     // humidity percent, 81 means 81%
)

// One item from the "weather" list
data class Weather(
    val description: String  // "clear sky", "light rain", ...
)

// The "wind" box from the JSON
data class Wind(
    val speed: Double  // wind speed in meters per second
)