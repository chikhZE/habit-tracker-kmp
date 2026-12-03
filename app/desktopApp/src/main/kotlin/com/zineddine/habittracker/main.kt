package com.zineddine.habittracker

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import com.zineddine.habittracker.mainStructure.data.HabitRepoProvider
import com.zineddine.habittracker.mainStructure.data.getHabitDatabase

fun main() = application {
    HabitRepoProvider.initialize {
        val builder = getDesktopDatabaseBuilder()
        val db = getHabitDatabase(builder)
        HabitRepo(db.habitDao())
    }

    Window(
        onCloseRequest = ::exitApplication,
        title = "HabitTracker",
    ) {
        App()
    }
}
