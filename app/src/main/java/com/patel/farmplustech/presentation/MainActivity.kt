// File: app/src/main/java/com/patel/farmplustech/presentation/MainActivity.kt
// GENERATED SKELETON - DO NOT EDIT
package com.patel.farmplustech.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.getValue
import com.patel.farmplustech.presentation.navigation.NavGraph
import com.patel.farmplustech.presentation.theme.FarmPlusTechTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * The single entry point for the FarmPlusTech application.
 *
 * This Activity is responsible for:
 * 1. Setting up the AndroidX SplashScreen.
 * 2. Initializing global UI state (Network Status, Window Size).
 * 3. Providing global dependencies down the Compose tree via [androidx.compose.runtime.CompositionLocalProvider].
 * 4. Hosting the root [NavGraph].
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val connectivityObserver: com.patel.farmplustech.domain.connectivity.ConnectivityObserver = 
            com.patel.farmplustech.core.connectivity.NetworkConnectivityObserver(applicationContext)
        
        setContent {
            val windowSizeClass = calculateWindowSizeClass(this)
            val networkStatus by connectivityObserver.observe().collectAsStateWithLifecycle(
                initialValue = com.patel.farmplustech.domain.connectivity.NetworkStatus.Available
            )
            val snackbarHostState = androidx.compose.runtime.remember { androidx.compose.material3.SnackbarHostState() }

            androidx.compose.runtime.CompositionLocalProvider(
                com.patel.farmplustech.core.ui.LocalWindowSizeClass provides windowSizeClass,
                com.patel.farmplustech.core.ui.LocalIsNetworkAvailable provides 
                    (networkStatus == com.patel.farmplustech.domain.connectivity.NetworkStatus.Available),
                com.patel.farmplustech.core.ui.LocalSnackbarHostState provides snackbarHostState
            ) {
                FarmPlusTechTheme {
                    Surface(modifier = Modifier.fillMaxSize()) {
                        val navController = rememberNavController()
                        // SnackbarHost can be added here or inside specific screens using the global state
                        androidx.compose.foundation.layout.Box(modifier = Modifier.fillMaxSize()) {
                            NavGraph(navController = navController)
                            
                            androidx.compose.material3.SnackbarHost(
                                hostState = snackbarHostState,
                                modifier = Modifier.align(androidx.compose.ui.Alignment.BottomCenter)
                            )
                        }
                    }
                }
            }
        }
    }
}
