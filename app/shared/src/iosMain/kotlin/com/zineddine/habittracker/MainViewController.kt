package com.zineddine.habittracker

import androidx.compose.ui.window.ComposeUIViewController
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import com.zineddine.habittracker.mainStructure.data.HabitRepoProvider
import com.zineddine.habittracker.mainStructure.data.getHabitDatabase

fun MainViewController() = ComposeUIViewController {
    HabitRepoProvider.initialize {
        val builder = getIosDatabaseBuilder()
        val db = getHabitDatabase(builder)
        HabitRepo(db.habitDao())
    }
    App()
}
