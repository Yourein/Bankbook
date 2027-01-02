package net.yourein.bankbook.screen.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import net.yourein.bankbook.model.Budget
import net.yourein.bankbook.repository.BudgetRepository
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val budgetRepository: BudgetRepository,
) : ViewModel() {

    val availableBudgets: Flow<List<Budget>> = budgetRepository.getActiveBudgets()

    fun addBudget(
        name: String,
        amount: Long,
        expireAt: Long,
    ) {
        val newBudget = Budget(
            id = 0,
            name = name,
            amount = amount,
            completed = false,
            expireAt = expireAt,
        )

        viewModelScope.launch {
            try {
                budgetRepository.insertBudget(newBudget)
            } catch (e: Exception) {
                Log.e("HomeViewModel", e.toString())
            }
        }
    }
}