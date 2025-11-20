package com.example.weatherapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.model.ForecastResponse
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.repository.WeatherRepository
import com.example.weatherapp.utils.Constants
import com.example.weatherapp.utils.Resource
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _currentWeather = MutableLiveData<Resource<WeatherResponse>>()
    val currentWeather: LiveData<Resource<WeatherResponse>> = _currentWeather

    private val _forecast = MutableLiveData<Resource<ForecastResponse>>()
    val forecast: LiveData<Resource<ForecastResponse>> = _forecast

    fun getCurrentWeather(cityName: String) {
        _currentWeather.value = Resource.Loading
        viewModelScope.launch {
            val result = repository.getCurrentWeather(cityName, Constants.API_KEY)
            _currentWeather.value = result
        }
    }

    fun getCurrentWeatherByCoordinates(latitude: Double, longitude: Double) {
        _currentWeather.value = Resource.Loading
        viewModelScope.launch {
            val result = repository.getCurrentWeatherByCoordinates(latitude, longitude, Constants.API_KEY)
            _currentWeather.value = result
        }
    }

    fun getForecast(cityName: String) {
        _forecast.value = Resource.Loading
        viewModelScope.launch {
            val result = repository.getForecast(cityName, Constants.API_KEY)
            _forecast.value = result
        }
    }

    fun getForecastByCoordinates(latitude: Double, longitude: Double) {
        _forecast.value = Resource.Loading
        viewModelScope.launch {
            val result = repository.getForecastByCoordinates(latitude, longitude, Constants.API_KEY)
            _forecast.value = result
        }
    }
}
