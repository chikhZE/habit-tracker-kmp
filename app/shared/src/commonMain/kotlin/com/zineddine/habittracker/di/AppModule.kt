package com.zineddine.habittracker.di

import com.zineddine.habittracker.addScreen.ui.AddViewModel
import com.zineddine.habittracker.homeScreen.ui.HomeViewModel
import com.zineddine.habittracker.statisticsScreen.ui.StatisticsViewModel
import com.zineddine.habittracker.settingsScreen.ui.SettingsViewModel
import com.zineddine.habittracker.settingsScreen.data.SettingsRepository
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val sharedModule = module {
    single { HabitRepo(get()) }
    single { SettingsRepository(get()) }
    viewModel { HomeViewModel(get()) }
    viewModel { AddViewModel(get()) }
    viewModel { StatisticsViewModel(get()) }
    viewModel { SettingsViewModel(get(), get()) }
}
