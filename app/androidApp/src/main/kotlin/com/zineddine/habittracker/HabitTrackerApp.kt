package com.zineddine.habittracker

import android.app.Application
import com.zineddine.habittracker.di.platformModule
import com.zineddine.habittracker.di.sharedModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class HabitTrackerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@HabitTrackerApp)
            modules(platformModule, sharedModule)
        }
    }
}
