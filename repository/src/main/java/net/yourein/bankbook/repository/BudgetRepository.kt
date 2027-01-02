package net.yourein.bankbook.repository

import kotlinx.coroutines.flow.Flow
import net.yourein.bankbook.database.BudgetDao
import net.yourein.bankbook.model.Budget
import javax.inject.Inject

class BudgetRepository @Inject constructor(
    private val budgetDao: BudgetDao,
) {

    suspend fun insertBudget(budget: Budget) =
        budgetDao.insertBudget(budget)

    suspend fun updateBudget(budget: Budget) =
        budgetDao.updateBudget(budget)

    suspend fun deleteBudget(budget: Budget) =
        budgetDao.deleteBudget(budget)

    fun getBudget(id: Int): Flow<Budget> =
        budgetDao.getBudget(id)

    fun getActiveBudgets(): Flow<List<Budget>> =
        budgetDao.getActiveBudgets()

    fun getAllBudgets(): Flow<List<Budget>> =
        budgetDao.getAllBudgets()
}