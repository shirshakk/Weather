package com.example.weatherapp.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {

    fun Long.toFormattedDate(pattern: String = "EEEE, MMMM d, yyyy"): String {
        val date = Date(this * 1000)
        val formatter = SimpleDateFormat(pattern, Locale.getDefault())
        return formatter.format(date)
    }

    fun Long.toFormattedTime(pattern: String = "HH:mm"): String {
        val date = Date(this * 1000)
        val formatter = SimpleDateFormat(pattern, Locale.getDefault())
        return formatter.format(date)
    }

    fun getCurrentDate(pattern: String = "EEEE, MMMM d, yyyy"): String {
        val formatter = SimpleDateFormat(pattern, Locale.getDefault())
        return formatter.format(Date())
    }
}

object TemperatureUtils {

    fun Double.toCelsius(): Int {
        return this.toInt()
    }

    fun Double.toFahrenheit(): Int {
        return ((this * 9/5) + 32).toInt()
    }

    fun formatTemperature(temp: Double, unit: String = "C"): String {
        return if (unit == "F") {
            "${temp.toFahrenheit()}°F"
        } else {
            "${temp.toCelsius()}°C"
        }
    }
}

object WeatherUtils {

    fun getWeatherCondition(description: String): String {
        return description.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
        }
    }

    fun visibilityInKm(meters: Int): String {
        return "${meters / 1000} km"
    }

    fun formatWindSpeed(speed: Double): String {
        return String.format("%.1f m/s", speed)
    }
}
