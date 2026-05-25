# 🚀 ANDROID SKELETON — BLOCK 2: BUILD CONFIG + CORE + THEME + DI

> **TOKEN BUDGET**: You have ~30,000 tokens for this block. Prioritize complete, compilable
> code over verbose comments. KDoc is optional. Inline comments only where logic is non-obvious.

> **REMINDER**: All rules, versions, quality gates, and architecture boundaries from Block 1
> are still in effect. Do NOT repeat them — just follow them.

---

## 📋 BLOCK 2 FILE MANIFEST — 24 FILES

Generate these 24 files in EXACTLY this order. Use the `### FILE:` output format from Block 1.
Do NOT skip any file. Do NOT add files not listed here.

---

### GROUP A — Build & Config (10 files)

```
 1. .gitignore
 2. app/.gitignore
 3. gradle.properties
 4. gradle/wrapper/gradle-wrapper.properties
 5. settings.gradle.kts
 6. build.gradle.kts                          (project-root)
 7. gradle/libs.versions.toml
 8. app/build.gradle.kts
 9. app/proguard-rules.pro
10. .github/workflows/android-build.yml
```

**Specific instructions for Group A:**

- **`gradle/wrapper/gradle-wrapper.properties`**: Use `gradle-8.11.1-bin.zip`
- **`build.gradle.kts` (root)**: plugins block only — `com.android.application`, `org.jetbrains.kotlin.android`, `org.jetbrains.kotlin.plugin.compose`, `kotlin("plugin.serialization")`, `com.google.devtools.ksp`, `com.google.dagger.hilt.android` — ALL with `apply false` and `version.ref` from catalog
- **`gradle/libs.versions.toml`**: COMPLETE version catalog with ALL 20 pinned versions from Block 1, ALL plugins, and ALL library declarations. This is the single source of truth for every dependency. Remember:
  - Compose BOM–managed libraries (ui, ui-graphics, ui-tooling, ui-tooling-preview, material3, ui-test-junit4, ui-test-manifest) have NO `version.ref`
  - Lifecycle libraries MUST have `version.ref = "lifecycle"` (no BOM exists)
  - `okhttp` and `logging-interceptor` both use `version.ref = "okhttp"` (same version: `4.12.0`)
- **`app/build.gradle.kts`**: Full module build file with:
  - `namespace = "com.{{company}}.{{app}}"` (NOT in manifest)
  - `compileSdk = 35`, `minSdk = 26`, `targetSdk = 35`
  - `jvmToolchain(17)`
  - `buildFeatures { compose = true }` — NO `composeOptions { }` block
  - `plugins`: android application, kotlin android, compose, serialization, ksp, hilt
  - `dependencies`: complete list using `libs.*` catalog references
  - Compose BOM `platform()` in BOTH `implementation` and `androidTestImplementation`
- **`app/proguard-rules.pro`**: All 6 ProGuard rules from RULE 3 in Block 1, verbatim
- **`.github/workflows/android-build.yml`**: CI workflow — checkout, JDK 17 setup, Gradle cache, `assembleDebug`, `testDebugUnitTest`. Valid YAML, 2-space indent, zero tabs

---

### GROUP B — Core / Util Layer (6 files)

Package: `com.{{company}}.{{app}}.core`

```
11. app/src/main/java/com/{{company}}/{{app}}/core/util/DispatcherProvider.kt
12. app/src/main/java/com/{{company}}/{{app}}/core/util/AppResult.kt
13. app/src/main/java/com/{{company}}/{{app}}/core/util/SafeApiCall.kt
14. app/src/main/java/com/{{company}}/{{app}}/core/util/Constants.kt
15. app/src/main/java/com/{{company}}/{{app}}/core/util/UiEvent.kt
16. app/src/main/java/com/{{company}}/{{app}}/core/util/ObserveAsEvents.kt
```

**Specific instructions for Group B:**

- **`DispatcherProvider.kt`**: Interface with `main`, `io`, `default`, `unconfined` properties returning `CoroutineDispatcher`. Plus a `DefaultDispatcherProvider` implementation class
- **`AppResult.kt`**: Sealed class with `Success<T>(val data: T)`, `Error(val exception: Throwable, val message: String?)`, and `Loading` — this is the ONLY error-propagation type in the project
- **`SafeApiCall.kt`**: Suspend inline function wrapping Retrofit calls — catches `CancellationException` FIRST and re-throws it, then catches `Exception`, logs with `Timber.e`, wraps in `AppResult.Error`. Takes a `DispatcherProvider` parameter, runs on `dispatchers.io`
- **`Constants.kt`**: Object with `const val BASE_URL = "https://api.example.com/"` — nothing else
- **`UiEvent.kt`**: Sealed interface for one-shot UI events. Include `ShowSnackbar(val message: String)`, `Navigate(val route: String)`, `NavigateUp` as subclasses
- **`ObserveAsEvents.kt`**: `@Composable` function that takes `Flow<T>` + `onEvent: (T) -> Unit`, collects the flow inside `LaunchedEffect` using `LifecycleOwner` and `Lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED)`

---

