package net.yourein.bankbook.model

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class Consume(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val amount: Long,
    val memo: String,
    @ColumnInfo(name = "registered_at") val registeredAt: Long,
)