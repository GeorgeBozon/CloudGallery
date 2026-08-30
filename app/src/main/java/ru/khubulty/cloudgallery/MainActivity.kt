package ru.khubulty.cloudgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import dagger.hilt.android.AndroidEntryPoint
import ru.khubulty.authApi.LoginDestination
import ru.khubulty.cloudgallery.ui.theme.CloudGalleryTheme
import ru.khubulty.mainApi.MainDestination
import ru.khubulty.navigationApi.EntryProviderInstaller
import ru.khubulty.navigationApi.LoginEntries
import ru.khubulty.navigationApi.MainEntries
import ru.khubulty.navigationApi.Navigator
import ru.khubulty.navigationImpl.LoginNavigationState
import ru.khubulty.navigationImpl.MainNavigationState
import ru.khubulty.navigationImpl.NavigatorFactory
import ru.khubulty.navigationImpl.rememberLoginNavigationState
import ru.khubulty.navigationImpl.rememberMainNavigationState
import ru.khubulty.networkApi.data.AuthApi
import ru.khubulty.networkApi.domain.SessionState
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var navigatorFactory: NavigatorFactory

    @Inject
    @LoginEntries
    lateinit var loginEntryBuilders: Set<@JvmSuppressWildcards EntryProviderInstaller>

    @Inject
    @MainEntries
    lateinit var mainEntriesBuilder: Set<@JvmSuppressWildcards EntryProviderInstaller>

    @Inject
    lateinit var authApi: AuthApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CloudGalleryTheme {
                NavContent(
                    authApi = authApi,
                    navigatorFactory = navigatorFactory,
                    loginEntryBuilders = loginEntryBuilders,
                    mainEntryBuilders = mainEntriesBuilder
                )
            }
        }
    }
}

@Composable
private fun NavContent(
    authApi: AuthApi,
    navigatorFactory: NavigatorFactory,
    loginEntryBuilders: Set<EntryProviderInstaller>,
    mainEntryBuilders: Set<EntryProviderInstaller>,
) {

    val sessionState by
    authApi.getSessionProvider().collectAsStateWithLifecycle(SessionState.Loading)

    val mainNavigationState = rememberMainNavigationState(
        startRoute = MainDestination.Gallery, topLevelRoutes = setOf(
            MainDestination.Gallery, MainDestination.Profile, MainDestination.Settings
        )
    )

    val loginNavigationState = rememberLoginNavigationState(startRoute = LoginDestination.Welcome)

    val isLoggedInState by rememberUpdatedState(
        newValue = sessionState is SessionState.Authenticated
    )

    val navigator = rememberNavigator(
        factory = navigatorFactory,
        isLogin = { isLoggedInState },
        mainNavigationState = mainNavigationState,
        loginNavigationState = loginNavigationState
    )

    val loginEntryProvider =
        entryProvider { loginEntryBuilders.forEach { builder -> builder(this, navigator) } }
    val mainEntryProvider =
        entryProvider { mainEntryBuilders.forEach { builder -> builder(this, navigator) } }


    when (sessionState) {
        SessionState.NotAuthenticated -> {
            NavDisplay(
                modifier = Modifier.fillMaxSize(),
                entries = loginNavigationState.toDecoratedEntries(entryProvider = loginEntryProvider),
                onBack = navigator::goBack
            )
        }

        SessionState.Authenticated -> {
            NavDisplay(
                modifier = Modifier.fillMaxSize(),
                entries = mainNavigationState.toDecoratedEntries(entryProvider = mainEntryProvider),
                onBack = navigator::goBack
            )
        }

        else -> Unit

    }
}

@Composable
private fun rememberNavigator(
    factory: NavigatorFactory,
    isLogin: () -> Boolean,
    mainNavigationState: MainNavigationState,
    loginNavigationState: LoginNavigationState
): Navigator {

    return remember {
        factory.create(
            navigationState = mainNavigationState,
            loginNavigationState = loginNavigationState,
            isLogIn = isLogin,
            isLoginDestination = { navKey -> navKey is LoginDestination },
            isMainDestination = { navKey -> navKey is MainDestination })
    }
}
