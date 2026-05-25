package com.patel.farmplustech.presentation.home

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.patel.farmplustech.presentation.MainActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    // 1. Setup Hilt Rule to inject dependencies automatically
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    // 2. Setup Compose Rule using MainActivity (which hosts the Navigation and HomeScreen)
    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun init() {
        hiltRule.inject()
    }

    @Test
    fun homeScreen_displaysSkeletonReadyText() {
        // Assert
        // Since MainActivity loads HomeScreen as the start destination,
        // we can directly assert that the UI nodes are displayed.
        composeTestRule.onNodeWithText("Skeleton Ready").assertIsDisplayed()
        composeTestRule.onNodeWithText("Build your features on top of this foundation.").assertIsDisplayed()
    }
}
