package com.example.retrofitlabsandboxapp.ScreensFolder.WeatherScreens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.retrofitlabsandboxapp.NavigationFolder.Weather.BottomNavigationTabsUnits
import com.example.retrofitlabsandboxapp.mvi.weather.WeatherIntent
import com.example.retrofitlabsandboxapp.mvi.weather.WeatherState

@Composable
fun BottomMenu(
    modifier: Modifier = Modifier,
    state: WeatherState,
    onIntent: (WeatherIntent) -> Unit
) {
    //val startDestination = BottomNavigationTabsUnits.NOVOKUYBISHEVSK
    val selectedTabIndex = state.selectedBottomTab.ordinal

    SecondaryTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier.fillMaxWidth()
    ) {
        BottomNavigationTabsUnits.entries.forEachIndexed { index, tab ->
            Tab(
                selected = selectedTabIndex == index,
                onClick = {
                    onIntent(WeatherIntent.SwitchBottomTab(tab))
                },
                modifier = Modifier,
                text = {
                    Text(tab.cityName)
                },
                selectedContentColor = MaterialTheme.colorScheme.primary,
                unselectedContentColor = MaterialTheme.colorScheme.secondary
            )
        }
    }
}