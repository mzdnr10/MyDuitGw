package com.example.myduitgw.data.remote.repository

import com.example.myduitgw.data.remote.home.HomeApi
import com.example.myduitgw.data.remote.home.HomeResponse
import com.example.myduitgw.data.remote.home.WeeklyExpenseResponse

class HomeRepository(
    private val homeApi: HomeApi
) {
    suspend fun getHome(token: String): HomeResponse {
        val response = homeApi.getHome("Bearer $token")

        if (!response.isSuccessful) {
            throw Exception("Gagal mengambil data home: ${response.code()}")
        }

        return response.body()
            ?: throw Exception("Response home kosong")
    }

    suspend fun getWeeklyExpense(token: String): WeeklyExpenseResponse {
        val response = homeApi.getWeeklyExpense("Bearer $token")

        if (!response.isSuccessful) {
            throw Exception("Gagal mengambil data weekly expense: ${response.code()}")
        }

        return response.body()
            ?: throw Exception("Response weekly expense kosong")
    }
}