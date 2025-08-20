package pp.example.weatherupdates.presentation

import pp.example.weatherupdates.domain.weather.WeatherData

data class WeatherState (
    val weatherData: WeatherData? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)