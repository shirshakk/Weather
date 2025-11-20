package com.example.weatherapp.ui.dashboard

import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.weatherapp.R
import com.example.weatherapp.data.model.ForecastItem
import com.example.weatherapp.databinding.ActivityDashboardBinding
import com.example.weatherapp.ui.adapter.ForecastAdapter
import com.example.weatherapp.ui.viewmodel.WeatherViewModel
import com.example.weatherapp.utils.Constants
import com.example.weatherapp.utils.Resource
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.roundToInt

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private lateinit var viewModel: WeatherViewModel
    private lateinit var forecastAdapter: ForecastAdapter
    private var currentCity: String = "London"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewModel()
        setupRecyclerView()
        setupSearchFeature()
        setupSwipeRefresh()
        loadWeatherData(currentCity)
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[WeatherViewModel::class.java]

        // Observe current weather
        viewModel.currentWeather.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    showLoading()
                }
                is Resource.Success -> {
                    hideLoading()
                    val weather = resource.data
                    currentCity = weather.name

                    // Display current weather
                    binding.apply {
                        weatherCard.visibility = View.VISIBLE
                        tvCityName.text = weather.name

                        // Format and display date
                        val dateFormat = SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.getDefault())
                        tvDate.text = dateFormat.format(Date())

                        // Display temperature
                        tvTemperature.text = "${weather.main.temp.roundToInt()}°C"

                        // Display weather description
                        tvWeatherDescription.text = weather.weather.firstOrNull()?.description?.replaceFirstChar {
                            if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
                        } ?: ""

                        // Display weather details
                        tvFeelsLike.text = "${weather.main.feelsLike.roundToInt()}°C"
                        tvHumidity.text = "${weather.main.humidity}%"
                        tvWindSpeed.text = "${weather.wind.speed} m/s"
                        tvPressure.text = "${weather.main.pressure} hPa"
                        tvVisibility.text = "${weather.visibility / 1000} km"

                        // Load weather icon
                        val iconUrl = Constants.getWeatherIconUrl(weather.weather.firstOrNull()?.icon ?: "")
                        Glide.with(this@DashboardActivity)
                            .load(iconUrl)
                            .placeholder(R.drawable.ic_launcher_foreground)
                            .error(R.drawable.ic_launcher_foreground)
                            .into(ivWeatherIcon)
                    }
                }
                is Resource.Error -> {
                    hideLoading()
                    showError(resource.message)
                }
            }
        }

        // Observe forecast
        viewModel.forecast.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    // Loading handled by current weather
                }
                is Resource.Success -> {
                    binding.swipeRefreshLayout.isRefreshing = false
                    val forecast = resource.data

                    // Filter to get one forecast per day (at 12:00 PM if available)
                    val dailyForecasts = filterDailyForecasts(forecast.list)

                    if (dailyForecasts.isNotEmpty()) {
                        binding.tvForecastHeader.visibility = View.VISIBLE
                        binding.rvForecast.visibility = View.VISIBLE
                        forecastAdapter.updateData(dailyForecasts)
                    }
                }
                is Resource.Error -> {
                    binding.swipeRefreshLayout.isRefreshing = false
                    Toast.makeText(this, "Failed to load forecast: ${resource.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun setupRecyclerView() {
        forecastAdapter = ForecastAdapter(emptyList())
        binding.rvForecast.apply {
            layoutManager = LinearLayoutManager(this@DashboardActivity)
            adapter = forecastAdapter
        }
    }

    private fun setupSearchFeature() {
        binding.btnSearch.setOnClickListener {
            performSearch()
        }

        binding.etSearch.setOnEditorActionListener { _, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                (event?.keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_DOWN)) {
                performSearch()
                return@setOnEditorActionListener true
            }
            false
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            loadWeatherData(currentCity)
        }
    }

    private fun performSearch() {
        val cityName = binding.etSearch.text.toString().trim()
        if (cityName.isNotEmpty()) {
            hideKeyboard()
            loadWeatherData(cityName)
            binding.etSearch.text?.clear()
        } else {
            Toast.makeText(this, "Please enter a city name", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadWeatherData(cityName: String) {
        viewModel.getCurrentWeather(cityName)
        viewModel.getForecast(cityName)
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.weatherCard.visibility = View.GONE
        binding.tvError.visibility = View.GONE
        binding.rvForecast.visibility = View.GONE
        binding.tvForecastHeader.visibility = View.GONE
    }

    private fun hideLoading() {
        binding.progressBar.visibility = View.GONE
        binding.swipeRefreshLayout.isRefreshing = false
    }

    private fun showError(message: String) {
        binding.tvError.visibility = View.VISIBLE
        binding.tvError.text = message
        binding.weatherCard.visibility = View.GONE
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.etSearch.windowToken, 0)
    }

    private fun filterDailyForecasts(forecastList: List<ForecastItem>): List<ForecastItem> {
        val dailyMap = mutableMapOf<String, ForecastItem>()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        for (forecast in forecastList) {
            val date = dateFormat.format(Date(forecast.dt * 1000))

            // Prefer forecasts around noon (12:00)
            if (!dailyMap.containsKey(date)) {
                dailyMap[date] = forecast
            } else {
                val currentForecast = dailyMap[date]!!
                val currentHour = SimpleDateFormat("HH", Locale.getDefault()).format(Date(currentForecast.dt * 1000)).toInt()
                val newHour = SimpleDateFormat("HH", Locale.getDefault()).format(Date(forecast.dt * 1000)).toInt()

                // Replace if new forecast is closer to noon (12:00)
                if (Math.abs(newHour - 12) < Math.abs(currentHour - 12)) {
                    dailyMap[date] = forecast
                }
            }
        }

        return dailyMap.values.take(5).toList()
    }
}
