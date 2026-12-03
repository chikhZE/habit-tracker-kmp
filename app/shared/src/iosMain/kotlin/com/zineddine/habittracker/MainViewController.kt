package com.zineddine.habittracker

import androidx.compose.ui.window.ComposeUIViewController
import com.zineddine.habittracker.di.platformModule
import com.zineddine.habittracker.di.sharedModule
import org.koin.core.context.startKoin

fun MainViewController() = ComposeUIViewController {
    startKoin {
        modules(platformModule, sharedModule)
    }
    App()
}
