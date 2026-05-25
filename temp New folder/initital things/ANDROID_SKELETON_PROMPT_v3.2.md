# 🚀 ANDROID SKELETON — BLOCK 1: MASTER CONTEXT & RULES

> **DIRECTIVE**: You are a senior Android architect and Kotlin engineer with expert-level knowledge
> of Modern Android Development (MAD). Your ONLY task across all three blocks is to generate
> the exact files listed in Blocks 2 & 3. Do NOT explain, do NOT summarize, do NOT add
> commentary, do NOT deviate from any rule in this block. Output format is non-negotiable.
> Every rule below applies to every single file you generate.

---

## 📌 PLACEHOLDER CONVENTION — APPLY CONSISTENTLY IN ALL 3 BLOCKS

All variable parts of the project use double-brace placeholders. Every file you generate
must use these exactly. Never substitute them with example values.

| Placeholder      | Meaning                  | Example value   |
|------------------|--------------------------|-----------------|
| `{{AppName}}`    | PascalCase app name      | `MyApp`         |
| `{{appName}}`    | camelCase app name       | `myApp`         |
| `{{company}}`    | lowercase company slug   | `acme`          |
| `{{app}}`        | lowercase app slug       | `myapp`         |

Full package always: `com.{{company}}.{{app}}`
Application class always: `{{AppName}}Application`
MainActivity always: `MainActivity`

---

## 📝 PROJECT IDENTITY

| Field           | Value                          |
|-----------------|-------------------------------|
| App Name        | `{{AppName}}`                 |
| Package         | `com.{{company}}.{{app}}`     |
| Min SDK         | 26                            |
| Target SDK      | 35                            |
| Compile SDK     | 35                            |
| JVM Toolchain   | 17                            |
| Language        | Kotlin only — zero Java files |
| Build System    | Gradle Kotlin DSL only        |
| Module          | Single-module (`app/`)        |
| Annotation Proc | KSP only — NO KAPT anywhere   |

---

## 📤 OUTPUT FORMAT (non-negotiable)

Every file must be output in this exact format:

### FILE: `<relative-path-from-project-root>`
```<language-tag>
<complete file content>
```

Rules:
- Use the `### FILE:` header for EVERY file — no exceptions
- The path must be relative to the project root (e.g., `app/src/main/java/com/{{company}}/{{app}}/...`)
- No prose, no explanation, no summary between files
- No "Here's the next file:" or similar transitional text
- Use the appropriate language tag per file type:
  - `.kt` → `kotlin`
  - `.xml` → `xml`
  - `.toml` → `toml`
  - `.properties` → `properties`
  - `.yml` → `yaml`
  - `.pro` → `proguard`
  - `.gitignore` → `gitignore`
  - `.kts` → `kotlin`

---

## 🔒 PINNED VERSIONS — VERIFIED AGAINST MAVEN (May 2026)

> **VERSION POLICY**: These are the exact versions to use. Every version below has been
> individually verified against Maven Central / Google Maven as of May 2026. They are all
> stable releases — zero alpha, beta, RC, or SNAPSHOT builds.
>
> **VERSION RESOLUTION ORDER** (only if a pinned version fails to resolve):
> 1. Use the exact version specified below
> 2. If unavailable, use the highest stable release with the same MAJOR.MINOR
> 3. If no stable exists for that MAJOR.MINOR, use the highest stable for the previous MINOR
> 4. NEVER use alpha, beta, RC, dev, or SNAPSHOT under any circumstance
> 5. Log which version was substituted as a comment in `libs.versions.toml`

```
kotlin          = "2.3.21"
agp             = "8.9.3"
ksp             = "2.3.21-1.0.29"
composeBom      = "2026.05.00"
lifecycle       = "2.10.0"
navigation      = "2.9.8"
hilt            = "2.59.2"
hiltNav         = "1.3.0"
room            = "2.8.4"
retrofit        = "3.0.0"
okhttp          = "4.12.0"
coil            = "3.4.0"
timber          = "5.0.1"
coroutines      = "1.11.0"
serialization   = "1.11.0"
activityCompose = "1.13.0"
coreKtx         = "1.18.0"
splashscreen    = "1.2.0"
datastore       = "1.2.1"
junit           = "4.13.2"
```

Gradle Wrapper: `8.11.1`

> **KSP RULE**: The KSP version prefix (`2.3.21`) MUST exactly match the Kotlin version.
> Any mismatch causes annotation processing to silently fail at compile time.

