package com.zineddine.habittracker.settingsScreen.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import com.zineddine.habittracker.mainStructure.data.CloudSyncClient
import com.zineddine.habittracker.mainStructure.data.HabitSyncItem
import com.zineddine.habittracker.mainStructure.data.CompletionSyncItem
import com.zineddine.habittracker.mainStructure.data.getCurrentUser
import com.zineddine.habittracker.mainStructure.data.HabitEntity
import com.zineddine.habittracker.mainStructure.data.HabitCompletionEntity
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
    val appVersion: String = "v1.0.9",
    val language: String = "en",
    val supporters: Int = 0,
    val showThanksDialog: Boolean = false,
)

sealed interface SettingsUiEvent {
    data class ToggleDarkMode(val enabled: Boolean) : SettingsUiEvent
    data class ToggleDailyReminder(val enabled: Boolean) : SettingsUiEvent
    data class ToggleConfirmBeforeDelete(val enabled: Boolean) : SettingsUiEvent
    data class ChangeLanguage(val lang: String) : SettingsUiEvent
    data object ResetAllDataClicked : SettingsUiEvent
    data object SyncDataClicked : SettingsUiEvent
    data object PullDataClicked : SettingsUiEvent
    data object AdWatched : SettingsUiEvent
    data object DismissThanksDialog : SettingsUiEvent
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
        viewModelScope.launch {
            val client = CloudSyncClient()
            val supporters = client.getSupporters()
            _uiState.update { it.copy(supporters = supporters) }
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

            is SettingsUiEvent.SyncDataClicked -> {
                viewModelScope.launch {
                    val user = getCurrentUser()
                    if (user != null) {
                        try {
                            val habits = repository.getAllHabits().map {
                                HabitSyncItem(
                                    id = it.id,
                                    name = it.name,
                                    iconKey = it.iconKey,
                                    createdDateEpochDays = it.createdDateEpochDays
                                )
                            }
                            val completions = repository.getAllCompletions().map {
                                CompletionSyncItem(
                                    habitId = it.habitId,
                                    epochDay = it.completedDateEpochDays
                                )
                            }
                            val client = CloudSyncClient()
                            val result = client.uploadData(user.uid, user.idToken ?: "", habits, completions)
                            if (result.isSuccess) {
                                _uiState.update { it.copy(syncStatusText = "Synced to Firestore successfully") }
                            } else {
                                _uiState.update { it.copy(syncStatusText = "Sync failed") }
                            }
                        } catch (e: Exception) {
                            _uiState.update { it.copy(syncStatusText = "Sync error: ${e.message}") }
                        }
                    }
                }
            }

            is SettingsUiEvent.PullDataClicked -> {
                viewModelScope.launch {
                    val user = getCurrentUser()
                    if (user != null) {
                        try {
                            val client = CloudSyncClient()
                            val result = client.downloadData(user.uid, user.idToken ?: "")
                            val bundle = result.getOrNull()
                            if (bundle != null) {
                                repository.clearAllData()
                                bundle.habits.forEach { h ->
                                    repository.insertHabitExternal(
                                        HabitEntity(
                                            id = h.id,
                                            name = h.name,
                                            iconKey = h.iconKey,
                                            createdDateEpochDays = h.createdDateEpochDays
                                        )
                                    )
                                }
                                bundle.completions.forEach { c ->
                                    repository.insertCompletionExternal(
                                        HabitCompletionEntity(
                                            id = "${c.habitId}_${c.epochDay}",
                                            habitId = c.habitId,
                                            completedDateEpochDays = c.epochDay
                                        )
                                    )
                                }
                                _uiState.update { it.copy(syncStatusText = "Data pulled from Firestore successfully") }
                            } else {
                                _uiState.update { it.copy(syncStatusText = "No cloud data found") }
                            }
                        } catch (e: Exception) {
                            _uiState.update { it.copy(syncStatusText = "Pull error: ${e.message}") }
                        }
                    }
                }
            }

            is SettingsUiEvent.AdWatched -> {
                viewModelScope.launch {
                    val client = CloudSyncClient()
                    client.incrementSupporters()
                    val updatedSupporters = client.getSupporters()
                    _uiState.update { it.copy(supporters = updatedSupporters, showThanksDialog = true) }
                }
            }

            is SettingsUiEvent.DismissThanksDialog -> {
                _uiState.update { it.copy(showThanksDialog = false) }
            }
        }
    }
}
