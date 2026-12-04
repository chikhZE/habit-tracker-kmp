package com.zineddine.habittracker.di

import com.zineddine.habittracker.getIosDatabaseBuilder
import com.zineddine.habittracker.mainStructure.data.DATA_STORE_FILE_NAME
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import com.zineddine.habittracker.mainStructure.data.createDataStore
import com.zineddine.habittracker.mainStructure.data.getHabitDatabase
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import org.koin.dsl.module
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

val platformModule = module {
    single<HabitDatabase> {
        val builder = getIosDatabaseBuilder()
        getHabitDatabase(builder)
    }
    single { get<HabitDatabase>().habitDao() }
    @OptIn(ExperimentalForeignApi::class)
    single<DataStore<Preferences>> {
        createDataStore {
            val documentDirectory = NSFileManager.defaultManager.URLForDirectory(
                directory = NSDocumentDirectory,
                inDomain = NSUserDomainMask,
                appropriateForURL = null,
                create = false,
                error = null
            )
            requireNotNull(documentDirectory?.path) + "/" + DATA_STORE_FILE_NAME
        }
    }
}