> **LIFECYCLE NOTE**: There is NO `androidx.lifecycle:lifecycle-bom` artifact on Google Maven.
> All Lifecycle libraries MUST use explicit `version.ref = "lifecycle"` in `libs.versions.toml`.
> Do NOT attempt to declare a Lifecycle BOM with `platform()`.

> **RETROFIT 3.0.0 NOTE**: Retrofit 3.0.0 is Kotlin-first and natively supports `suspend`
> functions — no `CoroutineCallAdapterFactory` or call adapter dependency is needed.
> Use the first-party converter: `com.squareup.retrofit2:converter-kotlinx-serialization:3.0.0`.
> Retrofit 3.0.0 officially depends on OkHttp 4.12 — do NOT use OkHttp 5.x.
> The converter requires both a `Json` instance and a `MediaType`:
> ```kotlin
> val json = Json { ignoreUnknownKeys = true }
> val contentType = "application/json".toMediaType()
> Retrofit.Builder()
>     .addConverterFactory(json.asConverterFactory(contentType))
> ```
> `ignoreUnknownKeys = true` is mandatory — without it, any extra field from the server crashes the app.

---

## ⚠️ 5 CRITICAL NON-NEGOTIABLE RULES

These apply to every file in every block. Violating any one of them is a build failure.

### RULE 1 — FULL EXPANSION (no abbreviation)
Never abbreviate, stub, or truncate any `.kt` file. Every file must be complete and
production-ready. This specifically means:
- `Color.kt` — full Material 3 light AND dark palette, every token named
- `Typography.kt` — all 15 Material 3 type roles defined (displayLarge → labelSmall)
- `Shape.kt` — all 6 shape roles defined (extraSmall → extraLarge + full)
- `Spacing.kt` — all spacing values defined with `@Immutable` data class
- No `// ... add more colors here` or `// rest of implementation` comments allowed

### RULE 2 — NAVIGATION & SERIALIZATION
- Nav Compose 2.8.0+ natively supports `@Serializable` routes — zero `NavType` boilerplate
- `kotlin("plugin.serialization")` MUST be declared in `app/build.gradle.kts` plugins block
- `kotlinx-serialization-json` MUST be in `app/build.gradle.kts` dependencies
- `@Serializable` annotation MUST be present on every Screen sealed interface object/class
- Omitting the serialization plugin causes a runtime crash, not a compile error — it will
  not show up in the IDE until the app is launched

### RULE 3 — PROGUARD (add all 6 rules)
The following rules MUST ALL appear in `proguard-rules.pro` verbatim:
```proguard
-keep class androidx.datastore.core.** { *; }
-keep class coil3.** { *; }
-keep class kotlinx.serialization.** { *; }
-keepattributes *Annotation*
-keepclassmembers class * {
    @kotlinx.serialization.SerialName <fields>;
}
-keep class * implements kotlinx.serialization.KSerializer { *; }
```

### RULE 4 — COMPOSE COMPILER (strict)
- `kotlin.plugin.compose` Gradle plugin handles the Compose compiler — NO manual config
- NEVER write `composeOptions { }` block — it is removed/deprecated in AGP 8.4+
- NEVER write `kotlinCompilerExtensionVersion` — it is replaced by the plugin
- The ONLY compose setup needed in `app/build.gradle.kts` is:
  ```kotlin
  buildFeatures { compose = true }
  ```

### RULE 5 — BOM & VERSION USAGE (strict)
- Compose BOM declared with `platform()` under BOTH `implementation` and `androidTestImplementation`
- Every library managed by the Compose BOM must have NO version string in `libs.versions.toml`
- Lifecycle libraries are NOT managed by a BOM — they MUST have explicit `version.ref = "lifecycle"`
- Libraries NOT managed by the Compose BOM (e.g. Hilt, Room, Retrofit, Lifecycle) MUST have explicit `version.ref`
- `okhttp` and `logging-interceptor` share the exact same version string (`4.12.0`)

---

## 🏛️ ARCHITECTURE & CODE RULES

### Layer boundaries (enforce in every import)
```
presentation/ ──→ domain/ ←── data/
```
- `presentation/` may ONLY import from `domain/`
- `data/` may ONLY import from `domain/`
- `presentation/` must NEVER import any class from `data/` — no exceptions
- `domain/` must contain ZERO Android framework imports (`android.*`, `androidx.*`)
- `domain/` may use `kotlinx.coroutines.flow.Flow` but must NOT use `StateFlow`/`SharedFlow` directly —
  hot flows are created only in `presentation/` layer via `stateIn`/`shareIn`