### GROUP C — Theme / Design System (5 files)

Package: `com.{{company}}.{{app}}.presentation.theme`

```
17. app/src/main/java/com/{{company}}/{{app}}/presentation/theme/Color.kt
18. app/src/main/java/com/{{company}}/{{app}}/presentation/theme/Typography.kt
19. app/src/main/java/com/{{company}}/{{app}}/presentation/theme/Shape.kt
20. app/src/main/java/com/{{company}}/{{app}}/presentation/theme/Spacing.kt
21. app/src/main/java/com/{{company}}/{{app}}/presentation/theme/Theme.kt
```

**Specific instructions for Group C — RULE 1 (FULL EXPANSION) strictly applies:**

- **`Color.kt`**: Define ALL Material 3 color tokens for BOTH light and dark schemes. This means: `primary`, `onPrimary`, `primaryContainer`, `onPrimaryContainer`, `secondary`, `onSecondary`, `secondaryContainer`, `onSecondaryContainer`, `tertiary`, `onTertiary`, `tertiaryContainer`, `onTertiaryContainer`, `error`, `onError`, `errorContainer`, `onErrorContainer`, `background`, `onBackground`, `surface`, `onSurface`, `surfaceVariant`, `onSurfaceVariant`, `outline`, `outlineVariant`, `scrim`, `inverseSurface`, `inverseOnSurface`, `inversePrimary`, `surfaceTint`. Use harmonious, professional colors — not random values
- **`Typography.kt`**: All 15 Material 3 type roles: `displayLarge`, `displayMedium`, `displaySmall`, `headlineLarge`, `headlineMedium`, `headlineSmall`, `titleLarge`, `titleMedium`, `titleSmall`, `bodyLarge`, `bodyMedium`, `bodySmall`, `labelLarge`, `labelMedium`, `labelSmall`. Use a Google Font family (e.g., Inter or Roboto) via `FontFamily.Default` or explicit font declaration
- **`Shape.kt`**: All 6 shape roles: `extraSmall` (4.dp), `small` (8.dp), `medium` (12.dp), `large` (16.dp), `extraLarge` (28.dp), plus `full` (50% / CircleShape)
- **`Spacing.kt`**: `@Immutable data class Spacing(...)` with values: `default` (0.dp), `extraSmall` (4.dp), `small` (8.dp), `medium` (16.dp), `large` (24.dp), `extraLarge` (32.dp), `xxLarge` (48.dp), `xxxLarge` (64.dp). Include `val LocalSpacing = staticCompositionLocalOf { Spacing() }` and a `MaterialTheme.spacing` extension property
- **`Theme.kt`**: `{{AppName}}Theme` composable with `darkTheme: Boolean = isSystemInDarkTheme()`, `dynamicColor: Boolean = true` parameters. Use `dynamicColorScheme()` when available (API 31+), fall back to light/dark color scheme. Provide `LocalSpacing` via `CompositionLocalProvider`. Apply `MaterialTheme(colorScheme, typography, shapes, content)`

---

### GROUP D — DI Modules (3 files)

Package: `com.{{company}}.{{app}}.di`

```
22. app/src/main/java/com/{{company}}/{{app}}/di/AppModule.kt
23. app/src/main/java/com/{{company}}/{{app}}/di/NetworkModule.kt
24. app/src/main/java/com/{{company}}/{{app}}/di/DatabaseModule.kt
```

**Specific instructions for Group D:**

- **`AppModule.kt`**: `@Module` `@InstallIn(SingletonComponent::class)` `object`. Provides:
  - `@Provides @Singleton` `DispatcherProvider` → returns `DefaultDispatcherProvider()`
  - `@Provides @Singleton` `Json` → returns `Json { ignoreUnknownKeys = true; coerceInputValues = true }`
- **`NetworkModule.kt`**: `@Module` `@InstallIn(SingletonComponent::class)` `object`. Provides:
  - `@Provides @Singleton` `OkHttpClient` with `HttpLoggingInterceptor` (level BODY only if `BuildConfig.DEBUG`, else NONE), connect/read/write timeouts of 30 seconds
  - `@Provides @Singleton` `Retrofit` with `BASE_URL`, the OkHttpClient, and `json.asConverterFactory("application/json".toMediaType())`
  - `@Provides @Singleton` `ApiService` via `retrofit.create(ApiService::class.java)`
- **`DatabaseModule.kt`**: `@Module` `@InstallIn(SingletonComponent::class)` `object`. Provides:
  - `@Provides @Singleton` `AppDatabase` via `Room.databaseBuilder(context, AppDatabase::class.java, "{{app}}_database").fallbackToDestructiveMigration().build()`
  - `@Provides` `SampleDao` via `appDatabase.sampleDao()`
  - `@Provides @Singleton` `DataStore<Preferences>` via `context.dataStore` (using `preferencesDataStore` delegate named `"{{app}}_preferences"`)

---

## 🛑 END OF BLOCK 2

After generating all 24 files above, reply with EXACTLY this line:

✅ BLOCK 2 COMPLETE. 24/24 files generated. Ready for Block 3.
