# NewsFeedApp

[Download the Android demo APK](https://github.com/ihindija1/KotlinNewsApp/releases/download/portfolio-demo-v1.0.0/KotlinNewsApp-Portfolio-Demo.apk)

Requires Android 10 or later. The demo uses sample articles so you can try the feed, filters, and related stories without configuring API credentials.

A native Android news application built with Kotlin and Jetpack Compose. The app retrieves current stories from a remote API, lets users filter the feed, stores selected articles locally, and enriches article images with automatically generated tags.

## Features

- Browse top stories and filter by category, date range, or excluded keywords.
- Open article details and find related stories.
- Save articles locally for offline access.
- Generate image tags through the Imagga API.

## Tech stack

- **Language:** Kotlin
- **UI:** Jetpack Compose and Material 3
- **Architecture:** ViewModel with reactive `StateFlow` state
- **Networking:** Retrofit, OkHttp, Gson
- **Local data:** Room
- **Images:** Coil
- **Testing:** JUnit, Espresso, Compose UI tests, MockWebServer

## Getting started

### Prerequisites

- Android Studio
- Android SDK 35
- JDK 17 for Gradle
- Android device or emulator running API 29 or newer
- API credentials for TheNewsAPI and Imagga

### Run the application

1. Clone the repository and open it in Android Studio.
2. For live articles and image tagging, the app reads its API credentials from [`Constants.kt`](app/src/main/java/etf/ri/rma/newsfeedapp/util/Constants.kt). Keep your local credential changes out of Git. The APK above uses sample data and requires no API credentials.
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