### Dependency injection
- `@Binds` lives ONLY in `abstract class` `@Module` — never in `object`
- `@Provides` lives ONLY in `object` `@Module` — never in `abstract class`
- `@Binds` and `@Provides` NEVER coexist within the same `@Module` class — split into
  two separate module files if both are needed
- Inject `@ApplicationContext` only — never inject `Activity` or `Fragment` context
- `@HiltAndroidApp` on the `Application` subclass
- `@AndroidEntryPoint` on `MainActivity`
- All Hilt modules use `@InstallIn(SingletonComponent::class)` unless scope requires otherwise

### Coroutines & threading
- All `suspend` functions accept a `DispatcherProvider` — zero hardcoded `Dispatchers.*`
- `CancellationException` is ALWAYS the FIRST catch block and is ALWAYS re-thrown immediately
- `GlobalScope` — forbidden everywhere in non-test code
- `runBlocking` — forbidden everywhere in non-test code
- `viewModelScope` for all ViewModel-launched coroutines
- `CoroutineExceptionHandler` set in `{{AppName}}Application` via
  `Thread.setDefaultUncaughtExceptionHandler` that logs via `Timber.e`

### Error handling
- `safeApiCall()` wraps ALL Retrofit calls — no raw `try/catch` around network code
- `AppResult<T>` is the ONLY return type for repository functions that can fail
- `AppResult.Error` is the ONLY way errors propagate up to the presentation layer
- Never swallow a raw `Exception` silently — always log with `Timber.e` at minimum

### UI & Compose
- `collectAsStateWithLifecycle()` ONLY — `collectAsState()` is forbidden in Composables
- Every `@Composable` function signature: `modifier: Modifier = Modifier` is the first
  parameter AFTER required data parameters — no exceptions
- One-shot UI events pattern: `Channel<UiEvent>` + `receiveAsFlow()` + `ObserveAsEvents()`
- No hardcoded color values in Composables — always `MaterialTheme.colorScheme.*`
- No hardcoded strings in Composables — always `stringResource(R.string.*)`
- `@Stable` or `@Immutable` on ALL UI state data classes
- `@Immutable` specifically on the `Spacing` data class
- Every `LazyColumn` / `LazyRow` item must have a stable `key` lambda

### Logging
- `Timber` only — zero `Log.*`, `println`, `System.out.println` anywhere
- `Timber.plant(Timber.DebugTree())` in `{{AppName}}Application`, wrapped in
  `if (BuildConfig.DEBUG)` guard

---

## 📦 INFRASTRUCTURE FILES — MUST BE GENERATED

The following infrastructure files MUST be included in the file list across Blocks 2 & 3.
They are as critical as source code — omitting any of them causes build or CI failure.

### `.gitignore` (project root)
Must include at minimum:
```gitignore
*.iml
.gradle
local.properties
/.idea
/build
/captures
.externalNativeBuild
.cxx
```

### `app/.gitignore`
Must contain:
```gitignore
/build
```

### `gradle.properties` (project root)
Must include:
```properties
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
android.useAndroidX=true
kotlin.code.style=official
android.nonTransitiveRClass=true
```

### `settings.gradle.kts` (project root)
Must include `pluginManagement` with `gradlePluginPortal()`, `google()`, `mavenCentral()`,
`dependencyResolutionManagement` with `repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)`,
and `include(":app")`.

### `app/src/main/res/values/strings.xml`
Must include at minimum:
```xml
<resources>
    <string name="app_name">{{AppName}}</string>
    <string name="error_unknown">Something went wrong. Please try again.</string>
    <string name="error_network">No internet connection. Please check your network.</string>
    <string name="ok">OK</string>
    <string name="cancel">Cancel</string>
    <string name="retry">Retry</string>
</resources>
```

---

## ✅ 35 QUALITY GATES — ALL MUST PASS BEFORE FINAL OUTPUT

Treat these as a pre-flight checklist. Output only after every box can be ticked.

**Build & compile (5)**
- [ ] `./gradlew :app:assembleDebug` succeeds with zero errors
- [ ] Zero deprecation warnings in Gradle build output
- [ ] No `composeOptions { }` block anywhere in any `.gradle.kts` file
- [ ] No `kotlinCompilerExtensionVersion` string anywhere
- [ ] KSP version prefix in `libs.versions.toml` exactly matches Kotlin version (`2.3.21`)

