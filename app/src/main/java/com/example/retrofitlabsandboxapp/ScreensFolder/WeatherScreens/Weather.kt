package com.example.retrofitlabsandboxapp.ScreensFolder.WeatherScreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.retrofitlabsandboxapp.RetrofidFolder.NetworkResult
import com.example.retrofitlabsandboxapp.mvi.weather.WeatherIntent
import com.example.retrofitlabsandboxapp.mvi.weather.WeatherState
import com.example.retrofitlabsandboxapp.ui.LoadingIndicator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Weather(
    modifier: Modifier = Modifier,
    onIntent: (WeatherIntent) -> Unit,
    state: WeatherState
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Погода в ${state.selectedBottomTab.cityName}")
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier.padding(paddingValues)
        ) {
            BottomMenu(
                modifier = Modifier,
                state = state,
                onIntent = onIntent
            )
            when (val result = state.result) {
                NetworkResult.BeforeRequests -> {}
                NetworkResult.Empty -> {
                    Box(
                        contentAlignment = Alignment.TopCenter,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text("На сервере не нашлось информации о погоде в этом регионе")
                    }
                }

                is NetworkResult.IsError -> {
                    Box(
                        contentAlignment = Alignment.TopCenter,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(result.message)
                    }
                }

                NetworkResult.IsLoading -> {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        LoadingIndicator.Show()
                    }

                }

                is NetworkResult.IsSuccess -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,

                        ) {
                        Icon(
                            Icons.Default.CloudQueue,
                            "Cloud Icon",
                            modifier = Modifier.size(100.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "Температура: " +
                                    "${result.data.current.temperature2m.toInt()} ℃"
                        )
                        Text(
                            "Скорость ветра:" +
                                    " ${result.data.current.windSpeed10m.toInt()} км/ч "
                        )

                    }
                }
            }


        }
    }
}
