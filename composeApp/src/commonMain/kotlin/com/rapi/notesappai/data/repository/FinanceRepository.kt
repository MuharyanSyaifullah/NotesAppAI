package com.rapi.notesappai.data.repository

import com.rapi.notesappai.data.model.Expense
import com.rapi.notesappai.data.model.FinanceSummary

interface FinanceRepository {
    fun calculateSummary(expenses: List<Expense>): FinanceSummary
    suspend fun analyzeExpenses(expenses: List<Expense>): Result<String>
}