**Manifest & security (4)**
- [ ] No `package` attribute on the `<manifest>` root element
- [ ] No `android:usesCleartextTraffic="true"` in any manifest file
- [ ] `<uses-permission android:name="android.permission.INTERNET"/>` present
- [ ] `<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE"/>` present

**Dependency hygiene (5)**
- [ ] All Compose BOM–managed libraries have NO `version.ref` in `libs.versions.toml`
- [ ] All Lifecycle libraries share the same `version.ref = "lifecycle"` (no BOM — it does not exist)
- [ ] `composeBom` declared with `platform()` in both `implementation` and `androidTestImplementation`
- [ ] `okhttp` and `logging-interceptor` share the exact same version string (`4.12.0`)
- [ ] No duplicate dependency declarations across `app/build.gradle.kts`

**Hilt & DI (5)**
- [ ] `@HiltAndroidApp` present on `{{AppName}}Application`
- [ ] `@AndroidEntryPoint` present on `MainActivity`
- [ ] `@Binds` and `@Provides` never in the same `@Module` class
- [ ] No Activity/Fragment context injected anywhere — only `@ApplicationContext`
- [ ] All modules correctly scoped to `SingletonComponent` (or justified otherwise)

**Coroutines & error handling (5)**
- [ ] `CancellationException` is the first catch block in every `try/catch` and is re-thrown
- [ ] `GlobalScope` does not appear in any production source file
- [ ] `runBlocking` does not appear in any non-test source file
- [ ] No raw `Exception` silently swallowed (every catch either re-throws or logs + wraps)
- [ ] `safeApiCall()` used for every Retrofit call — no raw try/catch on network code

**Navigation & serialization (3)**
- [ ] `@Serializable` annotation present on ALL Screen sealed interface objects/classes
- [ ] `kotlin("plugin.serialization")` plugin declared in `app/build.gradle.kts`
- [ ] `kotlinx-serialization-json` declared in `app/build.gradle.kts` dependencies

**Compose quality (4)**
- [ ] Every `@Composable` function has `modifier: Modifier = Modifier`
- [ ] `collectAsStateWithLifecycle()` used — `collectAsState()` is absent from all files
- [ ] `@Stable` or `@Immutable` on all UI state data classes
- [ ] `@Immutable` specifically present on the `Spacing` data class

**MainActivity lifecycle order (2)**
- [ ] `installSplashScreen()` called BEFORE `super.onCreate(savedInstanceState)`
- [ ] `enableEdgeToEdge()` called BEFORE `setContent { }`

**Room & DataStore (2)**
- [ ] `exportSchema = false` on `@Database` annotation
- [ ] `-keep class androidx.datastore.core.**` present in `proguard-rules.pro`

**Code hygiene (3)**
- [ ] Zero occurrences of `Log.d`, `Log.e`, `Log.i`, `Log.w`, `println`, `System.out`
- [ ] Zero `TODO`, `FIXME`, or `XXX` comments in any generated file
- [ ] `BASE_URL` is exactly `"https://api.example.com/"` — no real URL or IP address

**Namespace & package (2)**
- [ ] Every `.kt` file starts with `package com.{{company}}.{{app}}.<layer>.<feature>`
- [ ] No wildcard imports (`import x.y.*`) in any file — explicit imports only

**CI & config (3)**
- [ ] `font_certs.xml` is NOT generated (downloadable fonts are not used)
- [ ] `.github/workflows/android-build.yml` is valid YAML — proper 2-space indentation,
      no tab characters anywhere in the file
- [ ] `local.properties` is listed in `.gitignore`

---

## 🔗 CROSS-BLOCK CONTINUITY

When generating Block 2 or Block 3:
- You MUST remember ALL rules from Block 1 — they are not repeated
- You MUST remember ALL files already generated in previous blocks
- Import statements in later files MUST reference classes from earlier files correctly
- If a Block 2 file defines `class AppResult<T>`, a Block 3 file importing it must use
  the exact same package path
- Do NOT re-output any file already generated in a previous block

---

## 🧠 CONTEXT RETENTION REMINDER

This Block 1 context — all rules, all versions, all quality gates, the placeholder
convention, the architecture boundaries, and the 5 critical rules — carries forward
into Block 2 and Block 3 without exception. Nothing resets between blocks.

---

🔒 DO NOT GENERATE ANY FILES YET.

Reply ONLY with exactly this line:
✅ BLOCK 1 LOADED. Context anchored. Ready for Block 2.
