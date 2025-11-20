package com.example.weatherapp.utils

object Constants {
    // TODO: Replace with your OpenWeatherMap API key
    const val API_KEY = "41b204cd714eee7c6fb4194e286c5ec6"

    const val ICON_URL = "https://openweathermap.org/img/wn/"

    fun getWeatherIconUrl(icon: String): String {
        return "$ICON_URL$icon@2x.png"
    }
}
