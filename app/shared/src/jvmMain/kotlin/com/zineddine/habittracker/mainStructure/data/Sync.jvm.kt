package com.zineddine.habittracker.mainStructure.data

import com.zineddine.habittracker.config.AppConfig
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.json.*
import kotlin.time.Clock

actual class CloudSyncClient actual constructor() {
    private val projectId = AppConfig.PROJECT_ID
    private val client = HttpClient(CIO)

    private fun HttpRequestBuilder.attachAuthHeader(authToken: String) {
        if (authToken.isNotBlank()) {
            bearerAuth(authToken)
        }
    }

    actual suspend fun ensureUserProfile(
        userId: String,
        email: String?,
        authToken: String
    ): Result<Unit> = runCatching {
        val nowMillis = Clock.System.now().toEpochMilliseconds()
        val url = "https://firestore.googleapis.com/v1/projects/$projectId/databases/(default)/documents/users/$userId"

        val fields = buildJsonObject {
            put("userId", buildJsonObject { put("stringValue", userId) })
            put("lastLoginMillis", buildJsonObject { put("integerValue", nowMillis.toString()) })
            if (!email.isNullOrBlank()) {
                put("email", buildJsonObject { put("stringValue", email) })
            }
        }
        val bodyObj = buildJsonObject { put("fields", fields) }

        val response = client.patch(url) {
            attachAuthHeader(authToken)
            parameter("updateMask.fieldPaths", "userId")
            parameter("updateMask.fieldPaths", "lastLoginMillis")
            if (!email.isNullOrBlank()) {
                parameter("updateMask.fieldPaths", "email")
            }
            contentType(ContentType.Application.Json)
            setBody(bodyObj.toString())
        }
        if (!response.status.isSuccess()) {
            throw Exception("Failed to ensure user profile: ${response.bodyAsText()}")
        }
    }

    actual suspend fun uploadData(
        userId: String,
        authToken: String,
        habits: List<HabitSyncItem>,
        completions: List<CompletionSyncItem>
    ): Result<Long> = runCatching {
        val syncedAt = Clock.System.now().toEpochMilliseconds()
        val baseUri = "https://firestore.googleapis.com/v1/projects/$projectId/databases/(default)/documents/users/$userId"

        val userBody = buildJsonObject {
            put("fields", buildJsonObject {
                put("lastSyncedAtMillis", buildJsonObject { put("integerValue", syncedAt.toString()) })
            })
        }
        client.patch(baseUri) {
            attachAuthHeader(authToken)
            parameter("updateMask.fieldPaths", "lastSyncedAtMillis")
            contentType(ContentType.Application.Json)
            setBody(userBody.toString())
        }

        for (habit in habits) {
            val habitUrl = "$baseUri/habits/${habit.id}"
            val habitFields = buildJsonObject {
                put("id", buildJsonObject { put("stringValue", habit.id) })
                put("name", buildJsonObject { put("stringValue", habit.name) })
                put("iconKey", buildJsonObject { put("integerValue", habit.iconKey.toString()) })
                put("createdDateEpochDays", buildJsonObject { put("integerValue", habit.createdDateEpochDays.toString()) })
            }
            client.patch(habitUrl) {
                attachAuthHeader(authToken)
                contentType(ContentType.Application.Json)
                setBody(buildJsonObject { put("fields", habitFields) }.toString())
            }
        }

        for (comp in completions) {
            val docId = "${comp.habitId}_${comp.epochDay}"
            val compUrl = "$baseUri/completions/$docId"
            val compFields = buildJsonObject {
                put("habitId", buildJsonObject { put("stringValue", comp.habitId) })
                put("epochDay", buildJsonObject { put("integerValue", comp.epochDay.toString()) })
            }
            client.patch(compUrl) {
                attachAuthHeader(authToken)
                contentType(ContentType.Application.Json)
                setBody(buildJsonObject { put("fields", compFields) }.toString())
            }
        }

        syncedAt
    }

    actual suspend fun downloadData(
        userId: String,
        authToken: String
    ): Result<CloudSyncBundle?> = runCatching {
        val userUrl = "https://firestore.googleapis.com/v1/projects/$projectId/databases/(default)/documents/users/$userId"
        val userResp = client.get(userUrl) {
            attachAuthHeader(authToken)
        }
        if (userResp.status == HttpStatusCode.NotFound) return@runCatching null
        if (!userResp.status.isSuccess()) {
            throw Exception("Failed to get user doc: ${userResp.bodyAsText()}")
        }

        val userJson = Json.parseToJsonElement(userResp.bodyAsText()).jsonObject
        val fields = userJson["fields"]?.jsonObject
        val lastSynced = fields?.get("lastSyncedAtMillis")?.jsonObject?.get("integerValue")?.toString()?.replace("\"", "")?.toLongOrNull() ?: 0L

        val habitsUrl = "https://firestore.googleapis.com/v1/projects/$projectId/databases/(default)/documents/users/$userId/habits"
        val habitsResp = client.get(habitsUrl) {
            attachAuthHeader(authToken)
        }
        val habits = mutableListOf<HabitSyncItem>()
        if (habitsResp.status.isSuccess()) {
            val habitListJson = Json.parseToJsonElement(habitsResp.bodyAsText()).jsonObject
            val documents = habitListJson["documents"]?.jsonArray.orEmpty()
            for (doc in documents) {
                val docObj = doc.jsonObject
                val f = docObj["fields"]?.jsonObject ?: continue
                val id = f["id"]?.jsonObject?.get("stringValue")?.jsonPrimitive?.content ?: ""
                val name = f["name"]?.jsonObject?.get("stringValue")?.jsonPrimitive?.content ?: ""
                val iconKey = f["iconKey"]?.jsonObject?.get("integerValue")?.jsonPrimitive?.content?.toInt() ?: 0
                val createdDateEpochDays = f["createdDateEpochDays"]?.jsonObject?.get("integerValue")?.jsonPrimitive?.content?.toInt() ?: 0
                habits.add(HabitSyncItem(id, name, iconKey, createdDateEpochDays))
            }
        }

        val compsUrl = "https://firestore.googleapis.com/v1/projects/$projectId/databases/(default)/documents/users/$userId/completions"
        val compsResp = client.get(compsUrl) {
            attachAuthHeader(authToken)
        }
        val completions = mutableListOf<CompletionSyncItem>()
        if (compsResp.status.isSuccess()) {
            val compListJson = Json.parseToJsonElement(compsResp.bodyAsText()).jsonObject
            val documents = compListJson["documents"]?.jsonArray.orEmpty()
            for (doc in documents) {
                val docObj = doc.jsonObject
                val f = docObj["fields"]?.jsonObject ?: continue
                val habitId = f["habitId"]?.jsonObject?.get("stringValue")?.jsonPrimitive?.content ?: ""
                val epochDay = f["epochDay"]?.jsonObject?.get("integerValue")?.jsonPrimitive?.content?.toInt() ?: 0
                completions.add(CompletionSyncItem(habitId, epochDay))
            }
        }

        CloudSyncBundle(
            habits = habits,
            completions = completions,
            syncedAtMillis = lastSynced
        )
    }

    actual suspend fun getSupporters(): Int = runCatching {
        val url = "https://firestore.googleapis.com/v1/projects/$projectId/databases/(default)/documents/settings/general"
        val response = client.get(url)
        if (!response.status.isSuccess()) return@runCatching 0
        val json = Json.parseToJsonElement(response.bodyAsText()).jsonObject
        val fields = json["fields"]?.jsonObject
        val adsWatched = fields?.get("ads_watched")?.jsonObject
        adsWatched?.get("integerValue")?.jsonPrimitive?.content?.toIntOrNull()
            ?: adsWatched?.get("doubleValue")?.jsonPrimitive?.content?.toIntOrNull()
            ?: 0
    }.getOrDefault(0)

    actual suspend fun incrementSupporters() {
        runCatching {
            val url = "https://firestore.googleapis.com/v1/projects/$projectId/databases/(default)/documents/settings/general"
            val response = client.get(url)
            val current = if (response.status.isSuccess()) {
                val json = Json.parseToJsonElement(response.bodyAsText()).jsonObject
                val fields = json["fields"]?.jsonObject
                val adsWatched = fields?.get("ads_watched")?.jsonObject
                adsWatched?.get("integerValue")?.jsonPrimitive?.content?.toLongOrNull()
                    ?: adsWatched?.get("doubleValue")?.jsonPrimitive?.content?.toLongOrNull()
                    ?: 0L
            } else {
                0L
            }
            val newCount = current + 1
            val body = buildJsonObject {
                put("fields", buildJsonObject {
                    put("ads_watched", buildJsonObject { put("integerValue", newCount.toString()) })
                })
            }
            client.patch(url) {
                parameter("updateMask.fieldPaths", "ads_watched")
                contentType(ContentType.Application.Json)
                setBody(body.toString())
            }
        }
    }
}
