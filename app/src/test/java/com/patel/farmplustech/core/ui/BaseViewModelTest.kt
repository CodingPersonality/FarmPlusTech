package com.patel.farmplustech.core.ui

import app.cash.turbine.test
import com.patel.farmplustech.core.testing.MainDispatcherExtension
import com.patel.farmplustech.core.util.UiEvent
import com.patel.farmplustech.core.util.UiText
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@OptIn(ExperimentalCoroutinesApi::class)
@ExtendWith(MainDispatcherExtension::class)
class BaseViewModelTest {

    // A concrete implementation for testing the abstract BaseViewModel
    private class TestViewModel : BaseViewModel<String>("initial") {
        fun updateMyState(newValue: String) {
            updateState { newValue }
        }

        fun sendMyEvent(event: UiEvent) {
            sendEvent(event)
        }

        fun triggerSafeLaunchWithException() {
            launchSafe {
                delay(10) // simulate work
                error("Test crash")
            }
        }
    }

    @Test
    fun `updateState updates uiState correctly`() = runTest {
        val viewModel = TestViewModel()
        assertEquals("initial", viewModel.uiState.value)

        viewModel.updateMyState("updated")
        assertEquals("updated", viewModel.uiState.value)
    }

    @Test
    fun `sendEvent emits event to uiEvent channel`() = runTest {
        val viewModel = TestViewModel()
        val event = UiEvent.NavigateUp

        viewModel.uiEvent.test {
            viewModel.sendMyEvent(event)
            assertEquals(event, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `launchSafe catches unhandled exceptions and emits ShowSnackbar event`() = runTest {
        val viewModel = TestViewModel()

        viewModel.uiEvent.test {
            viewModel.triggerSafeLaunchWithException()
            val event = awaitItem()
            
            assertTrue(event is UiEvent.ShowSnackbar)
            val snackbarEvent = event as UiEvent.ShowSnackbar
            val message = snackbarEvent.message as UiText.DynamicString
            assertEquals("Test crash", message.value)
            
            cancelAndIgnoreRemainingEvents()
        }
    }
}
