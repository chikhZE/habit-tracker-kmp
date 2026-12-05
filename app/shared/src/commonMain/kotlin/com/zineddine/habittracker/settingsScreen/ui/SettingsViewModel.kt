package com.zineddine.habittracker.settingsScreen.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SettingsUiState(
    val isDarkMode: Boolean = true,
    val isDailyReminderEnabled: Boolean = true,
    val reminderTimeText: String = "08:00 PM",
    val confirmBeforeDelete: Boolean = true,
    val syncStatusText: String = "Offline Mode (Local SQLite)",
    val appVersion: String = "v1.0.2",
    val language: String = "en"
)

sealed interface SettingsUiEvent {
    data class ToggleDarkMode(val enabled: Boolean) : SettingsUiEvent
    data class ToggleDailyReminder(val enabled: Boolean) : SettingsUiEvent
    data class ToggleConfirmBeforeDelete(val enabled: Boolean) : SettingsUiEvent
    data class ChangeLanguage(val lang: String) : SettingsUiEvent
    data object ResetAllDataClicked : SettingsUiEvent
}

class SettingsViewModel(
    private val repository: HabitRepo,
    private val settingsRepository: com.zineddine.habittracker.settingsScreen.data.SettingsRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        SettingsUiState(
            isDarkMode = settingsRepository.isDarkMode.value,
            language = settingsRepository.language.value
        )
    )
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            settingsRepository.isDarkMode.collect { darkMode ->
                _uiState.update { it.copy(isDarkMode = darkMode) }
            }
        }
        viewModelScope.launch {
            settingsRepository.language.collect { lang ->
                _uiState.update { it.copy(language = lang) }
            }
        }
    }

    fun onEvent(event: SettingsUiEvent) {
        when (event) {
            is SettingsUiEvent.ToggleDarkMode -> {
                settingsRepository.setDarkMode(event.enabled)
                _uiState.update { it.copy(isDarkMode = event.enabled) }
            }

            is SettingsUiEvent.ToggleDailyReminder -> {
                _uiState.update { it.copy(isDailyReminderEnabled = event.enabled) }
            }

            is SettingsUiEvent.ToggleConfirmBeforeDelete -> {
                _uiState.update { it.copy(confirmBeforeDelete = event.enabled) }
            }

            is SettingsUiEvent.ChangeLanguage -> {
                settingsRepository.setLanguage(event.lang)
                _uiState.update { it.copy(language = event.lang) }
            }

            is SettingsUiEvent.ResetAllDataClicked -> {
                viewModelScope.launch {
                    repository.clearAllData()
                }
            }
        }
    }
}
