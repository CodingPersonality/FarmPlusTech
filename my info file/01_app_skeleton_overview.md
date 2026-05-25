# FarmPlusTech App Skeleton Overview

This document provides a comprehensive, end-to-end overview of the "FarmPlusTech" Android application skeleton. It includes all details regarding architecture, package structure, technology stack, configurations, build variants, and security features.

## 1. Project Overview & Architecture
The project is built on modern Android development standards using **Kotlin 2.3.21** and follows a modular, clean architecture-inspired structure. 
- **Minimum SDK:** 26 (Android 8.0)
- **Target / Compile SDK:** 36
- **UI Toolkit:** Jetpack Compose
- **Architecture Pattern:** MVVM (Model-View-ViewModel) with Unidirectional Data Flow (State & Events)
- **Dependency Injection:** Hilt
- **Build System:** Gradle Kotlin DSL (`.kts`) with Version Catalogs (`libs.versions.toml`)

## 2. Technology Stack & Dependencies

### Core UI & Navigation
- **Jetpack Compose:** Declarative UI framework.
- **Compose Navigation:** Navigation graph implementation for Compose screens.
- **Splash Screen API:** Modern splash screen handling.
- **Coil:** Image loading library optimized for Compose.

### Asynchronous Operations & Networking
- **Kotlin Coroutines & Flow:** For asynchronous programming and reactive streams.
- **Retrofit & OkHttp:** For networking and API calls.
- **Chucker:** Network inspector for debugging HTTP requests.
- **Kotlinx Serialization:** For JSON parsing and serialization.

### Local Data & Security
- **Room Database:** SQLite abstraction layer.
- **DataStore:** Type-safe preferences storage (replaces SharedPreferences).
- **SQLCipher:** For database encryption.
- **Biometric API:** For fingerprint/face authentication.
- **Security Crypto:** Encrypted SharedPreferences/DataStore support.

### Dependency Injection & Background Processing
- **Hilt (Dagger):** Dependency injection framework.
- **WorkManager (Hilt Work):** For deferred background tasks.
- **Paging 3:** For paginated data loading.

### Quality, Logging, & Play Core
- **Timber:** Extensible logging tree.
- **Firebase:** Analytics, Crashlytics, Performance Monitoring, Remote Config.
- **Google Play Core:** In-App Updates, In-App Reviews, Play Integrity.
- **Detekt:** Static code analysis.
- **LeakCanary:** Memory leak detection (Debug only).

## 3. Build Configurations & Variants

The app configures 3 environment-based product flavors (using `flavorDimensions += "environment"`).

### Flavors
1. **`dev`**
   - Application ID Suffix: `.dev`
   - Version Name Suffix: `-dev`
   - App Name: "FarmPlusTech Dev"
   - Base URL: `https://api.dev.farmplustech.patel.com/`
2. **`staging`**
   - Application ID Suffix: `.staging`
   - Version Name Suffix: `-staging`
   - App Name: "FarmPlusTech Staging"
   - Base URL: `https://api.staging.farmplustech.patel.com/`
3. **`prod`**
   - Application ID Suffix: None (default `com.patel.farmplustech`)
   - Version Name Suffix: None
   - App Name: "FarmPlusTech"
   - Base URL: `https://api.farmplustech.patel.com/`

### Build Types
- **`debug`:** Includes `.debug` ID suffix, enables debugging, and LeakCanary.
- **`release`:** Enables Proguard (minification) and resource shrinking.

*Total distinct build variants: 6 (devDebug, devRelease, stagingDebug, stagingRelease, prodDebug, prodRelease).*

## 4. Manifest & App Configuration

**Permissions Requested:**
- `android.permission.INTERNET`
- `android.permission.ACCESS_NETWORK_STATE`

**Key Configurations in `AndroidManifest.xml`:**
- `android:allowBackup="true"` with specific `backup_rules` and `data_extraction_rules`.
- `android:networkSecurityConfig="@xml/network_security_config"`
- `android:localeConfig="@xml/locales_config"` (Per-App Language Preferences).
- Initialization Providers configured to manually initialize `TimberInitializer` and `ExceptionHandlerInitializer` using `androidx.startup`. WorkManager's default initializer is disabled to allow Hilt injection.

---

## 5. Directory & Package Structure

