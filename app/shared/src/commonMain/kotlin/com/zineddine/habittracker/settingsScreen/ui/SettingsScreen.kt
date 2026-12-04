package com.zineddine.habittracker.settingsScreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zineddine.habittracker.settingsScreen.ui.MockSettingsData.sampleUiState
import com.zineddine.habittracker.statisticsScreen.ui.sampleTopHabits
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.outlined.*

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

object MockSettingsData {
    val sampleUiState = SettingsUiState(
        isDarkMode = true,
        isDailyReminderEnabled = true,
        reminderTimeText = "08:30 PM",
        confirmBeforeDelete = true,
        syncStatusText = "Offline Mode • Local Storage Active",
        appVersion = "v1.0.0"
    )
}

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    uiState: SettingsUiState = sampleUiState,
    onEvent: (SettingsUiEvent) -> Unit = {},
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = MaterialTheme.shapes.medium
                    )
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = TablerIcons.Outlined.Settings,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "Settings",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = uiState.syncStatusText,
                    fontSize = 13.sp,
                    color = Color(0xFF27C93F),
                    fontWeight = FontWeight.Medium
                )
            }
        }

        item {
            SettingsSectionTitle("Preferences")
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.DarkGray)
            ) {
                Column {
                    SettingsSwitchRow(
                        icon = TablerIcons.Outlined.Moon,
                        title = "Dark Theme",
                        subtitle = "Minimalist dark interface",
                        checked = uiState.isDarkMode,
                        onCheckedChange = { onEvent(SettingsUiEvent.ToggleDarkMode(it)) }
                    )
                    HorizontalDivider(color = Color.Gray.copy(alpha = 0.25f))
                    SettingsSwitchRow(
                        icon = TablerIcons.Outlined.ShieldCheck,
                        title = "Confirm Before Delete",
                        subtitle = "Ask confirmation when removing a habit",
                        checked = uiState.confirmBeforeDelete,
                        onCheckedChange = { onEvent(SettingsUiEvent.ToggleConfirmBeforeDelete(it)) }
                    )
                }
            }
        }

        item {
            SettingsSectionTitle("Notifications")
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.DarkGray)
            ) {
                Column {
                    SettingsSwitchRow(
                        icon = TablerIcons.Outlined.Bell,
                        title = "Daily Reminder",
                        subtitle = "Get reminded to complete today's habits",
                        checked = uiState.isDailyReminderEnabled,
                        onCheckedChange = { onEvent(SettingsUiEvent.ToggleDailyReminder(it)) }
                    )
                    if (uiState.isDailyReminderEnabled) {
                        HorizontalDivider(color = Color.Gray.copy(alpha = 0.25f))
                        SettingsActionRow(
                            icon = TablerIcons.Outlined.Clock,
                            title = "Reminder Time",
                            trailingText = uiState.reminderTimeText,
                            onClick = { onEvent(SettingsUiEvent.ChangeReminderTimeClicked) }
                        )
                    }
                }
            }
        }

        item {
            SettingsSectionTitle("Data & Storage")
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.DarkGray)
            ) {
                Column {
                    SettingsActionRow(
                        icon = TablerIcons.Outlined.DatabaseExport,
                        title = "Export Backup (JSON)",
                        subtitle = "Save a local copy of habits & completions",
                        onClick = { onEvent(SettingsUiEvent.ExportBackupClicked) }
                    )
                    HorizontalDivider(color = Color.Gray.copy(alpha = 0.25f))
                    SettingsActionRow(
                        icon = TablerIcons.Outlined.Trash,
                        title = "Reset All Data",
                        subtitle = "Delete all habits and history permanently",
                        titleColor = Color.Red,
                        iconTint = Color.Red,
                        onClick = { onEvent(SettingsUiEvent.ResetAllDataClicked) }
                    )
                }
            }
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Habit Tracker • ${uiState.appVersion}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
private fun SettingsSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(top = 4.dp)
    )
}

@Composable
private fun SettingsSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF27C93F),
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                color = Color.LightGray,
                fontSize = 12.sp
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.Black,
                checkedTrackColor = Color(0xFF27C93F)
            )
        )
    }
}

@Composable
private fun SettingsActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    trailingText: String? = null,
    titleColor: Color = Color.White,
    iconTint: Color = Color(0xFF27C93F),
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = titleColor,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
        if (trailingText != null) {
            Text(
                text = trailingText,
                color = Color(0xFF27C93F),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        } else {
            Icon(
                imageVector = TablerIcons.Outlined.ChevronRight,
                contentDescription = null,
                tint = Color.LightGray,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}