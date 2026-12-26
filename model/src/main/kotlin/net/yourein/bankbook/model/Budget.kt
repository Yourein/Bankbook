package net.yourein.bankbook.model

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class Budget (
    @PrimaryKey(autoGenerate = true) val id: Int,
    val name: String,
    val amount: Long,
    val completed: Boolean,
    @ColumnInfo(name = "expire_at") val expireAt: Long,
)