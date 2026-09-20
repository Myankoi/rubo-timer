# RuboTimer

RuboTimer is an Android Rubik's Cube timer built with Kotlin and Jetpack Compose. It is currently an early-stage MVP focused on timing solves, generating scrambles, and preparing local solve-history storage.

## Current status

The timer screen is usable, while the Stats and Settings destinations are scaffolded for future development.

## Features

Currently implemented:

- Generates a 20-move 3×3 scramble using standard face notation (`R`, `L`, `U`, `D`, `F`, and `B`) with optional prime and double-turn suffixes.
- Refreshes the current scramble on demand.
- Starts and stops a solve timer from the main timer screen.
- Displays elapsed time with two decimal places.
- Saves a completed solve locally in a Room database when the timer is stopped.
- Stores the solve time, scramble, cube type, timestamp, and session name.
- Provides bottom navigation entries for Timer, Stats, and Settings.
- Includes Material 3 light/dark theme setup, including dynamic color support for Android 12 and newer.

The app works locally and does not require a backend or network connection.

## Tech stack

| Component | Version / configuration |
| --- | --- |
| Language | Kotlin 1.9.25 |
| Android Gradle Plugin | 8.5.2 |
| Gradle wrapper | 8.10.2 |
| UI | Jetpack Compose, Material 3 |
| Compose BOM | 2024.10.01 |
| Navigation | Navigation Compose 2.8.3 |
| Local database | Room 2.6.1 |
| Preferences | Jetpack DataStore Preferences 1.1.1 |
| Dependency injection | Hilt 2.52 |
| Minimum Android version | API 24 (Android 7.0) |
| Compile and target SDK | API 35 |
| Java target | Java 11 |

## Architecture

The project is organized around a small UI, domain, and data separation:

```text
UI (Compose)
  └── TimerViewModel
        └── AddSolveUseCase
              └── SolveRepository
                    └── Room / DataStore
```

Relevant packages:

- `ui/` — Compose screens, navigation, reusable app bars, theme, and the timer ViewModel.
- `domain/usecase/` — Operations for adding, deleting, reading, and averaging solves.
- `data/local/` — Room database, DAO, and `SolveHistory` entity.
- `data/datastore/` — Preferences for theme mode, cube type, and best time.
- `data/repository/` — Repository that coordinates Room and DataStore access.
- `di/` — Hilt modules for database and repository dependencies.
- `utils/` — Scramble generation logic.

When a solve is stopped, `TimerViewModel` captures the elapsed time and current scramble, sends a `SolveHistory` record through `AddSolveUseCase`, and then resets the timer with a new scramble.

## Requirements

- Android Studio with Android SDK Platform 35 installed.
- JDK 17 or newer compatible with Android Gradle Plugin 8.5.2.
- An Android emulator or a physical Android device running API 24 or newer.

## Getting started

1. Open this project in Android Studio.
2. Allow Android Studio to sync the Gradle project and install any missing SDK components.
3. Ensure the generated, machine-specific `local.properties` file points to a valid Android SDK directory.
4. Select an emulator or connected device.
5. Run the `app` configuration.

The project keeps `local.properties` out of version control because its SDK path is different on every machine.

### Command-line build

On macOS/Linux:

```bash
./gradlew assembleDebug
```

On Windows:

```powershell
gradlew.bat assembleDebug
```

The debug APK is generated under `app/build/outputs/apk/debug/` when the build succeeds.

## Testing

Run local JVM tests with:

```bash
./gradlew test
```

Run instrumentation tests on a connected device or emulator with:

```bash
./gradlew connectedAndroidTest
```

The repository currently contains the default Android template tests. Feature-specific timer, scramble, persistence, and Compose UI tests still need to be added.

## Current limitations

- The Stats destination is registered in navigation but does not yet render a statistics screen.
- The Settings destination is registered in navigation but does not yet render settings controls.
- Solve history is stored in Room, but there is no history list or delete flow in the UI yet.
- DataStore accessors for theme mode, last cube type, and best time exist, but they are not connected to a complete settings or statistics experience.
- Scramble generation is a lightweight random generator and is not yet a full competition-grade scramble implementation.
- The current test suite is still minimal.

## Known build note

The project may need dependency cleanup before a clean build in every environment. During the current validation, Gradle reached Kotlin compilation but failed in Hilt's dependency aggregation task with:

```text
java.lang.String com.squareup.javapoet.ClassName.canonicalName()
```

If this occurs, inspect the explicit JavaPoet dependency and its compatibility with the selected Hilt/KAPT versions before relying on the build as a release check. Also verify that `local.properties` points to a valid SDK path.

## Project identity

- Application ID: `com.yan.rubotimer`
- Display name: `RuboTimer`
- Current version: `1.0` (`versionCode` 1)
