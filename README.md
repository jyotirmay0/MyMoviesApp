# 🎬 Movie & TV Show Discovery App

A modern Android app built with **Jetpack Compose** to discover movies and TV shows using the Watchmode API.

## ✨ Features

- 📱 Beautiful Material 3 UI with dark/light theme support
- 🎥 Browse Movies and TV Shows with tabs
- 🖼️ High-quality poster images from Watchmode
- ⭐ Ratings and release dates
- 📖 Detailed view with plot overview
- ⚡ Fast parallel API calls using RxKotlin
- 💾 Shimmer loading effects
- 🏗️ Clean MVVM architecture

## 🛠️ Tech Stack

- **Jetpack Compose** - Modern UI toolkit
- **Retrofit** - REST API client
- **RxKotlin/RxJava3** - Reactive programming with `Single.zip()` for parallel calls
- **Koin** - Dependency injection
- **Coil** - Image loading
- **Navigation Compose** - Screen navigation
- **Material 3** - Design system



## 🚀 Setup

### 1. Clone the repository
```bash
git clone <your-repo-url>
cd movie-tv-app
```

### 2. Get Watchmode API Key
- Sign up at [Watchmode API](https://api.watchmode.com/)
- Get your free API key

### 3. Add API Key
Open `data/repository/MediaRepository.kt` and replace:
```kotlin
private val watchmodeApiKey = "YOUR_WATCHMODE_API_KEY"
```

### 4. Build and Run
```bash
./gradlew build
```


## 🔥 Key Features Implementation

### Parallel API Calls with Batch Processing
```kotlin
// Fetch 20 items in 2 batches of 10, running simultaneously
Single.zip(
    fetchWatchmodeDetailsBatch(batch1),  // 10 items in parallel
    fetchWatchmodeDetailsBatch(batch2)   // 10 items in parallel
) { results1, results2 ->
    results1 + results2
}
```

### Image Loading
- Uses Watchmode's details API to get poster URLs
- Displays images with Coil library
- Graceful fallback for missing posters

## 📱 Screens

### Home Screen
- Tab navigation (Movies / TV Shows)
- Grid layout with poster cards
- Shimmer loading effect
- Pull-to-refresh capability

### Details Screen
- Full poster display
- Rating and release date
- Plot overview
- Add to watchlist button

## 🎨 UI Components

- **ShimmerEffect** - Custom loading animation
- **MediaCard** - Reusable movie/TV card
- **Responsive Grid** - 2-column layout
- **Gradient Overlays** - Beautiful visual effects




---

**Made with ❤️ using Jetpack Compose**
