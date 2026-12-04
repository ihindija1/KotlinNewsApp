# NewsFeedApp

A native Android news application built with Kotlin and Jetpack Compose. The app retrieves current stories from a remote API, lets users filter the feed, stores selected articles locally, and enriches article images with automatically generated tags.

## Features

- Browse top stories and category-based news feeds
- Filter by category, date range, and unwanted keywords
- Switch between featured and standard news card layouts
- Open article details and retrieve similar stories
- Save articles locally for offline access
- Generate image tags through the Imagga API
- Cache and persist data with Room
- Navigate between feed, filters, and article details using Navigation Compose

## Tech stack

- **Language:** Kotlin
- **UI:** Jetpack Compose and Material 3
- **Architecture:** ViewModel with reactive `StateFlow` state
- **Networking:** Retrofit, OkHttp, Gson
- **Local data:** Room
- **Images:** Coil
- **Testing:** JUnit, Espresso, Compose UI tests, MockWebServer

## Project structure

```text
app/src/main/java/etf/ri/rma/newsfeedapp/
├── data/          Local database, repositories, and Retrofit instances
├── dto/           Web-service interfaces
├── model/         News and persistence models
├── screen/        Compose screens, cards, filters, and navigation
├── ui/theme/      Application theme
├── util/          Shared constants
└── viewmodel/     Feed state and presentation logic
```

## Getting started

### Portfolio demo APK

Build the portfolio version with `./gradlew assemblePortfolioDemo` (Windows: `gradlew.bat assemblePortfolioDemo`). The APK is generated in `app/build/outputs/apk/portfolioDemo/`.

This version uses bundled sample articles for browsing, filtering, and related stories. Live news and image tagging are disabled in this build, and the APK contains no API credentials.

### Prerequisites

- Android Studio
- Android SDK 35
- JDK 11
- Android device or emulator running API 29 or newer
- API credentials for TheNewsAPI and Imagga

### Run the application

1. Clone the repository and open it in Android Studio.
2. For private development with live services, set the environment variables `NEWS_API_KEY`, `IMAGGA_API_KEY`, and `IMAGGA_API_SECRET` before building. Keep builds made with these credentials private because values compiled into an APK can be extracted.
3. Sync Gradle and run the `app` configuration on an emulator or physical device.

You can also build from the command line:

```bash
./gradlew assembleDebug
```

On Windows, use `gradlew.bat assembleDebug`.

## Testing

Run local unit tests:

```bash
./gradlew test
```

Run instrumented tests on a connected device or emulator:

```bash
./gradlew connectedAndroidTest
```

The test suite covers UI behavior, data handling, Retrofit integration, and API responses through MockWebServer.

## Security note

API keys should be stored in an untracked local configuration file or injected through Gradle build configuration. If a key has ever been committed, rotate it before using the application in production.

## What this project demonstrates

- Building a modern declarative Android UI with Jetpack Compose
- Managing asynchronous data and screen state with coroutines and `StateFlow`
- Integrating multiple REST services
- Combining remote data with local Room persistence
- Writing unit, integration, and instrumented Android tests
