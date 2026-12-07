package com.zineddine.habittracker.config

@Suppress("KotlinNoActualForExpect")
expect object AppConfig {
    val PROJECT_ID: String
    val SERVER_CLIENT_ID: String
    val FIREBASE_API_KEY: String
    val FIREBASE_AUTH_DOMAIN: String
    val FIREBASE_STORAGE_BUCKET: String
    val FIREBASE_MESSAGING_SENDER_ID: String
    val FIREBASE_APP_ID: String
    val FIREBASE_MEASUREMENT_ID: String
}
