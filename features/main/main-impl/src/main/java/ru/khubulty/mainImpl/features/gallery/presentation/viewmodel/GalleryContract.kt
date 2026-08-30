package ru.khubulty.mainImpl.features.gallery.presentation.viewmodel

import ru.khubulty.mvi.UiEffect
import ru.khubulty.mvi.UiIntent
import ru.khubulty.mvi.UiRoute
import ru.khubulty.mvi.UiState

internal class GalleryContract {
    data class State(val isLoading: Boolean = false, val photos: List<String> = emptyList()): UiState

    sealed interface Intent: UiIntent

    sealed interface Effect: UiEffect

    sealed interface Route: UiRoute
}