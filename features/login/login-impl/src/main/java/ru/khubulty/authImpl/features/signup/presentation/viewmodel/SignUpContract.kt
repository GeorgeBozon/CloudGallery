package ru.khubulty.authImpl.features.signup.presentation.viewmodel

import ru.khubulty.mvi.UiIntent
import ru.khubulty.mvi.UiEffect
import ru.khubulty.mvi.UiRoute
import ru.khubulty.mvi.UiState

internal class SignUpContract {
    data class State(
        val isLoading: Boolean = false,
        val email: String = "",
        val emailError: Int? = null,
        val password: String = "",
        val passwordError: Int? = null,
        val confirmPassword: String = "",
        val confirmPasswordError: Int? = null,
    ) : UiState

    sealed interface Intent : UiIntent {

        data class OnPassInputChange(val input: String) : Intent
        data class OnEmailInputChange(val input: String) : Intent
        data class OnConfPassInputChange(val input: String) : Intent
        data object SignUp : Intent
        data object OnLogInClick : Intent
        data object OnBackClick : Intent
    }

    sealed interface Effect : UiEffect {
        data class ShowSnackBar(val message: String) : Effect
    }

    sealed interface Route : UiRoute {
        data object OnBack : Route
        data object LogIn : Route
    }
}