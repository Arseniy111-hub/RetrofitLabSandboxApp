package com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model

import com.google.gson.annotations.SerializedName

data class Hourly(
    @SerializedName("temperature_2m")
    val temperature2m: List<Any>,
    @SerializedName("time")
    val time: List<String>
)