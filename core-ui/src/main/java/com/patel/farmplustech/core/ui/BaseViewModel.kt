package com.patel.farmplustech.core.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.patel.farmplustech.core.util.UiEvent
import com.patel.farmplustech.core.util.UiText
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import timber.log.Timber

/**
 * Standardized BaseViewModel for the entire application.
 * Handles generic coroutine crashes, MVI State management, and provides an event channel.
 */
abstract class BaseViewModel<State>(initialState: State) : ViewModel() {

    private val _uiState = MutableStateFlow(initialState)
    val uiState: StateFlow<State> = _uiState.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    private val exceptionHandler = CoroutineExceptionHandler { _, exception ->
        Timber.e(exception, "Unhandled Coroutine Exception in ViewModel")
        viewModelScope.launch {
            _uiEvent.send(
                UiEvent.ShowSnackbar(
                    message = UiText.DynamicString(exception.message ?: "An unexpected error occurred")
                )
            )
        }
    }

    protected fun updateState(reducer: State.() -> State) {
        _uiState.value = _uiState.value.reducer()
    }

    /**
     * Use this instead of viewModelScope.launch to automatically catch unhandled exceptions
     * and route them to the UiEvent channel.
     */
    protected fun launchSafe(block: suspend CoroutineScope.() -> Unit) {
        viewModelScope.launch(exceptionHandler) {
            block()
        }
    }

    /**
     * Helper to send events to the UI safely.
     */
    protected fun sendEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}
