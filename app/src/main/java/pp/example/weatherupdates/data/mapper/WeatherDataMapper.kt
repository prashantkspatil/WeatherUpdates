package pp.example.weatherupdates.data.mapper

import pp.example.weatherupdates.data.remote.WeatherDataDto
import pp.example.weatherupdates.domain.weather.WeatherData

fun WeatherDataDto.toWeatherData(): WeatherData {
    return WeatherData(
        time = this.lastUpdated,
        temperatureCelsius = this.tempCelsius,
        windSpeed = this.windSpeed,
        humidity = this.humidity
    )
}