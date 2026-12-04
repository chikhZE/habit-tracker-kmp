package com.zineddine.habittracker.di

import com.zineddine.habittracker.getAndroidDatabaseBuilder
import com.zineddine.habittracker.mainStructure.data.DATA_STORE_FILE_NAME
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import com.zineddine.habittracker.mainStructure.data.createDataStore
import com.zineddine.habittracker.mainStructure.data.getHabitDatabase
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val platformModule = module {
    single<HabitDatabase> {
        val builder = getAndroidDatabaseBuilder(androidContext())
        getHabitDatabase(builder)
    }
    single { get<HabitDatabase>().habitDao() }
    single<DataStore<Preferences>> {
        createDataStore {
            androidContext().filesDir.resolve(DATA_STORE_FILE_NAME).absolutePath
        }
    }
}
