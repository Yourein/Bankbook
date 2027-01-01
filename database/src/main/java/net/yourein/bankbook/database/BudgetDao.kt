package net.yourein.bankbook.database

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow
import net.yourein.bankbook.model.Budget

@Dao
interface BudgetDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertBudget(budget: Budget)

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun updateBudget(budget: Budget)

    @Transaction
    @Delete
    suspend fun deleteBudget(budget: Budget)

    @Query("SELECT * from Budget WHERE id = :id")
    suspend fun getBudget(id: Int): Flow<Budget>

    @Query("SELECT * from Budget WHERE completed = true")
    suspend fun getActiveBudgets(): Flow<List<Budget>>

    @Query("SELECT * from Budget")
    suspend fun getAllBudgets(): Flow<List<Budget>>
}