package net.yourein.bankbook.model

import androidx.room3.Embedded
import androidx.room3.Relation

data class BudgetWithConsume(
    @Embedded val budget: Budget,
    @Relation(
        parentColumns = ["id"],
        entityColumns = ["budget_id"]
    )
    val consumes: List<Consume>
)