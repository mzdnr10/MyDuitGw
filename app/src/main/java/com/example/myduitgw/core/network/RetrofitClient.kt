package com.example.myduitgw.core.network

import com.example.myduitgw.data.remote.auth.AuthApi
import com.example.myduitgw.data.remote.home.HomeApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL =
        "https://myduitgue-backend.ethiodeploy.app/api/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val authApi: AuthApi by lazy {
        retrofit.create(AuthApi::class.java)
    }
    val homeApi: HomeApi by lazy {
        retrofit.create(HomeApi::class.java)
    }
}