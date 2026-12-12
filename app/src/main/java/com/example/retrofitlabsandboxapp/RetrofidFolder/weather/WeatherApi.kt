package com.example.retrofitlabsandboxapp.RetrofidFolder.weather

import com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model.WeatherObject
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query


interface WeatherApi {
    @GET("/v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Float,
        @Query("longitude") longitude: Float,
        @Query("current") current: List<String> = listOf("temperature_2m", "wind_speed_10m")
    ): Response<WeatherObject>
}
