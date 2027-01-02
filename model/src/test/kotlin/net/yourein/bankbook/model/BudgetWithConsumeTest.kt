package net.yourein.bankbook.model

import org.junit.Test

@Suppress("TestFunctionName", "NonAsciiCharacters")
class BudgetWithConsumeTest {
    private val budgetWithConsume = BudgetWithConsume(
        budget = Budget(name = "Test", id = 0, amount = 100000, completed = false, expireAt = 0),
        consumes = List(5) { index ->
            Consume(
                id = index + 1,
                amount = 1000L * (index + 1),
                memo = "",
                registeredAt = 0,
                budgetId = 0,
            )
        }
    )

    @Test
    fun consumedが正しくconsume_amountの総和になっている() {
        val expected = 15000L
        val actual = budgetWithConsume.consumed

        assert(expected == actual)
    }

    @Test
    fun remainingが正しくamount引くconsumedになっている() {
        val expected = 100000L - 15000L
        val actual = budgetWithConsume.remaining

        assert(expected == actual)
    }

    @Test
    fun remainingInPercentageが正しく残額を百分率で示している() {
        val expected = 85.0 // (100000 - 15000) * 100 / 100000
        val actual = budgetWithConsume.remainingInPercentage

        assert(expected == actual)
    }
}