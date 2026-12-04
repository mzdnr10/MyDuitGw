package com.example.myduitgw.data.remote.home

import retrofit2.Response
import retrofit2.http.Header
import retrofit2.http.POST

interface HomeApi {

    @POST("home")
    suspend fun getHome(
        @Header("Authorization") token: String
    ): Response<HomeResponse>

    @POST("home/weekly_expense")
    suspend fun getWeeklyExpense(
        @Header("Authorization") token: String
    ): Response<WeeklyExpenseResponse>
}