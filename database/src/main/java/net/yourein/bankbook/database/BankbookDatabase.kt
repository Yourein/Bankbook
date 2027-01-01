package net.yourein.bankbook.database

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import net.yourein.bankbook.model.Budget
import net.yourein.bankbook.model.Consume

@Database(
    entities = [
        Budget::class,
        Consume::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class BankbookDatabase : RoomDatabase() {

    abstract fun budgetDao(): BudgetDao

    companion object {
        @Volatile
        private var Instance: BankbookDatabase? = null

        fun getDatabase(context: Context): BankbookDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, BankbookDatabase::class.java, "bankbook_database")
                    .fallbackToDestructiveMigration() // TODO: 開発が一段落したら外す
                    .build()
                    .also { Instance = it }
            }
        }
    }
}