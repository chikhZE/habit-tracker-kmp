package com.zineddine.habittracker

import androidx.room.Room
import androidx.room.RoomDatabase
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import java.io.File

fun getDesktopDatabaseBuilder(): RoomDatabase.Builder<HabitDatabase> {
    val appData = System.getenv("APPDATA") ?: System.getProperty("user.home")
    val appDir = File(appData, "HabitTracker")
    if (!appDir.exists()) {
        appDir.mkdirs()
    }
    val dbFile = File(appDir, "habits.db")
    return Room.databaseBuilder<HabitDatabase>(
        name = dbFile.absolutePath
    )
}
