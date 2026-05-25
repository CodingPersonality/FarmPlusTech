package com.patel.farmplustech.core.navigation

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * A sealed class representing all possible global navigation events.
 * Extend this with your own sealed classes or data objects for your screens.
 */
sealed interface NavigationEvent {
    data class NavigateTo(val route: Any) : NavigationEvent
    data object NavigateUp : NavigationEvent
}

/**
 * An interface to trigger navigation events from anywhere in the app (e.g., ViewModels, Workers).
 */
interface GlobalNavigator {
    val navigationEvents: SharedFlow<NavigationEvent>
    suspend fun navigateTo(route: Any)
    suspend fun navigateUp()
}

/**
 * Default implementation of [GlobalNavigator] using a SharedFlow.
 */
@Singleton
class DefaultGlobalNavigator @Inject constructor() : GlobalNavigator {

    private val _navigationEvents = MutableSharedFlow<NavigationEvent>()
    override val navigationEvents: SharedFlow<NavigationEvent> = _navigationEvents.asSharedFlow()

    override suspend fun navigateTo(route: Any) {
        _navigationEvents.emit(NavigationEvent.NavigateTo(route))
    }

    override suspend fun navigateUp() {
        _navigationEvents.emit(NavigationEvent.NavigateUp)
    }
}
