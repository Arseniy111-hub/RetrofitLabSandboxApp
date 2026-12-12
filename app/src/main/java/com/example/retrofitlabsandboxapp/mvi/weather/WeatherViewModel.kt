package com.example.retrofitlabsandboxapp.mvi.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitlabsandboxapp.Logs.Tags
import com.example.retrofitlabsandboxapp.Logs.writeLog
import com.example.retrofitlabsandboxapp.RetrofidFolder.NetworkResult
import com.example.retrofitlabsandboxapp.RetrofidFolder.RetrofitInstance
import com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model.WeatherObject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val _state = MutableStateFlow(WeatherState())
    val state = _state.asStateFlow()
    private var job: Job? = null

    private fun updateSuccessSearchResult(result: WeatherObject?) {
        if (result != null) {
            _state.update {
                it.copy(
                    result = NetworkResult.IsSuccess(result)
                )
            }
            writeLog(
                "Пришел успешный ответ: Температура: [${result.current.temperature2m}]; " +
                        "Скорость ветра [${result.current.windSpeed10m}]", Tags.WEATHER_VIEWMODEL
            )
        } else {
            _state.update {
                it.copy(
                    result = NetworkResult.Empty
                )
            }
            writeLog(
                "Пришел успешный ответ, но он оказался пустым :(", Tags.WEATHER_VIEWMODEL
            )
        }

    }

    fun onIntent(intent: WeatherIntent) {
        when (intent) {
            is WeatherIntent.SwitchBottomTab -> {

                job?.cancel()
                _state.update {
                    it.copy(
                        selectedBottomTab = intent.tab,
                        result = NetworkResult.IsLoading
                    )
                }

                job = viewModelScope.launch {
                    try {
                        val response = RetrofitInstance.weatherApi.getWeather(
                            latitude = _state.value.selectedBottomTab.latitude,
                            longitude = _state.value.selectedBottomTab.longitude
                        )
                        val body = response.body()
                        if (response.isSuccessful) {
                            updateSuccessSearchResult(body)
                        } else {
                            _state.update {
                                it.copy(
                                    result = NetworkResult.IsError("Не удачный запрос")
                                )
                            }
                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        _state.update {
                            it.copy(
                                result = NetworkResult.IsError("Сетевая ошибка")
                            )
                        }
                    }

                }
            }
        }
    }
}
