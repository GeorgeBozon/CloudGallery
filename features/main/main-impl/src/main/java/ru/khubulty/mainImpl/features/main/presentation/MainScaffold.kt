package ru.khubulty.mainImpl.features.main

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.khubulty.mainApi.MainDestination
import ru.khubulty.mainImpl.features.main.presentation.MainNavigationItem

@Composable
internal fun MainScaffold(
    snackbarHost: @Composable () -> Unit,
    topBar: @Composable () -> Unit,
    selectedDestination: MainDestination,
    onDestinationSelect: (MainDestination) -> Unit,
    content: @Composable (Modifier) -> Unit
) {
    Scaffold(
        snackbarHost = snackbarHost,
        topBar = topBar,
        bottomBar = {
            MainNavigationBar(
                onDestinationSelect = onDestinationSelect,
                selectedDestination = selectedDestination,
                navItems = listOf()
            )
        }) { paddings ->
        content(Modifier.padding(paddings))
    }
}

@Composable
private fun MainNavigationBar(
    onDestinationSelect: (MainDestination) -> Unit = {},
    selectedDestination: MainDestination = MainDestination.Gallery,
    navItems: List<MainNavigationItem>
) { 
    NavigationBar(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 2.dp, color = Color.Black, shape = MaterialTheme.shapes.medium),
        containerColor = Color.White
    ) {
        navItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(painter = painterResource(item.iconRes), contentDescription = null) },
                onClick = { onDestinationSelect(item.destination) },
                selected = selectedDestination == item.destination,
                label = { Text(text = stringResource(item.labelRes)) }
            )
        }
    }
}