package com.example.bankapp.data.api

import retrofit2.http.GET

interface UserApiService {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
