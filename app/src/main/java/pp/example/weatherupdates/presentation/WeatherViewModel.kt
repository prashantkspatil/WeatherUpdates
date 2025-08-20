package pp.example.weatherupdates.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pp.example.weatherupdates.domain.location.LocationTracker
import pp.example.weatherupdates.domain.repository.WeatherRepository
import pp.example.weatherupdates.domain.util.Resource
import pp.example.weatherupdates.domain.weather.WeatherData
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    val repository: WeatherRepository,
    val locationTracker: LocationTracker
): ViewModel() {

    private val _state = MutableStateFlow(WeatherState())
    val state = _state.onStart {
            //loadWeatherInfo()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            WeatherState()
        )

    fun loadWeatherInfo() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            locationTracker.getCurrentLocation()?.let { location ->
                when (val result = repository.getCurrentWeatherInfo(location.latitude, location.longitude)) {
                //when (val result = repository.getCurrentWeatherInfo("London")) {
                        is Resource.Success<WeatherData> -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                error = null,
                                weatherData = result.data
                            )
                        }
                    }

                    is Resource.Error<*> -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            } ?: run {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = "Couldn't retrieve last location, make sure to grant permission and enable GPS."
                    )
                }
            }

            _state.update {
                it.copy(
                )
            }
        }
    }
}