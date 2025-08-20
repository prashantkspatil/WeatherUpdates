package pp.example.weatherupdates.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun WeatherCard(
    state: WeatherState,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    state.weatherData?.let { data ->
        Card (
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.padding(16.dp)
                .background(backgroundColor)
        ) {
            Column (
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Text(
                    text = "Today: ${data.time}"
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Temperature: ${data.temperatureCelsius}°C"
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Humidity: ${data.humidity}"
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "WindSpeed: ${data.windSpeed}"
                )
            }
        }
    }
}