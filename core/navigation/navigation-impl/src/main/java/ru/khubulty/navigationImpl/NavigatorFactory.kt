package ru.khubulty.navigationImpl

import androidx.navigation3.runtime.NavKey
import ru.khubulty.navigationApi.Navigator
import javax.inject.Inject

class NavigatorFactory @Inject constructor() {
    fun create(
        navigationState: MainNavigationState,
        loginNavigationState: LoginNavigationState,
        isLogIn: () -> Boolean,
        isLoginDestination: (NavKey) -> Boolean,
        isMainDestination: (NavKey) -> Boolean,
    ): Navigator = DefaultNavigator(
        navigationState,
        loginNavigationState,
        isLogIn,
        isLoginDestination,
        isMainDestination,
    )
}