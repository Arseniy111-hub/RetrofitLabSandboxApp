package com.example.retrofitlabsandboxapp.mvi.weather

import com.example.retrofitlabsandboxapp.NavigationFolder.Weather.BottomNavigationTabsUnits
import com.example.retrofitlabsandboxapp.RetrofidFolder.NetworkResult
import com.example.retrofitlabsandboxapp.RetrofidFolder.weather.Model.WeatherObject

data class WeatherState(
    val stub: String = "",
    val selectedBottomTab: BottomNavigationTabsUnits = BottomNavigationTabsUnits.NOVOKUYBISHEVSK,
    val result: NetworkResult<WeatherObject> = NetworkResult.BeforeRequests
)
