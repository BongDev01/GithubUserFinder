package com.bongdev.githubuserfinder.data.remote

import com.bongdev.githubuserfinder.data.model.GithubUserDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("users/{username}")
    suspend fun getUser(
        @Path("username") username: String
    ): GithubUserDto
}
