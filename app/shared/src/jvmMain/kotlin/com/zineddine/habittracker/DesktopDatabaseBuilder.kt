package com.zineddine.habittracker

import androidx.room.Room
import androidx.room.RoomDatabase
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import com.zineddine.habittracker.mainStructure.data.HabitDatabaseConstructor
import java.io.File

fun getDesktopDatabaseBuilder(): RoomDatabase.Builder<HabitDatabase> {
    val userHome = System.getProperty("user.home") ?: "."
    val appData = System.getenv("APPDATA")
    val parentDir = if (!appData.isNullOrBlank()) File(appData) else File(userHome)
    val appDir = File(parentDir, "HabitTracker")
    try {
        if (!appDir.exists()) {
            appDir.mkdirs()
        }
    } catch (_: Exception) {
        // Fallback if system directory creation fails
    }
    val dbFile = if (appDir.exists() && appDir.canWrite()) {
        File(appDir, "habits.db")
    } else {
        File(userHome, "habits.db")
    }
    return Room.databaseBuilder<HabitDatabase>(
        name = dbFile.absolutePath,
        factory = { HabitDatabaseConstructor.initialize() }
    )
}
