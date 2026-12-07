package com.zineddine.habittracker.config

actual object AppConfig {
    actual val PROJECT_ID: String
        get() = System.getenv("HABIT_TRACKER_PROJECT_ID")
            ?: System.getProperty("HABIT_TRACKER_PROJECT_ID")
            ?: "habit-tracker-f9116"

    actual val SERVER_CLIENT_ID: String
        get() = System.getenv("HABIT_TRACKER_SERVER_CLIENT_ID")
            ?: System.getProperty("HABIT_TRACKER_SERVER_CLIENT_ID")
            ?: "148090130454-74hv7e0vuinheid3d69nevlj4cu4fg78.apps.googleusercontent.com"

    actual val FIREBASE_API_KEY: String
        get() = System.getenv("HABIT_TRACKER_FIREBASE_API_KEY")
            ?: System.getProperty("HABIT_TRACKER_FIREBASE_API_KEY")
            ?: "AIzaSyAdt_KgqRXD3J6HjRCG6fTJYMdNK-9fii8"

    actual val FIREBASE_AUTH_DOMAIN: String
        get() = System.getenv("HABIT_TRACKER_FIREBASE_AUTH_DOMAIN")
            ?: System.getProperty("HABIT_TRACKER_FIREBASE_AUTH_DOMAIN")
            ?: "habit-tracker-f9116.firebaseapp.com"

    actual val FIREBASE_STORAGE_BUCKET: String
        get() = System.getenv("HABIT_TRACKER_FIREBASE_STORAGE_BUCKET")
            ?: System.getProperty("HABIT_TRACKER_FIREBASE_STORAGE_BUCKET")
            ?: "habit-tracker-f9116.firebasestorage.app"

    actual val FIREBASE_MESSAGING_SENDER_ID: String
        get() = System.getenv("HABIT_TRACKER_FIREBASE_MESSAGING_SENDER_ID")
            ?: System.getProperty("HABIT_TRACKER_FIREBASE_MESSAGING_SENDER_ID")
            ?: "148090130454"

    actual val FIREBASE_APP_ID: String
        get() = System.getenv("HABIT_TRACKER_FIREBASE_APP_ID")
            ?: System.getProperty("HABIT_TRACKER_FIREBASE_APP_ID")
            ?: "1:148090130454:web:81871c29bdb0349abf6537"

    actual val FIREBASE_MEASUREMENT_ID: String
        get() = System.getenv("HABIT_TRACKER_FIREBASE_MEASUREMENT_ID")
            ?: System.getProperty("HABIT_TRACKER_FIREBASE_MEASUREMENT_ID")
            ?: "G-9QS7RLYX6S"
}
