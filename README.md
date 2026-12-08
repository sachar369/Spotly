# Spotly

An Android app that shows sights worth visiting near you, based on your current location.

<p align="center">
  <img src="screenshots/first_screenshot.png" width="250" alt="Spotly screenshot 1">
  <img src="screenshots/second_screenshot.png" width="250" alt="Spotly screenshot 2">
  <img src="screenshots/third_screenshot.png" width="250" alt="Spotly screenshot 3">

</p>

## Features

- Detects the device's current location
- Lists nearby sights (name, distance, image)
- Place data from OpenTripMap, details and images from Wikipedia

Note: This App is still in development and might not work as expected.

## Tech Stack

| Area | Technology |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose |
| Navigation | Navigation Graph (Compose) |
| Location | Fused Location Provider |
| Networking | Retrofit + kotlinx.serialization |
| Data sources | OpenTripMap API, Wikipedia API |
| Architecture | MVVM (`ViewModel`), manual dependency injection via `AppContainer` |

## Project Structure

```
app/src/main/java/.../
├── SpotlyApplication.kt   # Application class, holds the AppContainer
├── data/                  # Retrofit services, repository, data models
└── ui/                    # Composables, screens, ViewModels, navigation
```

## Requirements

- Android Studio (latest stable version)
- Android device or emulator running API level ≥ 28
- Internet connection and location permission
- A free OpenTripMap API key (see below)

## Getting Started

```bash
git clone <repository-url>
cd Spotly
```

1. Open the project in Android Studio.
2. Create a `local.properties` file in the project root (Android Studio usually creates it automatically during the first Gradle sync).
3. Make sure it contains the path to your Android SDK, e.g. `sdk.dir=/home/<name>/Android/Sdk`.
4. Create a free account at [OpenTripMap](https://dev.opentripmap.org/product) and generate an API key.
5. Add the key to `local.properties`, e.g. `API_KEY="YOUR_API_KEY"`.
6. Wait for the Gradle sync to finish.
7. Run the app on a device or emulator (`Run ▶`).

On first launch, the app asks for location permission.

> `local.properties` is machine and user specific and must not be committed to the repository.

## How It Works

1. The app requests the device location via the Fused Location Provider.
2. The coordinates are sent to the OpenTripMap API to fetch nearby places.
3. For each place, additional data is loaded from the Wikipedia API.
4. The results are processed in the `ViewModel` and displayed as a list in Compose.

## Data Sources

- [OpenTripMap](https://opentripmap.io): nearby places
- [Wikipedia](https://www.wikipedia.org): descriptions and images, licensed under [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/)

Please check the terms of both services regarding attribution.

## Author

Sachar Rein
