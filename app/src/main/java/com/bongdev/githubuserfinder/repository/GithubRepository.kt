package com.bongdev.githubuserfinder.repository

import com.bongdev.githubuserfinder.data.model.GithubUserDto
import com.bongdev.githubuserfinder.data.remote.ApiService

class GithubRepository(
    private val api: ApiService
) {
    suspend fun getUser(username: String): Result<GithubUserDto> {
        return try {
            val response = api.getUser(username)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
