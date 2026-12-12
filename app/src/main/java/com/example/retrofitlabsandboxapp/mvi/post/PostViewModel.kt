package com.example.retrofitlabsandboxapp.mvi.post

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitlabsandboxapp.Logs.Tags
import com.example.retrofitlabsandboxapp.Logs.writeLog
import com.example.retrofitlabsandboxapp.RetrofidFolder.NetworkResult
import com.example.retrofitlabsandboxapp.RetrofidFolder.RetrofitInstance
import com.example.retrofitlabsandboxapp.RetrofidFolder.post.PostObject
import com.example.retrofitlabsandboxapp.RetrofidFolder.post.PostWithSendingStatus
import com.example.retrofitlabsandboxapp.RetrofidFolder.post.SyncStatus
import com.example.retrofitlabsandboxapp.mvi.post.PostIntent.AddLog
import com.example.retrofitlabsandboxapp.mvi.post.PostIntent.CreateUserPost
import com.example.retrofitlabsandboxapp.mvi.post.PostIntent.FetchFilteredPosts

import com.example.retrofitlabsandboxapp.mvi.post.PostIntent.UpdateFilterType

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    private var filteredPostsJob: Job? = null
    private var openPostJob: Job? = null
    private val _state = MutableStateFlow(PostState())
    val state = _state.asStateFlow()

    var countId: Int = 0


    private fun updateSendingState(
        post: PostWithSendingStatus,
        status: SyncStatus
    ) {
        _state.update { state ->
            state.copy(
                userPosts = state.userPosts.map { statePost ->
                    if (statePost.post.id == post.post.id)
                        statePost.copy(
                            syncStatus = status
                        )
                    else statePost
                }
            )
        }
    }
    private fun sendPost(userPost: PostWithSendingStatus) {

        viewModelScope.launch {
            delay(1500L) // Специальная задержка, чтобы было видно статус SENDING
            try {
                val response = RetrofitInstance.postApi.createPost(userPost.post)
                if (response.isSuccessful) {
                    updateSendingState(userPost, SyncStatus.SYNCED)
                    writeLog(
                        "was successful created post: ${response.body().toString()}." +
                                "Code: ${response.code()}", Tags.POST_VIEWMODEL
                    )
                } else {
                    updateSendingState(userPost, SyncStatus.FAILED)
                    writeLog("response isn't successful", Tags.POST_VIEWMODEL)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                updateSendingState(userPost, SyncStatus.FAILED)
                writeLog(e.message.toString(), Tags.POST_VIEWMODEL)

            }


        }
    }
    fun onIntent(intent: PostIntent) {
        when (intent) {

            is FetchFilteredPosts -> {
                if (filteredPostsJob != null) {
                    filteredPostsJob?.cancel()
                }


                filteredPostsJob = viewModelScope.launch {

                    _state.update {
                        it.copy(postResult = NetworkResult.IsLoading)

                    }

                    val query: Int? = intent.query
                    try {
                        val response = RetrofitInstance.postApi.searchPost(query)
                        val body = response.body()

                        if (response.isSuccessful && body != null) {

                            writeLog(
                                "Response is successful", Tags.POST_VIEWMODEL
                            )

                            _state.update {
                                it.copy(
                                    postResult = if (body.isEmpty()) NetworkResult.Empty else NetworkResult.IsSuccess(
                                        body
                                    ),
                                    )
                            }

                        } else {
                            _state.update {
                                it.copy(
                                    postResult = NetworkResult.IsError("ответ не является успешным")
                                )
                            }
                            writeLog(response.code().toString(), Tags.POST_VIEWMODEL)


                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        _state.update {
                            it.copy(
                                postResult = NetworkResult.IsError("Ошибка сети")
                            )
                        }
                        writeLog(e.message.toString(), Tags.POST_VIEWMODEL)


                    } finally {
                        writeLog("Response was finished", Tags.POST_VIEWMODEL)


                    }
                }



            }

            is AddLog -> {
                _state.update {
                    it.copy(
                        logs = it.logs + intent.log
                    )
                }


            }

            is CreateUserPost -> {
                val userPost = PostWithSendingStatus(
                    PostObject(
                        body = _state.value.userBody,
                        id = --countId,
                        title = _state.value.userTitle,
                        userId = _state.value.userId.toInt()
                    ),
                    syncStatus = SyncStatus.SENDING
                )
                _state.update {
                    it.copy(
                        userPosts = it.userPosts + userPost
                    )
                }
                sendPost(userPost)
            }

            is UpdateFilterType -> {
                _state.update {
                    it.copy(
                        filterType = intent.filterType
                    )
                }
            }



            is PostIntent.FetchPostOnId -> {
                _state.update {
                    it.copy(
                        postResultForOpenedPost = NetworkResult.IsLoading
                    )
                }
                openPostJob?.cancel()

                // Отрицательный id принадлежит локальному посту пользователя.
                if (intent.postId < 0) {
                    _state.update { state ->
                        val post = state.userPosts.find { it.post.id == intent.postId }?.post
                        state.copy(
                            postResultForOpenedPost = if (post != null) {
                                NetworkResult.IsSuccess(post)
                            } else {
                                NetworkResult.IsError("Пост не найден")
                            }
                        )
                    }
                    return
                }
                openPostJob = viewModelScope.launch {
                    delay(1000L) //Специальная задержка для демонстративности
                    try {

                        val response = RetrofitInstance.postApi.openPost(intent.postId)
                        val body = response.body()

                        if (response.isSuccessful && body != null) {


                            _state.update {
                                it.copy(
                                    postResultForOpenedPost = NetworkResult.IsSuccess(body)
                                )
                            }
                        } else {
                            _state.update {
                                it.copy(
                                    postResultForOpenedPost = NetworkResult.IsError("ответ не является успешным")
                                )
                            }
                            writeLog(response.code().toString(), Tags.POST_VIEWMODEL)


                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        _state.update {
                            it.copy(
                                postResultForOpenedPost = NetworkResult.IsError("Ошибка сети")
                            )
                        }
                        writeLog(e.message.toString(), Tags.POST_VIEWMODEL)


                    } finally {
                        writeLog("Response was finished", Tags.POST_VIEWMODEL)
                    }

                }

            }

            is PostIntent.UpdatePostFormFlag -> {
                _state.update {
                    it.copy(postFormIsOpen = intent.postFormIsOpen)
                }
            }

            is PostIntent.UpdateUserBody -> {
                _state.update {
                    it.copy(
                        userBody = intent.userBody
                    )
                }
            }

            is PostIntent.UpdateUserId -> {
                _state.update {
                    it.copy(
                        userId = intent.userId
                    )
                }
            }

            is PostIntent.UpdateUserTitle -> {
                _state.update {
                    it.copy(
                        userTitle = intent.userTitle
                    )
                }
            }

            PostIntent.ClearUserForm -> {
                _state.update {
                    it.copy(
                        userId = "",
                        userBody = "",
                        userTitle = ""
                    )
                }
            }

            is PostIntent.RestartSendingFailedPost -> {
                updateSendingState(intent.post, SyncStatus.SENDING)
                sendPost(intent.post)
            }


        }

    }

}


