package com.example.bankapp.di

import com.example.bankapp.data.api.UserApiService
import com.example.bankapp.data.repository.UserRepositoryImpl
import com.example.bankapp.domain.repository.UserRepository
import com.example.bankapp.domain.usecase.AuthenticateUserUseCase
import com.example.bankapp.domain.usecase.GetCustomerProfileUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ServiceLocator {

    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val userApiService: UserApiService by lazy {
        retrofit.create(UserApiService::class.java)
    }

    val userRepository: UserRepository by lazy {
        UserRepositoryImpl(userApiService)
    }

    val getCustomerProfileUseCase: GetCustomerProfileUseCase by lazy {
        GetCustomerProfileUseCase(userRepository)
    }

    val authenticateUserUseCase: AuthenticateUserUseCase by lazy {
        AuthenticateUserUseCase(userRepository)
    }
}
