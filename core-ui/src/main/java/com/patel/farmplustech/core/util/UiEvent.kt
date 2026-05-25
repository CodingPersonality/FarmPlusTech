// File: app/src/main/java/com/patel/farmplustech/core/util/UiEvent.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.core.util

sealed interface UiEvent {
    data class ShowSnackbar(val message: UiText) : UiEvent
    data class Navigate(val route: String) : UiEvent
    data object NavigateUp : UiEvent
}
