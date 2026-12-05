package com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model

import kotlinx.serialization.SerialName

data class WeatherObject(
    @SerialName("elevation")
    val elevation: Double,
    @SerialName("generationtime_ms")
    val generationTimeMs: Double,
    @SerialName("hourly")
    val hourly: Hourly,
    @SerialName("hourly_units")
    val hourlyUnits: HourlyUnits,
    @SerialName("latitude")
    val latitude: Double,
    @SerialName("longitude")
    val longitude: Double,
    @SerialName("timezone")
    val timezone: String,
    @SerialName("timezone_abbreviation")
    val timezoneAbbreviation: String,
    @SerialName("utc_offset_seconds")
    val utcOffsetSeconds: Int,
    @SerialName("current")
    val current: Current
)