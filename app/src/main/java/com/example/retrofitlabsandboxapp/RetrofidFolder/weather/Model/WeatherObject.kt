package com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model

import com.google.gson.annotations.SerializedName


data class WeatherObject(
    @SerializedName("elevation")
    val elevation: Float,
    @SerializedName("generationtime_ms")
    val generationTimeMs: Float,
    @SerializedName("hourly")
    val hourly: Hourly,
    @SerializedName("hourly_units")
    val hourlyUnits: HourlyUnits,
    @SerializedName("latitude")
    val latitude: Float,
    @SerializedName("longitude")
    val longitude: Float,
    @SerializedName("timezone")
    val timezone: String,
    @SerializedName("timezone_abbreviation")
    val timezoneAbbreviation: String,
    @SerializedName("utc_offset_seconds")
    val utcOffsetSeconds: Int,
    @SerializedName("current")
    val current: Current
)
