package com.example.retrofitlabsandboxapp.mvi.image


import com.example.retrofitlabsandboxapp.RetrofidFolder.NetworkResult
import com.example.retrofitlabsandboxapp.RetrofidFolder.image.PixabayImage

data class ImageState(
    val image: PixabayImage? = null,
    val query: String = "",
    val isEmptySearch: Boolean = false,
    val currentPage: Int = 1,
    val resultImage: NetworkResult<List<PixabayImage>> = NetworkResult.BeforeRequests,

)
