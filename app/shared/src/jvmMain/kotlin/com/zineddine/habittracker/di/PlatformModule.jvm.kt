package com.zineddine.habittracker.di

import com.zineddine.habittracker.getDesktopDatabaseBuilder
import com.zineddine.habittracker.mainStructure.data.DATA_STORE_FILE_NAME
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import com.zineddine.habittracker.mainStructure.data.createDataStore
import com.zineddine.habittracker.mainStructure.data.getHabitDatabase
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import org.koin.dsl.module

val platformModule = module {
    single<HabitDatabase> {
        val builder = getDesktopDatabaseBuilder()
        getHabitDatabase(builder)
    }
    single { get<HabitDatabase>().habitDao() }
    single<DataStore<Preferences>> {
        createDataStore {
            val appDir = java.io.File(System.getProperty("user.home"), ".habit_tracker")
            if (!appDir.exists()) appDir.mkdirs()
            java.io.File(appDir, DATA_STORE_FILE_NAME).absolutePath
        }
    }
}
