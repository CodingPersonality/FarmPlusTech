# FarmPlusTech - Android Skeleton

Welcome to the **FarmPlusTech** Android application skeleton. This project serves as a robust, scalable, and future-proof foundation built entirely with modern Android development practices.

## 🚀 Features & Tech Stack

This project is engineered with a strict **zero-tech-debt** philosophy.
- **UI Framework**: 100% Jetpack Compose with Material 3 and MVI (Model-View-Intent) architecture.
- **Language**: Kotlin 2.0 with Coroutines and Flow for asynchronous programming.
- **Architecture**: Multi-module Clean Architecture (`:app`, `:domain`, `:core-ui`, `:core-network`, `:core-security`).
- **Dependency Injection**: Hilt.
- **Networking**: Retrofit + OkHttp with an automated `TokenAuthenticator` for seamless JWT refresh.
- **Security**: 
  - Room Database encrypted via **SQLCipher**.
  - Local preference storage via **DataStore**.
  - Hardware-backed **Biometric Prompt** (FaceID / Fingerprint) authentication.
  - **Google Play Integrity API** wrapper to protect against compromised devices and pirated app versions.
- **Static Analysis**: Enforced via **Detekt**.

## 🏗️ Project Structure

To maintain strict separation of concerns, the app is divided into functional modules:

| Module | Purpose |
| :--- | :--- |
| **`:domain`** | Pure Kotlin module. Contains business models (`AppResult`), repository interfaces, and use cases. **No Android dependencies.** |
| **`:core-ui`** | Reusable Compose components (`BaseScreenState`), `CompositionLocals`, and the Design System tokens. |
| **`:core-security`**| Wraps sensitive operations. Manages encryption keys (`CryptoManager`), tokens (`TokenManager`), and Biometrics. |
| **`:core-network`** | Retrofit configurations, HTTP Interceptors, and Authenticator logic. |
| **`:app`** | The presentation layer. Ties everything together using Hilt, hosts the Compose Navigation graph, and implements data repositories. |

## 🛠️ Getting Started

### Prerequisites
- **Android Studio** Ladybug (or newer).
- **JDK 17** (or 21) set as the Gradle JDK.

### Setup Instructions

1. **Clone the repository:**
   ```bash
   git clone <repository_url>
   cd FarmPlusTech
   ```

2. **Configure API Keys:**
   Create a `local.properties` file in the project root (if it doesn't exist) and add your environment variables:
   ```properties
   BASE_URL_DEV="https://dev.api.farmplustech.com/"
   BASE_URL_STAGING="https://staging.api.farmplustech.com/"
   BASE_URL_PROD="https://api.farmplustech.com/"
   PLAY_INTEGRITY_GCP_PROJECT_NUMBER=1234567890
   ```

3. **Verify the Build:**
   Before making changes, verify that the clean skeleton compiles perfectly with zero style errors:
   ```bash
   ./gradlew detekt assembleDevDebug testDevDebugUnitTest
   ```

## 📖 Documentation & Guidelines

- **Onboarding**: Read [CONTRIBUTING.md](./CONTRIBUTING.md) for our GitHub Flow branching strategy and PR rules.
- **Architecture Decisions**: Check the `docs/adr/` directory for historical context on why certain libraries or architectural patterns were chosen.

---
*Testing PR Workflow*
