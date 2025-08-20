package pp.example.weatherupdates.data.remote

import pp.example.weatherupdates.BuildConfig
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("v1/current.json")
    suspend fun getWeatherData(
        @Query("q") q: String
    ): CurrentWeatherDto
}