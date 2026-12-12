package com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model

import com.google.gson.annotations.SerializedName


data class Current(
    @SerializedName("temperature_2m")
    val temperature2m: Float,
    @SerializedName("wind_speed_10m")
    val windSpeed10m: Float
)