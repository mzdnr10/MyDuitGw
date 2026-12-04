package com.example.myduitgw.ui.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myduitgw.data.local.SessionManager
import com.example.myduitgw.data.remote.home.HomeResponse
import com.example.myduitgw.data.remote.home.WeeklyExpenseResponse
import com.example.myduitgw.data.remote.repository.HomeRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = false,
    val home: HomeResponse? = null,
    val weeklyExpense: WeeklyExpenseResponse? = null,
    val message: String? = null,
    val isError: Boolean = false,
    val userName: String = "",
    val isLoggedOut: Boolean = false
)

class HomeViewModel(context: Context) : ViewModel() {

    private val sessionManager = SessionManager(context.applicationContext)

    private val homeApi = com.example.myduitgw.core.network.RetrofitClient.homeApi
    private val homeRepository = HomeRepository(homeApi)

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    fun getHomeData() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    message = null,
                    isError = false
                )
            }

            try {
                val token = sessionManager.getToken()
                    ?: throw Exception("Sesi login tidak ditemukan")

                val (home, weeklyExpense) = coroutineScope {
                    val homeRequest = async {
                        homeRepository.getHome(token)
                    }

                    val weeklyRequest = async {
                        homeRepository.getWeeklyExpense(token)
                    }

                    homeRequest.await() to weeklyRequest.await()
                }

                _uiState.update {
                    it.copy(
                        home = home,
                        weeklyExpense = weeklyExpense,
                        isLoading = false
                    )
                }

            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        message = exception.message,
                        isError = true,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun getUserName() {
        viewModelScope.launch {
            val name = sessionManager.getName()
            _uiState.update {
                it.copy(userName = name.orEmpty())
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            sessionManager.clearSession()

            _uiState.update {
                it.copy(
                    isLoading = false,
                    isLoggedOut = true,
                    message = null,
                    isError = false
                )
            }
        }
    }

    fun resetLogoutState() {
        _uiState.update {
            it.copy(isLoggedOut = false)
        }
    }
}