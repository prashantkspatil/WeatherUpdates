package pp.example.weatherupdates.domain.weather

data class WeatherData(
    val time: String?,
    val temperatureCelsius: Double?,
    val windSpeed: Double?,
    val humidity: Double?
)