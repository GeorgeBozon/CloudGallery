package ru.khubulty.mainApi

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface MainDestination: NavKey{

    @Serializable
    data object Gallery: MainDestination

    @Serializable
    data object Settings: MainDestination
    @Serializable
    data object Profile: MainDestination
}