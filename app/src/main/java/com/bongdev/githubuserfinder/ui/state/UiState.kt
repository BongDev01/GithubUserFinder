package com.bongdev.githubuserfinder.ui.state

import com.bongdev.githubuserfinder.data.model.GithubUserDto

sealed class UiState {
    object Idle : UiState()
    object Loading : UiState()
    data class Success(val user: GithubUserDto) : UiState()
    data class Error(val message: String) : UiState()
}
