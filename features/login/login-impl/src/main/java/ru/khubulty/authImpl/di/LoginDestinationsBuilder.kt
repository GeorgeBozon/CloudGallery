package ru.khubulty.authImpl.di

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import ru.khubulty.authApi.LoginDestination
import ru.khubulty.authImpl.features.login.presentation.LogInScreen
import ru.khubulty.authImpl.features.login.presentation.viewmodel.LoginContract
import ru.khubulty.authImpl.features.signup.presentation.SignUpScreen
import ru.khubulty.authImpl.features.signup.presentation.viewmodel.SignUpContract
import ru.khubulty.authImpl.presentation.compose.WelcomeScreen
import ru.khubulty.navigationApi.Navigator

internal fun EntryProviderScope<NavKey>.loginDestinationsBuilder(navigator: Navigator) {
    entry<LoginDestination.Welcome> {
        WelcomeScreen(
            onSignUp = { navigator.navigate(LoginDestination.SighUp) },
            onLogIn = { navigator.navigate(LoginDestination.LogIn) }
        )
    }

    entry<LoginDestination.SighUp> {
        SignUpScreen { route ->
            when (route) {
                SignUpContract.Route.OnBack -> navigator.goBack()
                SignUpContract.Route.LogIn -> navigator.replace(LoginDestination.LogIn)
            }
        }
    }

    entry<LoginDestination.LogIn> {
        LogInScreen { route ->
            when (route) {
                LoginContract.Route.OnBack -> navigator.goBack()
                LoginContract.Route.SignUp -> navigator.replace(LoginDestination.SighUp)
            }
        }
    }
}