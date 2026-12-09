package com.zineddine.habittracker.mainStructure.data

import kotlinx.serialization.Serializable

@Serializable
data class HabitSyncItem(
    val id: String = "",
    val name: String = "",
    val iconKey: Int = 0,
    val createdDateEpochDays: Int = 0
)

@Serializable
data class CompletionSyncItem(
    val habitId: String = "",
    val epochDay: Int = 0
)

data class CloudSyncBundle(
    val habits: List<HabitSyncItem>,
    val completions: List<CompletionSyncItem>,
    val syncedAtMillis: Long
)

expect class CloudSyncClient() {
    suspend fun ensureUserProfile(
        userId: String,
        email: String?,
        authToken: String
    ): Result<Unit>

    suspend fun uploadData(
        userId: String,
        authToken: String,
        habits: List<HabitSyncItem>,
        completions: List<CompletionSyncItem>
    ): Result<Long>

    suspend fun downloadData(
        userId: String,
        authToken: String
    ): Result<CloudSyncBundle?>

    suspend fun getSupporters() : Int

    suspend fun incrementSupporters()
}
