package net.yourein.bankbook.repository.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import net.yourein.bankbook.repository.BudgetRepository

@Module
@InstallIn(ViewModelComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindBudgetRepository(
        budgetRepository: BudgetRepository,
    ): BudgetRepository
}