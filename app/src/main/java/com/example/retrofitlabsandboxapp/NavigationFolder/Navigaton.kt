package com.example.retrofitlabsandboxapp.NavigationFolder

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.retrofitlabsandboxapp.Logs.Tags
import com.example.retrofitlabsandboxapp.Logs.writeLog
import com.example.retrofitlabsandboxapp.ScreensFolder.ImageScreens.Image
import com.example.retrofitlabsandboxapp.ScreensFolder.LogsScreen
import com.example.retrofitlabsandboxapp.ScreensFolder.PostScreens.FullScreenPost
import com.example.retrofitlabsandboxapp.ScreensFolder.PostScreens.Post
import com.example.retrofitlabsandboxapp.ScreensFolder.WeatherScreens.Weather
import com.example.retrofitlabsandboxapp.mvi.image.ImageViewModel
import com.example.retrofitlabsandboxapp.mvi.post.PostIntent
import com.example.retrofitlabsandboxapp.mvi.post.PostViewModel
import com.example.retrofitlabsandboxapp.mvi.weather.WeatherViewModel

@Composable
fun Navigation(
    postViewModel: PostViewModel,
    imageViewModel: ImageViewModel,
    weatherViewModel: WeatherViewModel,
    navController: NavHostController

) {
    val postState = postViewModel.state.collectAsStateWithLifecycle()
    val imageState = imageViewModel.state.collectAsStateWithLifecycle()
    val weatherState = weatherViewModel.state.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Screens.Post.route,

        ) {
        composable(
            route = Screens.Post.route,

            ) {


            Post(
                onIntent = { intent -> postViewModel.onIntent(intent) },
                state = postState.value,
                onBack = { navController.popBackStack() },
                onFullScreen = { id ->
                    navController.navigate(
                        Screens.FullScreenPost.postRoute(id)
                    )
                }
            )
        }
        composable(
            route = Screens.FullScreenPost.route,
            arguments = listOf(
                navArgument(
                    name = "postId"
                ) {
                    type = NavType.IntType
                }
            )
        ) {
            val postId = it.arguments?.getInt("postId")

            LaunchedEffect(postId) {
                if (postId != null) {
                    postViewModel.onIntent(PostIntent.FetchPostOnId(postId))
                } else {
                    writeLog("Post id is null", Tags.NAVIGATION)
                }
            }

            FullScreenPost(
                postId = postId,
                onIntent = { intent -> postViewModel.onIntent(intent) },
                state = postState.value,
                onBack = {
                    navController.popBackStack()
                    //postViewModel.onIntent(PostIntent.UpdateErrorMessage(""))
                }
            )
        }
        composable(
            route = Screens.Image.route
        ) {
            Image(
                state = imageState.value,
                onIntent = { imageIntent ->
                    imageViewModel.onIntent(imageIntent)
                }
            )
        }
        composable(
            route = Screens.Weather.route
        ) {
            Weather(
                modifier = Modifier.fillMaxSize(),
                onIntent = {
                    weatherViewModel.onIntent(it)
                },
                state = weatherState.value
            )
        }
        composable(
            route = Screens.LogsScreen.route
        ) {
            LogsScreen(
                onBack = { navController.popBackStack() },
                onIntent = { postViewModel.onIntent(it) },
                state = postState.value
            )
        }

    }
}
