package net.yourein.bankbook.database.di

import android.content.Context
import androidx.room3.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import net.yourein.bankbook.database.BankbookDatabase
import net.yourein.bankbook.database.BudgetDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ): BankbookDatabase =
        Room.databaseBuilder(context, BankbookDatabase::class.java, "bankbook_database")
            .fallbackToDestructiveMigration()
            .build()

    @Singleton
    @Provides
    fun provideBudgetDao(db: BankbookDatabase): BudgetDao = db.budgetDao()
}