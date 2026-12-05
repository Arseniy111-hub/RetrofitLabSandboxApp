package com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model

import kotlinx.serialization.SerialName

data class Current(
    @SerialName("temperature_2m")
    val temperature2m: List<String>,
    @SerialName("wind_speed_10m")
    val windSpeed10m: List<String>
)