package com.zineddine.habittracker.mainStructure.data

import androidx.compose.runtime.Composable

data class UserAccount(
    val uid: String,
    val displayName: String?,
    val email: String?,
    val photoUrl: String?,
    val idToken: String? = null
)

expect suspend fun signInWithGooglePlatform(context: Any? = null): Result<UserAccount>
expect fun getCurrentUser(): UserAccount?
expect fun signOutFirebase()

@Composable
expect fun rememberPlatformContext(): Any?
