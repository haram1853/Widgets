# DOTFLUX — Hybrid Android Widget

[![Android](https://img.shields.io/badge/Android-6.0%2B-3DDC84?logo=android&logoColor=white)](https://developer.android.com/) [![Kotlin](https://img.shields.io/badge/Kotlin-2.2.21-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/) [![Jetpack Glance](https://img.shields.io/badge/Jetpack-Glance-4285F4)](https://developer.android.com/develop/ui/compose/glance) [![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

DOTFLUX is an independent home-screen widget concept combining:
- **Nothing-inspired:** deep monochrome base, dot-matrix texture and instrument-panel labels.
- **ColorOS-inspired:** vivid time-of-day gradients and generous rounded surfaces.
- **Futuristic glass concept:** translucent overlay, fine border and airy typography.

Not affiliated with Nothing, OPPO, Apple or Samsung.

## Preview

```text
┌─────────────────────────────────────────────────────────────┐
│  D O T F L U X                         AFTERGLOW / 03        │
│   ┌───────────────────────────────────────────────────────┐  │
│   │  17:42                                                │  │
│   │  Суббота, 12 декабря                                  │  │
│   │  ◌  +18°                               WEATHER · MOCK │  │
│   └───────────────────────────────────────────────────────┘  │
│   ● ○ ○ ●                               DOT MATRIX INTERFACE │
└─────────────────────────────────────────────────────────────┘
```

## Features
- Digital 24-hour clock and Russian-localized date.
- Demo temperature (+18°, static mock data).
- Deep-black vector dot texture and four gradient palettes.
- Glass-like translucent data panel (not a true GPU blur).
- **Time Pulse:** four dot patterns change with the current quarter-hour when refreshed.
- Tap to request an immediate update.
- WorkManager periodic refresh (15-minute minimum).
- Jetpack Glance AppWidget, not a custom RemoteViews implementation.

## Requirements
- Android Studio with AGP 8.13.2 support.
- Gradle 8.13, JDK 17 and Android SDK 36.
- Minimum Android version: API 23.

## Dependencies
```kotlin
dependencies {
    implementation("androidx.glance:glance:1.2.0")
    implementation("androidx.glance:glance-appwidget:1.2.0")
    implementation("androidx.work:work-runtime-ktx:2.10.1")
}
```
Root plugins: AGP 8.13.2, Kotlin 2.2.21 and Kotlin Compose Compiler Gradle plugin 2.2.21.

## Build locally
```bash
git clone https://github.com/haram1853/Widgets.git
cd Widgets
# Use Gradle 8.13 with JDK 17
gradle --no-daemon clean assembleDebug
```
APK: `app/build/outputs/apk/debug/app-debug.apk`.

GitHub Actions also builds the debug APK on pushes and pull requests to `main`. Open the **Actions → Android CI** workflow to start a manual build and download the `DOTFLUX-debug-apk` artifact.

Install with `adb install -r app/build/outputs/apk/debug/app-debug.apk`, then long-press the home screen → Widgets → DOTFLUX.

## Refresh limitations
Android may defer WorkManager jobs to preserve battery. Fifteen minutes is the minimum periodic interval, not an exact execution guarantee. Time Pulse is a state-based transition, not a per-second animation. Glance widgets render snapshots and are not intended for continuous frame-by-frame animation.

## Customization
- `DesignTokens.kt`: shared typography, spacing and colors.
- `ThemeEngine.kt`: day phases and pulse patterns.
- `gradient_*.xml`: palettes.
- `WidgetContent.kt`: replace the mock temperature when integrating a weather provider.

## License
MIT. See [LICENSE](LICENSE).
