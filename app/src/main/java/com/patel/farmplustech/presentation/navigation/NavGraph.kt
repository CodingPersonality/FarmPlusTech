// File: app/src/main/java/com/patel/farmplustech/presentation/navigation/NavGraph.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.patel.farmplustech.presentation.home.HomeScreen
import com.patel.farmplustech.presentation.settings.SettingsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home,
        modifier = modifier
    ) {
        composable<Screen.Home> {
            HomeScreen(
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings)
                }
            )
        }

        composable<Screen.Settings> {
            SettingsScreen(
                onNavigateUp = {
                    navController.navigateUp()
                }
            )
        }

    }
}
