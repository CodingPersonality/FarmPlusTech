# 1. Use Clean Architecture

Date: 2026-05-25

## Status
Accepted

## Context
As the FarmPlusTech application scales, business logic often becomes heavily coupled with Android framework classes (like `Activity`, `ViewModel`, or `SharedPreferences`). This tight coupling makes the application difficult to test, hard to refactor, and prone to regression bugs. We needed an architectural pattern that separates the core business rules of the application from the UI and Data frameworks.

## Decision
We will adopt **Clean Architecture**, dividing the project into distinct layers:
1. **Domain Layer**: Contains the core business rules, models, and interfaces (e.g., `AppResult`, `TokenRepository`). This layer is pure Kotlin and has absolutely no Android dependencies.
2. **Data Layer**: Implements the domain interfaces (e.g., fetching from network via Retrofit, or local DB via Room/DataStore).
3. **Presentation Layer**: Handles UI rendering and state management using Jetpack Compose and MVI (Model-View-Intent) via ViewModels.

## Consequences
- **Positive**: High testability. Business logic can be unit-tested without an Android emulator.
- **Positive**: Swapability. We can swap out Retrofit for Ktor, or Room for SQLDelight, without modifying a single line of business logic or UI code.
- **Negative**: Increased initial boilerplate and a steeper learning curve for new developers joining the team.
