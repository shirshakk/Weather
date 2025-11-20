package com.example.weatherapp.data.repository

import com.example.weatherapp.data.model.ForecastResponse
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.remote.RetrofitInstance
import com.example.weatherapp.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository {

    private val apiService = RetrofitInstance.weatherApi

    suspend fun getCurrentWeather(cityName: String, apiKey: String): Resource<WeatherResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getCurrentWeather(cityName, apiKey)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error(response.message() ?: "An error occurred")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "An error occurred")
            }
        }
    }

    suspend fun getCurrentWeatherByCoordinates(
        latitude: Double,
        longitude: Double,
        apiKey: String
    ): Resource<WeatherResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getCurrentWeatherByCoordinates(latitude, longitude, apiKey)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error(response.message() ?: "An error occurred")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "An error occurred")
            }
        }
    }

    suspend fun getForecast(cityName: String, apiKey: String): Resource<ForecastResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getForecast(cityName, apiKey)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error(response.message() ?: "An error occurred")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "An error occurred")
            }
        }
    }

    suspend fun getForecastByCoordinates(
        latitude: Double,
        longitude: Double,
        apiKey: String
    ): Resource<ForecastResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getForecastByCoordinates(latitude, longitude, apiKey)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error(response.message() ?: "An error occurred")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "An error occurred")
            }
        }
    }
}
