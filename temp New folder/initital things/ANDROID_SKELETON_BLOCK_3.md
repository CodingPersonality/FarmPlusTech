# 🚀 ANDROID SKELETON — BLOCK 3: APP + NAVIGATION + DATA + DOMAIN + PRESENTATION

> **TOKEN BUDGET**: You have ~30,000 tokens for this block. Prioritize complete, compilable
> code over verbose comments. KDoc is optional. Inline comments only where logic is non-obvious.

> **REMINDER**: All rules from Block 1 are still in effect. All files from Block 2 have been
> generated. Import statements in this block MUST reference classes from Block 2 files using
> the exact same package paths. Do NOT re-generate any Block 2 file.

---

## 📋 BLOCK 3 FILE MANIFEST — 21 FILES

Generate these 21 files in EXACTLY this order. Use the `### FILE:` output format from Block 1.
Do NOT skip any file. Do NOT add files not listed here.

---

### GROUP E — Android Resources & Manifest (3 files)

```
 1. app/src/main/AndroidManifest.xml
 2. app/src/main/res/values/strings.xml
 3. app/src/main/res/values/themes.xml
```

**Specific instructions for Group E:**

- **`AndroidManifest.xml`**: 
  - NO `package` attribute on `<manifest>` (namespace is in `build.gradle.kts`)
  - `<uses-permission android:name="android.permission.INTERNET"/>`
  - `<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE"/>`
  - `<application>` with `android:name=".{{AppName}}Application"`, `android:theme="@style/Theme.{{AppName}}"`, `android:supportsRtl="true"`, `android:icon` and `android:roundIcon` pointing to `@mipmap/ic_launcher`
  - NO `android:usesCleartextTraffic="true"` — forbidden
  - `<activity android:name=".presentation.MainActivity">` with `android:exported="true"`, `android:theme="@style/Theme.{{AppName}}.Splash"`, intent-filter for MAIN/LAUNCHER
- **`strings.xml`**: All 6 strings from Block 1 infrastructure spec (`app_name`, `error_unknown`, `error_network`, `ok`, `cancel`, `retry`)
- **`themes.xml`**: Two styles:
  - `Theme.{{AppName}}` — parent `Theme.Material3.DayNight.NoActionBar` (empty body, Compose handles theming)
  - `Theme.{{AppName}}.Splash` — parent `Theme.SplashScreen` with `postSplashScreenTheme` set to `Theme.{{AppName}}` and optional `windowSplashScreenBackground` and `windowSplashScreenAnimatedIcon`

---

### GROUP F — Data Layer (7 files)

Package: `com.{{company}}.{{app}}.data`

```
 4. app/src/main/java/com/{{company}}/{{app}}/data/remote/dto/SampleDto.kt
 5. app/src/main/java/com/{{company}}/{{app}}/data/remote/ApiService.kt
 6. app/src/main/java/com/{{company}}/{{app}}/data/local/entity/SampleEntity.kt
 7. app/src/main/java/com/{{company}}/{{app}}/data/local/dao/SampleDao.kt
 8. app/src/main/java/com/{{company}}/{{app}}/data/local/AppDatabase.kt
 9. app/src/main/java/com/{{company}}/{{app}}/data/local/UserPreferences.kt
10. app/src/main/java/com/{{company}}/{{app}}/data/repository/SampleRepositoryImpl.kt
```

**Specific instructions for Group F:**

- **`SampleDto.kt`**: `@Serializable` data class with `id: Int`, `title: String`, `description: String?`. Uses `@SerialName` for JSON field mapping. This is a skeleton DTO — it demonstrates the pattern for all future DTOs
- **`ApiService.kt`**: Retrofit interface with a single sample endpoint: `@GET("sample") suspend fun getSamples(): List<SampleDto>`. This is a skeleton API — it demonstrates the pattern
- **`SampleEntity.kt`**: `@Entity(tableName = "samples")` data class with `@PrimaryKey val id: Int`, `val title: String`, `val description: String?`. Include a `fun toSampleModel(): SampleModel` mapper function
- **`SampleDao.kt`**: `@Dao` interface with:
  - `@Query("SELECT * FROM samples") fun getAllSamples(): Flow<List<SampleEntity>>`
  - `@Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSamples(samples: List<SampleEntity>)`
  - `@Query("DELETE FROM samples") suspend fun deleteAllSamples()`
