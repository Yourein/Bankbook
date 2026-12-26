package net.yourein.bankbook.model

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Budget::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("budget_id"),
            onDelete = ForeignKey.CASCADE,
        ),
    ]
)
data class Consume(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val amount: Long,
    val memo: String,
    @ColumnInfo(name = "registered_at") val registeredAt: Long,
    @ColumnInfo(name = "budget_id") val budgetId: Int,
)