package ru.khubulty.navigationImpl

import androidx.navigation3.runtime.NavKey
import ru.khubulty.navigationApi.Navigator

internal class DefaultNavigator(
    private val navigationState: MainNavigationState,
    private val loginNavigationState: LoginNavigationState,
    private val isLogIn: () -> Boolean,
    private val isLoginDestination: (NavKey) -> Boolean,
    private val isMainDestination: (NavKey) -> Boolean,
) : Navigator {

    override fun navigate(destination: NavKey) {
        when {
            isLogIn() && isMainDestination(destination) -> {
                if (destination in navigationState.backStacks.keys) {
                    navigationState.topLevelRoute = destination
                } else {
                    navigationState.backStacks[navigationState.topLevelRoute]?.add(destination)
                }
            }

            !isLogIn() && isLoginDestination(destination) -> {
                loginNavigationState.backStack.add(destination)
            }
        }
    }

    override fun replace(destination: NavKey) {
        if (isLoginDestination(destination) && loginNavigationState.backStack.size > 1) {
            loginNavigationState.backStack.apply {
                removeLastOrNull()
                add(destination)
            }
        }
    }


    override fun goBack() {
        if (isLogIn()) {
            val currentStack = navigationState.backStacks[navigationState.topLevelRoute]
                ?: error("Stack for ${navigationState.topLevelRoute} not found")

            when {
                currentStack.size > 1 -> currentStack.removeLastOrNull()

                navigationState.topLevelRoute != navigationState.startRoute -> navigationState.topLevelRoute =
                    navigationState.startRoute

                else -> Unit
            }
        } else {
            if (loginNavigationState.backStack.size > 1) loginNavigationState.backStack.removeLastOrNull()
        }
    }
}