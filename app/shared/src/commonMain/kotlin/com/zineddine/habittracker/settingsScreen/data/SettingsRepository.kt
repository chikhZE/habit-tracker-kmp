package com.zineddine.habittracker.settingsScreen.data

import com.zineddine.habittracker.mainStructure.data.HabitDao
import com.zineddine.habittracker.mainStructure.data.SettingsEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsRepository(
    private val dao: HabitDao
) {

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    val isDarkMode: StateFlow<Boolean> = dao.observeSettings()
        .map { it?.isDarkMode ?: true }
        .catch { emit(true) }
        .stateIn(
            scope = scope,
            started = SharingStarted.Eagerly,
            initialValue = true
        )

    val language: StateFlow<String> = dao.observeSettings()
        .map { it?.language ?: "en" }
        .catch { emit("en") }
        .stateIn(
            scope = scope,
            started = SharingStarted.Eagerly,
            initialValue = "en"
        )

    fun setDarkMode(enabled: Boolean) {
        scope.launch {
            try {
                val current = dao.getSettings() ?: SettingsEntity()
                dao.upsertSettings(current.copy(isDarkMode = enabled))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun setLanguage(lang: String) {
        scope.launch {
            try {
                val current = dao.getSettings() ?: SettingsEntity()
                dao.upsertSettings(current.copy(language = lang))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
