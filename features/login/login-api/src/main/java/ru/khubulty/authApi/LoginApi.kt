package ru.khubulty.authApi

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface LoginDestination: NavKey {
    @Serializable
    object Welcome: LoginDestination

    @Serializable
    object SighUp: LoginDestination

    @Serializable
    object LogIn: LoginDestination
}