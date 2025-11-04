# Repository Guidelines

## Project Structure & Module Organization
This Android project follows a modular Gradle layout centred on `app/` for the Compose UI shell and feature modules such as `feature/child`, `feature/measurement`, and `feature/export`. Core foundations live under `core/model`, `core/data`, and `core/ui`. Shared assets (LMS JSON tables) sit in `lms/src/main/assets/lms/`, while unit tests reside in `test/src/test/java/…` and UI/benchmark suites in `ui-test/src/androidTest/…` and `benchmark/`. Keep new code aligned with these boundaries: features own screen logic, `core` houses reusable primitives, and all persistence or sync code stays in `core/data`.

## Build, Test, and Development Commands
- `./gradlew assembleDebug` builds the debug APK with Compose previews enabled.
- `./gradlew testDebugUnitTest` runs JVM unit tests in `test/`.
- `./gradlew connectedAndroidTest` executes Compose UI/Espresso flows on a device or emulator.
- `./gradlew :benchmark:connectedCheck` triggers macrobenchmark runs; skip locally if no profileable build.
- `./gradlew spotlessApply` formats Kotlin and XML using the canonical rules.

## Coding Style & Naming Conventions
Use Kotlin style with 4-space indents and trailing commas for multiline literals. Compose functions must be PascalCase `@Composable`s ending with `Screen`, `Card`, or `Section` depending on scope. ViewModels live in feature modules and end with `ViewModel`. Prefer immutable data classes, explicit `remember` scopes, and `StateFlow` for UI state. Run Spotless before pushing; avoid manual imports ordering—let the formatter handle it.

## Testing Guidelines
Author unit tests for repositories, calculators, and serializers using JUnit + Turbine. Compose UI flows belong in `ui-test` with descriptive function names like `AddMeasurementFlowTest`. When introducing LMS data, add golden JSON fixtures and extend `LmsServiceTest`. Target 80% line coverage on new core modules; document exceptions in the PR.

## Commit & Pull Request Guidelines
Write commits in imperative mood (`Add BMI percentile helper`) and keep scopes focused. Pull requests need: summary bullet list, linked Linear/Jira issue, screenshots or screen recordings for UI changes, and notes on testing (`✅ ./gradlew testDebugUnitTest`). Request review from both Android and data owners when modifying sync, encryption, or export layers.

## Security & Configuration Tips
Never commit real Firebase keys or OAuth secrets; rely on `.env` templates and `local.properties`. Store sample backups under `sample-data/` with anonymised IDs. When implementing encryption or syncing, document threat assumptions and failure handling in the module README.
