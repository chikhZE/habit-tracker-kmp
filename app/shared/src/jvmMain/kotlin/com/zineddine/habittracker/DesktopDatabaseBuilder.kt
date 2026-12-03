package com.zineddine.habittracker

import androidx.room.Room
import androidx.room.RoomDatabase
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import java.io.File

fun getDesktopDatabaseBuilder(): RoomDatabase.Builder<HabitDatabase> {
    val appDir = File(System.getProperty("user.home"), ".habit_tracker")
    if (!appDir.exists()) {
        appDir.mkdirs()
    }
    val dbFile = File(appDir, "habits.db")
    return Room.databaseBuilder<HabitDatabase>(
        name = dbFile.absolutePath
    )
}
