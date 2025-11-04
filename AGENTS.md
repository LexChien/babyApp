# Repository Guidelines

## Project Structure & Module Organization
- Android lives in `Android/BabyGrowth`. `:app` hosts Compose UI and Hilt wiring; `core:{model,data,ui}` share domain, data, and UI primitives; `feature/*` contains vertical flows; `lms` stores growth calculations; `test` and `ui-test` expose reusable fixtures; assets reside in `app/src/main/res`.
- iOS sits in `iOS/BabyGrowth/BabyGrowth`, split into `Views`, `ViewModels`, `Services`, `Models`, and `Resources`. XCTest bundles are in `Tests`, UI automation in `UITests`.

## Build, Test, and Development Commands
- `cd Android/BabyGrowth && ./gradlew :app:assembleDebug` — build debug APK.
- `./gradlew lint` — Android Lint across modules; pass `-Pandroid.testInstrumentationRunnerArguments.class=…` to narrow runs.
- `./gradlew testDebugUnitTest` — JVM unit suite. `./gradlew connectedAndroidTest` — device/emulator UI tests.
- `cd iOS/BabyGrowth && xcodebuild -scheme BabyGrowth -sdk iphonesimulator -destination 'platform=iOS Simulator,name=iPhone 15' build` — compile Swift target; append `test` to execute XCTests and UI tests.

## Coding Style & Naming Conventions
Kotlin 1.9, JDK 17, 4-space indentation, no trailing commas. Classes, Composables, and Hilt modules use `UpperCamelCase`; file names follow the primary type (e.g. `ChildListScreen.kt`). Resource ids stay `snake_case`. Swift sources follow Swift API Guidelines: `UpperCamelCase` types, `lowerCamelCase` members, views named `*View`. Keep shared protocols in `Services` and use SwiftUI-only in view layers.

## Testing Guidelines
Place Android unit specs in `src/test/java` (or `src/test/kotlin`) and instrumentation in `src/androidTest`. Name tests after the behavior (`ThingRepositoryTest`, `MeasurementFlowTest`) and reuse the `test` module fixtures. iOS logic tests belong in `Tests`; UI flows go in `UITests`, launch the app in `setUp`, and keep async expectations under two seconds. Document any new testing doubles in module READMEs.

## Commit & Pull Request Guidelines
Adopt `<area>: <imperative summary>` messages, e.g. `feature-child: add growth percentile chart`. Reference issues, list affected modules, and call out migrations or schema bumps. Pull requests should include purpose, test evidence (`./gradlew testDebugUnitTest`, `xcodebuild test` excerpts), screenshots for UI updates, and rollout considerations.

## Environment & Configuration Tips
Use Android Studio Koala+ with JDK 17; ensure `local.properties` points at the Android SDK and run `./gradlew --refresh-dependencies` after version bumps. On macOS keep Xcode 15.x, trust signing certificates, and clear `DerivedData` when simulator builds misbehave. Ignore generated folders like `build/` and `DerivedData/` before committing.
