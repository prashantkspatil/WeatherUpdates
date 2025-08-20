package pp.example.weatherupdates.domain.repository

import pp.example.weatherupdates.domain.util.Resource
import pp.example.weatherupdates.domain.weather.WeatherData

interface WeatherRepository {
    suspend fun getCurrentWeatherInfo(location: String): Resource<WeatherData>

    suspend fun getCurrentWeatherInfo(lat: Double, long: Double): Resource<WeatherData>
}