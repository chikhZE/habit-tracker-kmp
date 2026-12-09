package com.zineddine.habittracker.mainStructure.data

import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await
import kotlin.time.Clock

actual class CloudSyncClient actual constructor() {

    private val db = FirebaseFirestore.getInstance()

    actual suspend fun uploadData(
        userId: String,
        authToken: String,
        habits: List<HabitSyncItem>,
        completions: List<CompletionSyncItem>
    ): Result<Long> = runCatching {
        val userDocRef = db.collection("users").document(userId)
        val habitsRef = userDocRef.collection("habits")
        val completionsRef = userDocRef.collection("completions")

        val batch = db.batch()

        habits.forEach { habit ->
            val docRef = habitsRef.document(habit.id)
            batch.set(docRef, habit)
        }

        completions.forEach { completion ->
            val docId = "${completion.habitId}_${completion.epochDay}"
            val docRef = completionsRef.document(docId)
            batch.set(docRef, completion)
        }

        val syncedAt = Clock.System.now().toEpochMilliseconds()
        batch.set(userDocRef, mapOf("lastSyncedAtMillis" to syncedAt), SetOptions.merge())

        batch.commit().await()
        syncedAt
    }

    actual suspend fun downloadData(
        userId: String,
        authToken: String
    ): Result<CloudSyncBundle?> = runCatching {
        val userDoc = db.collection("users").document(userId).get().await()
        if (!userDoc.exists()) return@runCatching null

        val lastSynced = userDoc.getLong("lastSyncedAtMillis") ?: 0L

        val habitsSnapshot = db.collection("users").document(userId).collection("habits").get().await()
        val habits = habitsSnapshot.documents.mapNotNull { doc ->
            doc.toObject(HabitSyncItem::class.java)
        }

        val completionsSnapshot = db.collection("users").document(userId).collection("completions").get().await()
        val completions = completionsSnapshot.documents.mapNotNull { doc ->
            doc.toObject(CompletionSyncItem::class.java)
        }

        CloudSyncBundle(
            habits = habits,
            completions = completions,
            syncedAtMillis = lastSynced
        )
    }

    actual suspend fun ensureUserProfile(
        userId: String,
        email: String?,
        authToken: String
    ): Result<Unit> = runCatching {
        val nowMillis = Clock.System.now().toEpochMilliseconds()

        val profileData = buildMap<String, Any> {
            put("userId", userId)
            put("lastLoginMillis", nowMillis)
            if (!email.isNullOrBlank()) {
                put("email", email)
            }
        }

        db.collection("users")
            .document(userId)
            .set(profileData, SetOptions.merge())
            .await()
    }

    actual suspend fun getSupporters(): Int {
        return try {
            val doc = db.collection("settings").document("general").get().await()
            val supporters = doc.getLong("ads_watched")?.toInt()
                ?: doc.getDouble("ads_watched")?.toInt()
                ?: 0
            supporters
        } catch (_: Exception) {
            0
        }
    }

    actual suspend fun incrementSupporters() {
        try {
            val docRef = db.collection("settings").document("general")
            db.runTransaction { transaction ->
                val snapshot = transaction.get(docRef)
                val currentCount = snapshot.getLong("ads_watched") ?: 0L
                transaction.update(docRef, "ads_watched", currentCount + 1)
            }.await()
        } catch (_: Exception) {}
    }
}
