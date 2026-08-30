package ru.khubulty.navigationImpl

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.serialization.NavKeySerializer
import androidx.savedstate.compose.serialization.serializers.MutableStateSerializer

class LoginNavigationState(val backStack: NavBackStack<NavKey>) {

    @Composable
    fun toDecoratedEntries(entryProvider: (NavKey) -> NavEntry<NavKey>): List<NavEntry<NavKey>> {
        return rememberDecoratedNavEntries(
            backStack,
            listOf(rememberViewModelStoreNavEntryDecorator()),
            entryProvider
        )
    }
}

@Composable
fun rememberLoginNavigationState(startRoute: NavKey): LoginNavigationState {
    val startDestination by rememberSerializable(
        startRoute, serializer = MutableStateSerializer(
            NavKeySerializer()
        )
    ) {
        mutableStateOf(startRoute)
    }
    val backStack = rememberNavBackStack(startDestination)

    return remember(startRoute) {
        LoginNavigationState(backStack = backStack)
    }
}