package com.example.retrofitlabsandboxapp.RetrofidFolder

sealed interface NetworkResult<out T> {
    object IsLoading : NetworkResult<Nothing>
    data class IsSuccess<T>(val data: T) : NetworkResult<T>
    data class IsError(val message: String) : NetworkResult<Nothing>
    object BeforeRequests : NetworkResult<Nothing>
    object Empty : NetworkResult<Nothing>
}
