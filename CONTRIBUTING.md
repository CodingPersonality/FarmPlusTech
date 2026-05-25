# Contributing to FarmPlusTech

First off, thank you for considering contributing to FarmPlusTech! It's people like you that make this application reliable, scalable, and future-proof.

## 1. Branching Strategy: GitHub Flow

We use a lightweight, robust, and scalable branching model based on **GitHub Flow**.

1. **`main` is sacred**: The `main` branch must *always* be deployable and successfully compile.
2. **Branch from `main`**: Create a feature branch off `main` for all new work.
   - Use descriptive names: `feature/add-biometrics`, `bugfix/token-refresh-loop`, `chore/update-gradle-plugins`.
3. **Commit frequently**: Write clear, descriptive commit messages.
4. **Open a Pull Request**: When the code is ready for review (or if you need feedback early), open a PR against `main`.
5. **Merge**: Once the PR is approved and CI passes, it is merged into `main`.

## 2. Code Standards and Architecture

We have zero tolerance for technical debt. To ensure this:

- **Static Analysis (Detekt)**: We strictly enforce Kotlin style rules using Detekt. Before opening a PR, you MUST run:
  ```bash
  ./gradlew detekt
  ```
  If Detekt fails, your PR will not be accepted. False positives can be suppressed with `@Suppress(...)`, but this should be rare and heavily scrutinized in code review.

- **Clean Architecture Boundaries**:
  The project is split into strict modules (`:domain`, `:core-ui`, `:core-network`, `:core-security`, `:app`).
  - **Rule**: The `:domain` module is pure Kotlin. It **MUST NEVER** import Android framework dependencies, Jetpack Compose, or UI components.
  - **Rule**: `:core-*` modules should have minimal dependencies on each other. When they must interact, do so through interfaces defined in `:domain`.

## 3. Pull Request Process

1. Ensure your code complies with all architecture constraints.
2. Run the full verification suite locally before pushing:
   ```bash
   ./gradlew detekt assembleDevDebug testDevDebugUnitTest
   ```
3. Update the `README.md` or add an ADR (Architecture Decision Record) in `docs/adr/` if your PR introduces significant architectural changes.
4. Provide a clear PR description detailing *why* the change was made, not just *what* was changed.

## 4. Development Setup

See the `README.md` for instructions on how to set up your local environment, configure `local.properties`, and build the project for the first time.
