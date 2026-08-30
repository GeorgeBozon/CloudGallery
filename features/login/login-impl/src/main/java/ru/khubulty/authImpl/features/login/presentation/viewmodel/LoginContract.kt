package ru.khubulty.authImpl.features.login.presentation.viewmodel

import ru.khubulty.mvi.UiEffect
import ru.khubulty.mvi.UiIntent
import ru.khubulty.mvi.UiRoute
import ru.khubulty.mvi.UiState

class LoginContract {
    data class State(
        val isLoading: Boolean = false,
        val email: String = "",
        val emailError: Int? = null,
        val password: String = "",
        val passwordError: Int? = null,
    ) : UiState

    sealed interface Intent : UiIntent {
        data object LogIn: Intent

        data object OnBackClick : Intent

        data object OnSignUpClick : Intent

        data class OnPassInputChange(val input: String) : Intent

        data class OnEmailInputChange(val input: String) : Intent
    }

    sealed interface Effect : UiEffect {
        data class ShowSnackBar(val message: String) : Effect
    }

    sealed interface Route : UiRoute {
        data object OnBack : Route

        data object SignUp : Route
    }
}