package com.zineddine.habittracker

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.zineddine.habittracker.di.platformModule
import com.zineddine.habittracker.di.sharedModule
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin

fun main() {
    if (GlobalContext.getOrNull() == null) {
        startKoin {
            modules(platformModule, sharedModule)
        }
    }

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "HabitTracker",
        ) {
            App()
        }
    }
}
