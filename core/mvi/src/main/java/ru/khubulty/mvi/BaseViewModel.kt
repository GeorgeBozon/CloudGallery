package ru.khubulty.mvi

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

abstract class BaseViewModel<S : UiState, E : UiEffect, I : UiIntent, R : UiRoute>(initialState: S) :
    ViewModel() {
    protected val _effects =
        MutableSharedFlow<E>(onBufferOverflow = BufferOverflow.DROP_OLDEST, extraBufferCapacity = 1)
    val effects: SharedFlow<E> = _effects

    protected val _state = MutableStateFlow(initialState)
    val state: StateFlow<S> = _state

    protected val _route =
        MutableSharedFlow<R>(extraBufferCapacity = 1, onBufferOverflow = BufferOverflow.DROP_LATEST)
    val route: SharedFlow<R> = _route

    abstract fun handleIntent(intent: I)

    protected inline fun updateState(block: (S) -> S) {
        _state.update { state ->
            block(state)
        }
    }

    protected fun onRoute(route: R) {
        _route.tryEmit(route)
    }

    protected fun postEffect(effect: E) {
        _effects.tryEmit(effect)
    }
}