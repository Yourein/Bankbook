package net.yourein.bankbook.screen.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
internal fun HomeScreen(
    homeViewModel: HomeViewModel,
) {
    HomeScreen(
        instanceId = "$homeViewModel"
    )
}

@Composable
private fun HomeScreen(
    instanceId: String,
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Dependency Injection works!\nInstance is $instanceId",
            modifier = Modifier.align(Alignment.Center)
        )
    }
}