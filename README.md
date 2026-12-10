# Habit Tracker KMP

A cross-platform daily habit tracking and streak-building application built with **Kotlin Multiplatform (KMP)** and **Compose Multiplatform**, sharing core business logic and UI across mobile and desktop platforms.

## Screenshots

| | | |
|:---:|:---:|:---:|
| ![Habit Tracker Screen 1](https://raw.githubusercontent.com/chikhZE/portfolio/main/assets/imgs/habit-app-1.png) | ![Habit Tracker Screen 2](https://raw.githubusercontent.com/chikhZE/portfolio/main/assets/imgs/habit-app-2.png) | ![Habit Tracker Screen 3](https://raw.githubusercontent.com/chikhZE/portfolio/main/assets/imgs/habit-app-3.png) |
| ![Habit Tracker Screen 4](https://raw.githubusercontent.com/chikhZE/portfolio/main/assets/imgs/habit-app-4.png) | ![Habit Tracker Screen 5](https://raw.githubusercontent.com/chikhZE/portfolio/main/assets/imgs/habit-app-5.png) | ![Habit Tracker Screen 6](https://raw.githubusercontent.com/chikhZE/portfolio/main/assets/imgs/habit-app-6.png) |
| ![Habit Tracker Screen 7](https://raw.githubusercontent.com/chikhZE/portfolio/main/assets/imgs/habit-app-7.png) | | |

## Supported Platforms
- **Android** (`.apk` release & Google Play Store)
- **Desktop** (Windows `.exe` installer & Linux packages)
- **iOS** (Shared Kotlin Multiplatform codebase)

## Key Features
- **Daily Habit Tracking & Streaks:** Create, manage, and check off daily habits while tracking `Current Streak` and `Longest Streak` metrics.
- **Performance Statistics:** Visual overview featuring `Overall Adherence %`, `Total Completions`, streak summaries, and top-performing habits.
- **Multi-Language & Theme Support:** Built-in localization (English, Arabic, and French), dark theme support, and custom vector icons (`Tabler Icons`).
- **Daily Reminders:** Configurable local notifications to help users stay consistent with their routines.
- **Authentication & Cloud Sync:** Google Sign-In integration with per-user data isolation via Firebase.
- **AdMob Integration:** Rewarded ads support on mobile to keep the app free.

## Tech Stack & Architecture
- **Language & UI:** Kotlin, Kotlin Multiplatform (KMP), Compose Multiplatform
- **Local Persistence:** Room 3 (Offline-First)
- **Backend & Auth:** Firebase Authentication & Cloud Firestore
- **Monetization:** Google AdMob
- **Architecture:** MVVM, Clean Architecture, Repository Pattern (Single Source of Truth)
