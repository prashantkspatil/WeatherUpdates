package pp.example.weatherupdates.data.repository

import pp.example.weatherupdates.data.mapper.toWeatherData
import pp.example.weatherupdates.data.remote.WeatherApi
import pp.example.weatherupdates.domain.repository.WeatherRepository
import pp.example.weatherupdates.domain.util.Resource
import pp.example.weatherupdates.domain.weather.WeatherData
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    val weatherApi: WeatherApi
): WeatherRepository {
    override suspend fun getCurrentWeatherInfo(location: String): Resource<WeatherData> {
        return Resource<WeatherData>.Success<WeatherData>(
            data = weatherApi.getWeatherData(q = location).current.toWeatherData()
        )
    }

    override suspend fun getCurrentWeatherInfo(
        lat: Double,
        long: Double
    ): Resource<WeatherData> {
        return Resource<WeatherData>.Success<WeatherData>(
            data = weatherApi.getWeatherData(q = "${lat},${long}").current.toWeatherData()
        )
    }
}