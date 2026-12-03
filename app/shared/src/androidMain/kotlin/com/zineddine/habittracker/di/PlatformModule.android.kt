package com.zineddine.habittracker.di

import com.zineddine.habittracker.getAndroidDatabaseBuilder
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import com.zineddine.habittracker.mainStructure.data.getHabitDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val platformModule = module {
    single<HabitDatabase> {
        val builder = getAndroidDatabaseBuilder(androidContext())
        getHabitDatabase(builder)
    }
    single { get<HabitDatabase>().habitDao() }
}
