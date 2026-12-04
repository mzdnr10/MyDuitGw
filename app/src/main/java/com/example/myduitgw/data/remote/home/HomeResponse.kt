package com.example.myduitgw.data.remote.home

data class HomeResponse(
    val responseCode: String,
    val responseMessage: String,
    val data: HomeData
)

data class HomeData(
    val user_data: UserData,
    val balance: List<Balance>,
    val recent_transactions: List<RecentTransaction>
)

data class UserData(
    val name: String
)

data class Balance(
    val account_id: Int,
    val account_name: String,
    val income: Long,
    val expense: Long,
    val balance: Long
)

data class RecentTransaction(
    val id: Int,
    val user_id: Int,
    val category_id: Int,
    val amount: String,
    val type: String,
    val description: String?,
    val transaction_date: String,
    val created_at: String,
    val updated_at: String,
    val account_id: Int,
    val transfer_id: Int?,
    val category: TransactionCategory
)

data class TransactionCategory(
    val id: Int,
    val user_id: Int?,
    val name: String,
    val type: String,
    val is_system: Boolean,
    val created_at: String?,
    val updated_at: String?
)

data class WeeklyExpenseResponse(
    val responseCode: String,
    val responseMessage: String,
    val data: WeeklyExpenseData
)

data class WeeklyExpenseData(
    val total_expense: Long,
    val period: ExpensePeriod,
    val daily_expenses: List<DailyExpense>
)

data class ExpensePeriod(
    val start_date: String,
    val end_date: String
)

data class DailyExpense(
    val date: String,
    val day_name: String,
    val expense: Long
)