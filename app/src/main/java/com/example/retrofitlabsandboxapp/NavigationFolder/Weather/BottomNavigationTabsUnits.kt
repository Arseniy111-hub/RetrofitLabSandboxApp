package com.example.retrofitlabsandboxapp.NavigationFolder.Weather

enum class BottomNavigationTabsUnits(
    val cityName: String,
    //val destination: Int,
    val latitude: Float,
    val longitude: Float
) {
    NOVOKUYBISHEVSK(
        cityName = "Novokuybishevsk",
        // destination = 1,
        latitude = 53.0995f,
        longitude = 49.9478f
    ),
    MOSCOW(
        cityName = "Moscow",
        //destination = 2,
        latitude = 55.7558f,
        longitude = 37.6173f
    ),
    SOCHI(
        cityName = "Sochi",
        //destination = 3,
        latitude = 43.5855f,
        longitude = 39.7231f
    ),
    YAKUTSK(
        cityName = "Yakutsk",
        // destination = 4,
        latitude = 62.0355f,
        longitude = 129.6755f
    )
}