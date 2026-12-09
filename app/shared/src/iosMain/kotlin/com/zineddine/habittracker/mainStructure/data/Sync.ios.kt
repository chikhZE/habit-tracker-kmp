package com.zineddine.habittracker.mainStructure.data

actual class CloudSyncClient actual constructor() {
    actual suspend fun ensureUserProfile(
        userId: String,
        email: String?,
        authToken: String
    ): Result<Unit> = Result.success(Unit)

    actual suspend fun uploadData(
        userId: String,
        authToken: String,
        habits: List<HabitSyncItem>,
        completions: List<CompletionSyncItem>
    ): Result<Long> = Result.success(0L)

    actual suspend fun downloadData(
        userId: String,
        authToken: String
    ): Result<CloudSyncBundle?> = Result.success(null)

    actual suspend fun getSupporters(): Int = 0

    actual suspend fun incrementSupporters() {}
}
