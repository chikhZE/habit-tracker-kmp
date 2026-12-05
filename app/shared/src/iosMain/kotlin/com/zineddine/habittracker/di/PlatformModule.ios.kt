package com.zineddine.habittracker.di

import com.zineddine.habittracker.getIosDatabaseBuilder
import com.zineddine.habittracker.mainStructure.data.HabitDatabase
import com.zineddine.habittracker.mainStructure.data.getHabitDatabase
import org.koin.dsl.module

val platformModule = module {
    single<HabitDatabase> {
        val builder = getIosDatabaseBuilder()
        getHabitDatabase(builder)
    }
    single { get<HabitDatabase>().habitDao() }
}
