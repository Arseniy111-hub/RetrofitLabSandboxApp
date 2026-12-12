package com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model

import com.google.gson.annotations.SerializedName


data class HourlyUnits(
    @SerializedName("temperature_2m")
    val temperature2m: String
)