# Android Stories Library

[![Latest Version](https://img.shields.io/badge/version-2.0.0-blue.svg)](https://github.com/rustamsafarovrs/stories/releases)
[![License](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)
[![Android](https://img.shields.io/badge/platform-Android-green.svg)](https://developer.android.com/)
[![Compose BOM](https://img.shields.io/badge/Compose%20BOM-2025.11.00-blue.svg)](https://developer.android.com/jetpack/compose)

A modern Android library for creating Instagram/Snapchat-style stories using Jetpack Compose. This library provides a customizable and easy-to-use component for displaying sequential content with automatic progression and user interaction controls.

## Version 2.0.0

**Compatibility note:** `StoriesModel` now validates its input during construction. Empty slide lists, an `initialSlideIndex` outside the slide list, and non-positive `slideDurationMs` values throw `IllegalArgumentException`. This fail-fast behavior can affect callers that previously created invalid models and checked them later. Ensure model data is valid before constructing `StoriesModel`.

## Features

- 🎬 **Automatic Story Progression**: Stories automatically advance with customizable timing
- 🎨 **Multiple Background Types**: Support for drawable resources and URLs
- 🎮 **Interactive Controls**: Tap to navigate, pause/play functionality
- 📱 **Customizable UI**: Configurable progress bars, colors, and animations
- 🎯 **Compose Integration**: Built with Jetpack Compose for modern Android development
- 📦 **Lightweight**: Minimal dependencies and optimized performance

## Installation

### Gradle

Add the dependency to your app's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.rustamsafarovrs:stories:2.0.0")
}
```

## Quick Start

### Basic Usage

```kotlin
@Composable
fun MyStories() {
    val storiesModel = StoriesModel(
        slides = listOf(
            StoriesModel.Slide(drawableBackground(R.drawable.image1)),
            StoriesModel.Slide(urlBackground("https://example.com/image.jpg")),
            StoriesModel.Slide(drawableBackground(R.drawable.image2))
        )
    )

    Stories(
        model = storiesModel,
        didFinish = {
            // Handle story completion
        }
    )
}
```

### With Custom Overlay

```kotlin
@Composable
fun StoriesWithOverlay() {
    val controller = remember { StoriesController() }

    val storiesModel = StoriesModel(
        slides = listOf(
            StoriesModel.Slide(
                background = drawableBackground(R.drawable.image1),
                overlay = {
                    Text(
                        "Custom overlay content",
                        color = Color.White,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            )
        )
    )

    Stories(
        model = storiesModel,
        controller = controller,
        didFinish = { /* Handle completion */ }
    )
}
```

## API Reference

### Stories Composable

The main composable for displaying stories.

```kotlin
@Composable
fun Stories(
    model: StoriesModel,
    controller: StoriesController = remember { StoriesController() },
    didFinish: () -> Unit = {}
)
```

**Parameters:**
- `model`: The stories data model containing slides and configuration
- `controller`: Optional controller for programmatic navigation
- `didFinish`: Callback invoked once when all stories are completed

### StoriesModel

Data class representing the stories content and configuration.

```kotlin
data class StoriesModel(
    val slides: List<Slide>,
    val config: StoriesDefaults = StoriesDefaults(),
    val initialSlideIndex: Int = 0
)
```

### Slide

Individual story slide with background and optional overlay.

```kotlin
data class Slide(
    val background: Background,
    val overlay: @Composable () -> Unit = {}
)
```

### Background Types

#### Drawable Background
```kotlin
StoriesModel.Slide(drawableBackground(R.drawable.my_image))
```

#### URL Background
```kotlin
StoriesModel.Slide(urlBackground("https://example.com/image.jpg"))
```

### StoriesController

Control story playback programmatically.

```kotlin
val controller = remember { StoriesController() }

// Navigate to next slide
controller.goNext()

// Navigate to previous slide
controller.goPrevious()

// Pause story progression
controller.doPause()

// Resume story progression
controller.doPlay()
```

### StoriesDefaults

Configuration options for story behavior and appearance.

```kotlin
data class StoriesDefaults(
    val slideDurationMs: Long = 3_000L,                    // Duration per slide
    val progressSpaceBetween: Dp = 8.dp,                  // Space between progress bars
    val progressBackgroundColor: Color = Color.LightGray,  // Progress bar background
    val progressColor: Color = Color.Blue,                 // Progress bar color
    val progressHeight: Dp = 4.dp,                         // Progress bar height
    val progressRadius: Dp = 2.dp,                        // Progress bar corner radius
    val clickToChangeEnabled: Boolean = true,             // Enable tap navigation
    val clickToPauseEnabled: Boolean = true,              // Enable tap to pause
    val shimmerBackgroundColor: Color = Color.White,       // Shimmer effect background
    val shimmerHighlightColor: Color = Color.LightGray,   // Shimmer effect highlight
    val shimmerDuration: Int = 1000                       // Shimmer animation duration
)
```

## User Interactions

### Tap Navigation
- **Left side tap**: Go to previous slide
- **Right side tap**: Go to next slide
- **Right side tap on the last slide**: Finish stories
- **Tap and hold**: Pause story progression when `clickToPauseEnabled` is true

### Gesture Controls
- Tap and hold anywhere to pause when pause gestures are enabled
- Release to resume playback if it was playing before the hold
- Tap left/right edges to navigate
- Long presses remain navigation taps when pause gestures are disabled

## Customization Examples

### Custom Configuration

```kotlin
val customConfig = StoriesDefaults(
    slideDurationMs = 5_000L,
    progressColor = Color.Red,
    progressHeight = 6.dp,
    clickToPauseEnabled = false
)

val storiesModel = StoriesModel(
    slides = slides,
    config = customConfig
)
```

### Custom Overlay with Actions

```kotlin
@Composable
fun CustomSlideOverlay(controller: StoriesController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Story Title",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { controller.goPrevious() }) {
                Text("Previous")
            }
            Button(onClick = { controller.goNext() }) {
                Text("Next")
            }
        }
    }
}
```

## Requirements

- **Minimum SDK**: 24 (Android 7.0)
- **Compile SDK**: 36
- **Target SDK (sample app)**: 36
- **Minimum SDK**: 24 (Android 7.0)
- **Gradle Wrapper**: 8.13
- **Android Gradle Plugin (AGP)**: 8.13.1
- **Kotlin**: 2.2.21
- **Jetpack Compose BOM**: 2025.11.00
- **Java**: 17

## Dependency Versions

The versions below are taken from the project's Gradle version catalog (`gradle/libs.versions.toml`) and module build files:

| Component | Version |
|---|---:|
| Gradle Wrapper | `8.13` |
| Android Gradle Plugin | `8.13.1` |
| Kotlin | `2.2.21` |
| Jetpack Compose BOM | `2025.11.00` |
| Glide Compose | `1.0.0-beta08` |
| Landscapist Glide | `1.3.6` |
| AndroidX Core KTX | `1.17.0` |
| AndroidX Lifecycle Runtime KTX | `2.9.4` |
| AndroidX Activity Compose | `1.11.0` (sample app) |
| Java toolchain / bytecode target | `17` |

The library and sample app compile against Android SDK 36. The sample app targets SDK 36; the library's minimum supported Android SDK is 24.

## Sample App

The project includes a sample app demonstrating various usage patterns. Run the sample to see the library in action.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the LICENSE file for details.
