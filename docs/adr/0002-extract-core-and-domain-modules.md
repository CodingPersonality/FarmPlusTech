# 2. Extract Core and Domain Modules

Date: 2026-05-25

## Status
Accepted

## Context
Initially, the FarmPlusTech codebase resided entirely within the `:app` module. As the project grew, core utilities (like Network Interceptors, UI Theme configs, and Security wrappers) became intertwined, leading to a "dumping ground" in the `core` package.
Furthermore, separating these out into `:core-security` and `:core-network` caused compilation issues (circular dependencies) because both needed to access Domain models (`AppResult`, `TokenRepository`) that were trapped inside the `app` module.

## Decision
We decided to strictly enforce module boundaries using Gradle multi-module architecture:
1. **`:domain`**: Extracted into a pure-Kotlin module. It contains `AppResult` and interfaces, acting as the absolute center of the dependency graph.
2. **`:core-ui`**: Contains base UI wrappers (`BaseScreenState`), `CompositionLocals`, and design system tokens.
3. **`:core-security`**: Wraps Biometrics, SQLCipher, Play Integrity, and DataStore.
4. **`:core-network`**: Handles Retrofit, Authenticators, and OkHttp Interceptors.

## Consequences
- **Positive**: Strict compile-time enforcement of architectural boundaries. It is now impossible for the `:domain` layer to accidentally import an Android UI class, because it doesn't have the dependency in Gradle.
- **Positive**: Faster build times due to Gradle's parallel module compilation and configuration caching.
- **Negative**: Requires careful management of `build.gradle.kts` files and dependency catalog (`libs.versions.toml`).
