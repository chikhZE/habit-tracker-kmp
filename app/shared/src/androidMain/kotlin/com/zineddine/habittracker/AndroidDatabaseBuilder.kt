package com.zineddine.habittracker

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import com.zineddine.habittracker.mainStructure.data.HabitDatabaseConstructor

fun getAndroidDatabaseBuilder(context: Context): RoomDatabase.Builder<HabitDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath("habits.db")
    return Room.databaseBuilder<HabitDatabase>(
        context = appContext,
        name = dbFile.absolutePath,
        factory = { HabitDatabaseConstructor.initialize() }
    )
}
