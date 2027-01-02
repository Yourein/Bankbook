package net.yourein.bankbook.screen.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import net.yourein.bankbook.model.Budget
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@Composable
internal fun HomeScreen(
    homeViewModel: HomeViewModel,
) {
    val availableBudgets: List<Budget>
            by homeViewModel.availableBudgets.collectAsStateWithLifecycle(listOf())

    HomeScreen(
        availableBudgets = availableBudgets,
        onAddBudgetClicked = homeViewModel::addBudget,
    )
}

@Composable
private fun HomeScreen(
    availableBudgets: List<Budget>,
    onAddBudgetClicked: (name: String, amount: Long, expireAt: Long) -> Unit,
) {
    LazyColumn(
        contentPadding = PaddingValues(vertical = 8.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            InputFields(
                onAddItemClick = onAddBudgetClicked,
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider()
        }

        if (availableBudgets.isEmpty()) {
            item {
                Text(
                    text = "Empty",
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        } else {
            items(availableBudgets.withIndex().toList()) { (index, budget) ->
                Budget(
                    budget = budget,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )

                if (index != availableBudgets.lastIndex) {
                    Spacer(modifier = Modifier.size(4.dp))
                }
            }
        }
    }
}

@Composable
private fun Budget(
    budget: Budget,
    modifier: Modifier = Modifier,
) {
    Surface(
        tonalElevation = 4.dp,
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
        ) {
            Column {
                Text(
                    text = budget.name,
                )
            }
        }
    }
}

@Composable
private fun InputFields(
    onAddItemClick: (name: String, amount: Long, expireAt: Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    @OptIn(ExperimentalTime::class)
    val nowInMillis = Clock.System.now().toEpochMilliseconds()

    var budgetName: String by remember { mutableStateOf("") }
    var amount: String by remember { mutableStateOf("") }
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = nowInMillis)
    Column(
        modifier = modifier
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        TextField(
            value = budgetName,
            onValueChange = { budgetName = it },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.size(8.dp))
        TextField(
            value = amount,
            onValueChange = { amount = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.size(16.dp))
        DatePicker(
            state = datePickerState,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 16.dp)
        )

        Spacer(modifier = Modifier.size(8.dp))
        Button(
            onClick = {
                onAddItemClick(
                    budgetName,
                    amount.toLong(),
                    datePickerState.selectedDateMillis ?: nowInMillis
                )
            },
            modifier = Modifier
                .padding(end = 8.dp)
                .align(Alignment.End)
        ) {
            Text(text = "追加")
        }
    }
}