The source code resides under `d:\CODING\FarmPlusTech\app\src\main\java\com\patel\farmplustech\`. 

### `FarmPlusTechApplication.kt`
- The custom `Application` class, annotated with `@HiltAndroidApp` to bootstrap dependency injection.

### 📁 `core` (Core Module & Utilities)
This package holds reusable, domain-agnostic components, utilities, and infrastructure logic.

- **`analytics/`**: Abstractions for event logging and feature flags.
  - `AnalyticsLogger.kt`, `TimberAnalyticsLogger.kt`
  - `FeatureFlagManager.kt`, `DefaultFeatureFlagManager.kt`, `FirebaseFeatureFlagManager.kt`
- **`base/`**: Base classes.
  - `BaseViewModel.kt`
- **`connectivity/`**: Network state observation.
  - `NetworkConnectivityObserver.kt`
- **`datastore/`**: Secure and persistent token/preferences management.
  - `TokenManager.kt`
- **`domain/`**: Generic domain models.
  - `AppResult.kt` (Wrapper for Success/Error states)
- **`localization/`**:
  - `LocaleManager.kt`
- **`navigation/`**:
  - `GlobalNavigator.kt` (Manages cross-cutting navigation events)
- **`network/`**: Networking setup and interceptors.
  - `AuthInterceptor.kt` (Injects auth headers)
  - `TokenAuthenticator.kt` (Handles token refresh on 401 Unauthorized)
  - `NetworkMonitor.kt`
  - `Qualifiers.kt` (Hilt qualifiers for distinct Retrofit instances)
- **`paging/`**: Base classes for list pagination.
  - `BasePagingSource.kt`, `BaseRemoteMediator.kt`
- **`play/`**: Google Play integrations.
  - `AppReviewManager.kt`, `DefaultAppReviewManager.kt`
  - `AppUpdateManager.kt`, `DefaultAppUpdateManager.kt`
- **`security/`**:
  - `BiometricHelper.kt` (Handles biometric prompts)
  - `SecurityAnalyzer.kt` (Analyzes device security posture)
- **`startup/`**: App Initialization via App Startup API.
  - `TimberInitializer.kt`
  - `ExceptionHandlerInitializer.kt`
- **`sync/`**:
  - `BaseSyncWorker.kt` (WorkManager base class)
- **`ui/`**: Core Compose UI components and architecture.
  - `BaseScreenState.kt`, `BaseViewModel.kt`
  - `CompositionLocals.kt` (Provides global dependencies to Compose)
  - `DevicePreviews.kt` (Multi-device @Preview annotations)
- **`util/`**: Various extension functions and helpers.
  - `Constants.kt`, `AppResult.kt`, `UiEvent.kt`, `UiText.kt` (String abstraction)
  - `DispatcherProvider.kt` (Coroutines dispatcher injection)
  - `FirebaseUtils.kt` (Safe Firebase initialization check)
  - `FlowExtensions.kt`, `ObserveAsEvents.kt` (Compose Flow collectors)
  - `GlobalExceptionHandler.kt`, `CrashReportingTree.kt`
  - `NetworkBoundResource.kt` (Offline-first data caching strategy)
  - `PermissionHandler.kt`, `SafeApiCall.kt` (API error handling wrapper)

### 📁 `data` (Data Layer)
Manages remote APIs and local storage.

- **`local/`**: Room Database and local preferences.
  - `AppDatabase.kt` (Room database definition)
  - `UserPreferences.kt`
  - `dao/AppConfigDao.kt`
  - `entity/AppConfigEntity.kt`
- **`remote/`**:
  - `ApiService.kt` (Retrofit interface for HTTP endpoints)

### 📁 `di` (Dependency Injection Modules)
Hilt modules that provide instances of dependencies across the app.

- `AnalyticsModule.kt`: Provides loggers and feature flag managers.
- `AppModule.kt`: App-wide singletons (Dispatchers, utilities).
- `DatabaseModule.kt`: Provides Room database, DAOs, and DataStore.
- `NavigationModule.kt`: Provides Navigator instances.
- `NetworkModule.kt`: Provides OkHttp, Retrofit, Interceptors, and ApiService.
- `PlayCoreModule.kt`: Provides App Update and Review managers.
- `RepositoryModule.kt`: Binds Repository interfaces to their implementations.

### 📁 `presentation` (UI Layer)
Contains Jetpack Compose UI code, ViewModels, and State objects.

- **`MainActivity.kt`**: Single Activity entry point, hosts the Compose Navigation Graph and Splash Screen.
- **`home/`**:
  - `HomeScreen.kt` (UI for Home)
  - `HomeUiState.kt` (State data class)
  - `HomeViewModel.kt` (Handles business logic for Home)
- **`navigation/`**:
  - `NavGraph.kt` (Defines Compose navigation routes and graph)
  - `Screen.kt` (Sealed class defining screen routes/destinations)
- **`settings/`**:
  - `SettingsScreen.kt`
- **`theme/`**: Design System implementation.
  - `Color.kt`, `Shape.kt`, `Spacing.kt`, `Typography.kt`
  - `Theme.kt` (Material 3 dynamic and static theming)

---

## 6. Security & Stability Implementations
- **Secrets Management:** Secrets Gradle Plugin is used (`secrets.properties` and `local.properties`) to keep API keys out of source control.
- **SQLCipher:** Pre-configured for encrypted Room Databases.
- **Biometrics:** Boilerplate provided for secure user authentication.
- **Exception Handling:** Global exception handler and `CrashReportingTree` for routing uncaught errors to Firebase Crashlytics.
- **Network Bound Resource:** Ensures offline capabilities and sync strategies.

## 7. Gradle Setup and Files
- `settings.gradle.kts`: Configures plugin and dependency resolution repositories (Maven Central, Google).
- `build.gradle.kts` (Project): Declares plugin aliases from the Version Catalog.
- `app/build.gradle.kts`: The main build file applying all plugins, variants, dependencies, and Detekt configs.
- `gradle/libs.versions.toml`: Centralized version catalog maintaining all library versions, groups, and plugin definitions.

## Summary
The FarmPlusTech skeleton represents a production-ready, scalable, and highly opinionated Android foundation. It abstracts away common complexities (like network error handling, pagination, background sync, security, and the MVI/MVVM pattern) to allow rapid feature development.
