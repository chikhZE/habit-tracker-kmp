package com.zineddine.habittracker.settingsScreen.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SettingsUiState(
    val isDarkMode: Boolean = true,
    val isDailyReminderEnabled: Boolean = true,
    val reminderTimeText: String = "08:00 PM",
    val confirmBeforeDelete: Boolean = true,
    val syncStatusText: String = "Offline Mode (Local SQLite)",
    val appVersion: String = "v1.0.0"
)

sealed interface SettingsUiEvent {
    data class ToggleDarkMode(val enabled: Boolean) : SettingsUiEvent
    data class ToggleDailyReminder(val enabled: Boolean) : SettingsUiEvent
    data object ChangeReminderTimeClicked : SettingsUiEvent
    data class ToggleConfirmBeforeDelete(val enabled: Boolean) : SettingsUiEvent
    data object ExportBackupClicked : SettingsUiEvent
    data object ResetAllDataClicked : SettingsUiEvent
}

class SettingsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    fun onEvent(event: SettingsUiEvent) {
        when (event) {
            is SettingsUiEvent.ToggleDarkMode -> {
                _uiState.update { it.copy(isDarkMode = event.enabled) }
            }

            is SettingsUiEvent.ToggleDailyReminder -> {
                _uiState.update { it.copy(isDailyReminderEnabled = event.enabled) }
            }

            is SettingsUiEvent.ToggleConfirmBeforeDelete -> {
                _uiState.update { it.copy(confirmBeforeDelete = event.enabled) }
            }

            is SettingsUiEvent.ChangeReminderTimeClicked -> {
                // لاحقاً: فتح منتقي الوقت وتحديث reminderTimeText
            }

            is SettingsUiEvent.ExportBackupClicked -> {
                // لاحقاً: تصدير بيانات العادات والإنجازات إلى JSON
            }

            is SettingsUiEvent.ResetAllDataClicked -> {
                // لاحقاً: حذف كل العادات والإنجازات عبر Repository / DAO
            }
        }
    }
}