package com.patel.farmplustech.core.util

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

/**
 * A sealed class representing text that can either be a dynamic string or a localized string resource.
 * This prevents ViewModels from needing Android Context to resolve strings.
 */
@Suppress("SpreadOperator")
sealed class UiText {
    data class DynamicString(val value: String) : UiText()
    class StringResource(@StringRes val id: Int, vararg val args: Any) : UiText()

    /**
     * Resolves the string using a Context (useful in traditional Views or Services).
     */
    fun asString(context: Context): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> context.getString(id, *args)
        }
    }

    /**
     * Resolves the string in a Composable function.
     */
    @Composable
    fun asString(): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> stringResource(id, *args)
        }
    }
}