- **`AppDatabase.kt`**: `@Database(entities = [SampleEntity::class], version = 1, exportSchema = false)` abstract class extending `RoomDatabase`. Abstract function: `abstract fun sampleDao(): SampleDao`
- **`UserPreferences.kt`**: Class that wraps `DataStore<Preferences>` (injected via constructor). Provides:
  - A companion object with `private val KEY_IS_ONBOARDED = booleanPreferencesKey("is_onboarded")` (skeleton key)
  - `val isOnboarded: Flow<Boolean>` using `dataStore.data.map { it[KEY_IS_ONBOARDED] ?: false }`
  - `suspend fun setOnboarded(value: Boolean)` using `dataStore.edit { it[KEY_IS_ONBOARDED] = value }`
  - Inject `DataStore<Preferences>` via `@Inject constructor`
  - Class is annotated with `@Singleton`
- **`SampleRepositoryImpl.kt`**: Implements `SampleRepository` (from domain). Constructor-injected with `ApiService`, `SampleDao`, `DispatcherProvider`. Uses `safeApiCall()` for the network request. Maps DTO → Entity for caching, Entity → Model for returning. Annotated with `@Singleton`. Remember: `data/` can import `domain/`, never the reverse

---

### GROUP G — Domain Layer (3 files)

Package: `com.{{company}}.{{app}}.domain`

```
11. app/src/main/java/com/{{company}}/{{app}}/domain/model/SampleModel.kt
12. app/src/main/java/com/{{company}}/{{app}}/domain/repository/SampleRepository.kt
13. app/src/main/java/com/{{company}}/{{app}}/domain/usecase/GetSamplesUseCase.kt
```

**Specific instructions for Group G:**

- **`SampleModel.kt`**: Simple data class with `val id: Int`, `val title: String`, `val description: String?`. ZERO Android imports — pure Kotlin only
- **`SampleRepository.kt`**: Interface with `fun getSamples(): Flow<AppResult<List<SampleModel>>>`. ZERO Android imports — pure Kotlin + coroutines Flow only. Import `AppResult` from `core.util`
- **`GetSamplesUseCase.kt`**: Class with `@Inject constructor(private val repository: SampleRepository)`. Single `operator fun invoke(): Flow<AppResult<List<SampleModel>>>` that delegates to `repository.getSamples()`. ZERO Android imports

---

### GROUP H — DI Binding Module (1 file)

```
14. app/src/main/java/com/{{company}}/{{app}}/di/RepositoryModule.kt
```

**Specific instructions for Group H:**

- **`RepositoryModule.kt`**: `@Module` `@InstallIn(SingletonComponent::class)` `abstract class`. Uses `@Binds` to bind `SampleRepositoryImpl` to `SampleRepository` interface. Remember: `@Binds` is ONLY in `abstract class` modules — this is why it's a separate file from the `object` modules in Block 2

---

### GROUP I — Navigation (2 files)

Package: `com.{{company}}.{{app}}.presentation.navigation`

```
15. app/src/main/java/com/{{company}}/{{app}}/presentation/navigation/Screen.kt
16. app/src/main/java/com/{{company}}/{{app}}/presentation/navigation/NavGraph.kt
```

**Specific instructions for Group I:**

- **`Screen.kt`**: Sealed interface with `@Serializable` annotation on EVERY object/class:
  - `@Serializable data object Home : Screen`
  - `@Serializable data object Settings : Screen`
  - `@Serializable data class Detail(val id: Int) : Screen`
  These are skeleton routes — they demonstrate the type-safe navigation pattern
- **`NavGraph.kt`**: `@Composable fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier)`. Uses `NavHost` with `startDestination = Screen.Home`. Defines `composable<Screen.Home>`, `composable<Screen.Settings>`, `composable<Screen.Detail>` destinations. Each destination calls a placeholder `@Composable` screen. `HomeScreen` gets its ViewModel via `hiltViewModel()`. Uses Compose Navigation 2.8+ serializable route syntax — zero `NavType` adapters

---

### GROUP J — Presentation Layer (5 files)

