package com.patel.farmplustech.core.util

import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.core.content.ContextCompat

/**
 * A utility class to check and request permissions cleanly in Jetpack Compose.
 */
class PermissionHandler(
    private val context: Context,
    private val launcher: ManagedActivityResultLauncher<String, Boolean>
) {
    fun hasPermission(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            permission
        ) == PackageManager.PERMISSION_GRANTED
    }

    fun requestPermission(permission: String) {
        launcher.launch(permission)
    }
}

/**
 * Creates and remembers a PermissionHandler.
 * 
 * @param onResult Callback when the permission request completes. True if granted, false otherwise.
 */
@Composable
fun rememberPermissionHandler(
    onResult: (Boolean) -> Unit
): PermissionHandler {
    val context = androidx.compose.ui.platform.LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = onResult
    )

    return remember(context, launcher) {
        PermissionHandler(context, launcher)
    }
}
