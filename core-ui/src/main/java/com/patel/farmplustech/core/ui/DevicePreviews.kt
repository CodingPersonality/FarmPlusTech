package com.patel.farmplustech.core.ui

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

/**
 * Multi-preview annotation that represents light and dark themes. Add this annotation to a
 * composable to render both themes.
 */
@Preview(
    name = "Light Mode",
    group = "Themes",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Preview(
    name = "Dark Mode",
    group = "Themes",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
annotation class ThemePreviews

/**
 * Multi-preview annotation that represents various device sizes.
 */
@Preview(name = "Phone", group = "Devices", device = "spec:width=411dp,height=891dp")
@Preview(name = "Foldable", group = "Devices", device = "spec:width=673dp,height=841dp")
@Preview(name = "Tablet", group = "Devices", device = "spec:width=1280dp,height=800dp,dpi=240")
annotation class DevicePreviews

/**
 * Multi-preview annotation that combines Theme and Device sizes for comprehensive testing.
 * Use sparingly as it generates 6 previews per composable.
 */
@ThemePreviews
@DevicePreviews
annotation class CompletePreviews