Package: `com.{{company}}.{{app}}.presentation`

```
17. app/src/main/java/com/{{company}}/{{app}}/presentation/home/HomeUiState.kt
18. app/src/main/java/com/{{company}}/{{app}}/presentation/home/HomeViewModel.kt
19. app/src/main/java/com/{{company}}/{{app}}/presentation/home/HomeScreen.kt
20. app/src/main/java/com/{{company}}/{{app}}/presentation/settings/SettingsScreen.kt
21. app/src/main/java/com/{{company}}/{{app}}/presentation/detail/DetailScreen.kt
```

**Specific instructions for Group J:**

- **`HomeUiState.kt`**: `@Stable data class HomeUiState(val samples: List<SampleModel> = emptyList(), val isLoading: Boolean = false, val error: String? = null)`. Import `SampleModel` from `domain.model`
- **`HomeViewModel.kt`**: `@HiltViewModel class HomeViewModel @Inject constructor(private val getSamplesUseCase: GetSamplesUseCase) : ViewModel()`. Contains:
  - `private val _uiState = MutableStateFlow(HomeUiState())`
  - `val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()`
  - `private val _uiEvent = Channel<UiEvent>()`
  - `val uiEvent = _uiEvent.receiveAsFlow()`
  - `init { loadSamples() }` with `private fun loadSamples()` using `viewModelScope.launch` that collects from the use case and updates `_uiState` via `.update { }` for each `AppResult` variant
- **`HomeScreen.kt`**: `@Composable fun HomeScreen(viewModel: HomeViewModel = hiltViewModel(), onNavigateToDetail: (Int) -> Unit, onNavigateToSettings: () -> Unit, modifier: Modifier = Modifier)`. Uses `val uiState by viewModel.uiState.collectAsStateWithLifecycle()`. Calls `ObserveAsEvents(viewModel.uiEvent) { ... }`. Shows a `LazyColumn` with sample items (each with a stable `key`), a loading indicator when `isLoading`, and an error message when `error` is non-null. Uses `MaterialTheme.colorScheme.*` and `stringResource(R.string.*)` — zero hardcoded colors or strings. Uses `MaterialTheme.spacing` for padding
- **`SettingsScreen.kt`**: `@Composable fun SettingsScreen(onNavigateUp: () -> Unit, modifier: Modifier = Modifier)`. Minimal skeleton — shows a top bar with back arrow and a "Settings" title. Uses theme tokens only
- **`DetailScreen.kt`**: `@Composable fun DetailScreen(id: Int, onNavigateUp: () -> Unit, modifier: Modifier = Modifier)`. Minimal skeleton — shows a top bar with back arrow and displays the `id`. Uses theme tokens only

---

### GROUP K — Application & MainActivity (2 files)

```
22. app/src/main/java/com/{{company}}/{{app}}/{{AppName}}Application.kt
23. app/src/main/java/com/{{company}}/{{app}}/presentation/MainActivity.kt
```

**Specific instructions for Group K:**

- **`{{AppName}}Application.kt`**: `@HiltAndroidApp class {{AppName}}Application : Application()`. In `onCreate()`:
  - `if (BuildConfig.DEBUG) { Timber.plant(Timber.DebugTree()) }`
  - Set `Thread.setDefaultUncaughtExceptionHandler` that logs with `Timber.e(throwable, "Uncaught exception")` then calls the default handler
- **`MainActivity.kt`**: `@AndroidEntryPoint class MainActivity : ComponentActivity()`. In `onCreate()`:
  - `installSplashScreen()` called BEFORE `super.onCreate(savedInstanceState)` — this order is mandatory
  - `enableEdgeToEdge()` called BEFORE `setContent { }`
  - `setContent { {{AppName}}Theme { Surface(modifier = Modifier.fillMaxSize()) { val navController = rememberNavController(); NavGraph(navController = navController) } } }`

---

## 🛑 END OF BLOCK 3 — FINAL OUTPUT

After generating all 21 files above, reply with EXACTLY these lines:

✅ BLOCK 3 COMPLETE. 21/21 files generated.
📦 TOTAL: 45 files across Block 2 (24) + Block 3 (21).
🏗️ Skeleton is ready. Run `./gradlew :app:assembleDebug` to verify.
