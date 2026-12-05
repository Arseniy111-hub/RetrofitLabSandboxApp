package com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model

import kotlinx.serialization.SerialName

data class HourlyUnits(
    @SerialName("temperature_2m")
    val temperature2m: String
)