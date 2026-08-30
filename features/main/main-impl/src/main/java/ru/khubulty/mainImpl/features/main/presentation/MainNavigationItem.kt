package ru.khubulty.mainImpl.features.main.presentation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import ru.khubulty.mainApi.MainDestination

@Immutable
internal data class MainNavigationItem(
    val destination: MainDestination,
    @param:DrawableRes val iconRes: Int,
    @param:StringRes val labelRes: Int
)

internal val mainNavigationItems = listOf(
    MainNavigationItem(destination = MainDestination.Gallery, iconRes = 0, labelRes = 0),
    MainNavigationItem(destination = MainDestination.Gallery, iconRes = 0, labelRes = 0),
    MainNavigationItem(destination = MainDestination.Gallery, iconRes = 0, labelRes = 0),
)
