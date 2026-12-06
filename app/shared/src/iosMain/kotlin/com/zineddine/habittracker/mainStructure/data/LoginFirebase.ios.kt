package com.zineddine.habittracker.mainStructure.data

import androidx.compose.runtime.Composable

actual suspend fun signInWithGooglePlatform(context: Any?): Result<UserAccount> {
    return Result.failure(Exception("Google Sign-In is currently supported only on Android."))
}

actual fun getCurrentUser(): UserAccount? = null

actual fun signOutFirebase() {}

@Composable
actual fun rememberPlatformContext(): Any? = null
