// File: app/src/main/java/com/patel/farmplustech/presentation/navigation/Screen.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen {

    @Serializable
    data object Home : Screen

    @Serializable
    data object Settings : Screen
}
