# Weather App - MVVM Architecture

A modern Android weather application built with MVVM architecture, featuring a beautiful UI and real-time weather data from OpenWeatherMap API.

## Features

- **Search Feature**: Search for weather in any city worldwide
- **Current Weather**: Display current temperature, humidity, wind speed, pressure, and visibility
- **5-Day Forecast**: View upcoming weather forecast with RecyclerView
- **Beautiful UI**: Modern gradient design with card-based layouts
- **Swipe to Refresh**: Pull down to refresh weather data
- **MVVM Architecture**: Clean separation of concerns

## Project Structure

```
app/src/main/java/com/example/weatherapp/
├── data/
│   ├── model/
│   │   ├── WeatherResponse.kt
│   │   └── ForecastResponse.kt
│   ├── remote/
│   │   ├── WeatherApiService.kt
│   │   └── RetrofitInstance.kt
│   └── repository/
│       └── WeatherRepository.kt
├── ui/
│   ├── dashboard/
│   │   └── DashboardActivity.kt
│   ├── adapter/
│   │   └── ForecastAdapter.kt
│   └── viewmodel/
│       └── WeatherViewModel.kt
└── utils/
    ├── Constants.kt
    └── Resource.kt
```

## Setup Instructions

### 1. Get OpenWeatherMap API Key

1. Visit [OpenWeatherMap](https://openweathermap.org/api)
2. Sign up for a free account
3. Generate your API key from the dashboard

### 2. Add API Key to Project

Open `app/src/main/java/com/example/weatherapp/utils/Constants.kt` and replace `YOUR_API_KEY_HERE` with your actual API key:

```kotlin
object Constants {
    const val API_KEY = "your_actual_api_key_here"
    // ...
}
```

### 3. Build and Run

1. Sync Gradle files
2. Build the project
3. Run on your device or emulator

## Technologies Used

- **Kotlin**: Primary programming language
- **MVVM Architecture**: Model-View-ViewModel pattern
- **Retrofit**: REST API communication
- **Coroutines**: Asynchronous programming
- **LiveData & ViewModel**: Lifecycle-aware data handling
- **Glide**: Image loading and caching
- **RecyclerView**: Efficient list display
- **Material Design**: Modern UI components
- **SwipeRefreshLayout**: Pull-to-refresh functionality

## API Endpoints Used

- **Current Weather**: `api.openweathermap.org/data/2.5/weather`
- **5-Day Forecast**: `api.openweathermap.org/data/2.5/forecast`

## UI Components

- **Dashboard**: Main screen with search and weather display
- **Search Bar**: CardView-based search with rounded corners
- **Weather Card**: Displays current weather with gradient background
- **Forecast RecyclerView**: Shows 5-day forecast in card items
- **Loading States**: ProgressBar for loading indication
- **Error Handling**: Toast messages and error TextView

## Permissions Required

- `INTERNET`: For API calls
- `ACCESS_NETWORK_STATE`: To check network connectivity

## Color Scheme

The app uses a beautiful purple gradient theme with:
- Primary: Blue (#2196F3)
- Accent: Orange (#FF9800)
- Gradient: Purple (#667eea to #764ba2)

## How to Use

1. **Search**: Enter a city name in the search bar and tap the search button or press enter
2. **View Current Weather**: See temperature, feels like, humidity, wind speed, pressure, and visibility
3. **View Forecast**: Scroll down to see the 5-day forecast
4. **Refresh**: Pull down on the screen to refresh weather data

## License

This project is open source and available for educational purposes.
