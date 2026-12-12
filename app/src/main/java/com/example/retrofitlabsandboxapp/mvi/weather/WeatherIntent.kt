package com.example.retrofitlabsandboxapp.mvi.weather

import com.example.retrofitlabsandboxapp.NavigationFolder.Weather.BottomNavigationTabsUnits

sealed interface WeatherIntent {
    data class SwitchBottomTab(val tab: BottomNavigationTabsUnits) : WeatherIntent
}
