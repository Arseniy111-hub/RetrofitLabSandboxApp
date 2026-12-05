package com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model

import kotlinx.serialization.SerialName

data class Hourly(
    @SerialName("temperature_2m")
    val temperature2m: List<Any>,
    @SerialName("time")
    val time: List<String>
)