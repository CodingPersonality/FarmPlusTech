package com.patel.farmplustech.core.ui

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Global SnackbarHostState so that any child composable can show a snackbar
 * without needing to pass the SnackbarHostState down through every screen.
 */
val LocalSnackbarHostState = staticCompositionLocalOf<SnackbarHostState> {
    error("No SnackbarHostState provided")
}

/**
 * Global WindowSizeClass so that any composable can detect screen size constraints.
 */
val LocalWindowSizeClass = staticCompositionLocalOf<WindowSizeClass> {
    error("No WindowSizeClass provided")
}

/**
 * Global Network Status to show offline banners dynamically anywhere in the UI.
 */
val LocalIsNetworkAvailable = staticCompositionLocalOf<Boolean> {
    true // Default optimistic
}
