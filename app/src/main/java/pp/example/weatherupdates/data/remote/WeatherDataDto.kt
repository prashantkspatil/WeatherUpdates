package pp.example.weatherupdates.data.remote

import com.google.gson.annotations.SerializedName

data class WeatherDataDto (
    @SerializedName("last_updated")
    val lastUpdated:String,
    @SerializedName("temp_c")
    val tempCelsius: Double,
    @SerializedName("wind_mph")
    val windSpeed: Double,
    val humidity: Double,
)