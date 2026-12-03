package com.zineddine.habittracker.mainStructure.data

object HabitRepoProvider {
    private var provider: (() -> HabitRepo)? = null

    fun initialize(factory: () -> HabitRepo) {
        provider = factory
    }

    fun get(): HabitRepo {
        val p = provider ?: error("HabitRepoProvider not initialized. Call HabitRepoProvider.initialize in your application entry point.")
        return p()
    }
}
