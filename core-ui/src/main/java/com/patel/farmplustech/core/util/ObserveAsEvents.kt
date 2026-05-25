// File: app/src/main/java/com/patel/farmplustech/core/util/ObserveAsEvents.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.core.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/**
 * Collects events from a [Flow] in a lifecycle-aware manner, starting collection only
 * when the lifecycle is at least [Lifecycle.State.STARTED].
 *
 * Uses [Dispatchers.Main.immediate] to prevent event loss due to recomposition timing.
 * Critical for one-shot UI events (Snackbars, Navigation) that must not be dropped.
 */
@Suppress("FunctionNaming")
@Composable
fun <T> ObserveAsEvents(
    flow: Flow<T>,
    onEvent: (T) -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(flow, lifecycleOwner.lifecycle) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            withContext(Dispatchers.Main.immediate) {
                flow.collect(onEvent)
            }
        }
    }
}

