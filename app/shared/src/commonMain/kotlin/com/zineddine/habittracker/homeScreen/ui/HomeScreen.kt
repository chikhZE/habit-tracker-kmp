package com.zineddine.habittracker.homeScreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.viewmodel.koinViewModel
import com.zineddine.habittracker.mainStructure.data.getColorFromNum
import com.zineddine.habittracker.mainStructure.data.habitIcons
import com.zineddine.habittracker.mainStructure.ui.LocalAppStrings
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.outlined.Trash


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel<HomeViewModel>()
) {
    val uiState by viewModel.uiState.collectAsState()
    val strings = LocalAppStrings.current
    var habitToDeleteId by remember { mutableStateOf<String?>(null) }

    if (habitToDeleteId != null) {
        AlertDialog(
            onDismissRequest = { habitToDeleteId = null },
            title = { Text(strings.deleteHabitTitle) },
            text = { Text(strings.deleteHabitMessage) },
            confirmButton = {
                TextButton(
                    onClick = {
                        habitToDeleteId?.let { id ->
                            viewModel.onEvent(HabitsUiEvent.DeleteHabit(id))
                        }
                        habitToDeleteId = null
                    }
                ) {
                    Text(strings.delete, color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { habitToDeleteId = null }) {
                    Text(strings.cancel)
                }
            }
        )
    }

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
                        MaterialTheme.colorScheme.primary,
                        shape = MaterialTheme.shapes.medium
                    )
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if(uiState.totalCount > 0) "${uiState.progressPercentage}%" else strings.noHabits,
                    fontSize = if(uiState.totalCount > 0) 60.sp else 24.sp,
                    color = getColorFromNum(uiState.progressPercentage),
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "${uiState.completedCount}/${uiState.totalCount} ${strings.habitCompleted}",
                    color = Color.White
                )
            }
        }

        items(uiState.habits) { habit ->
            HabitCard(
                habit.name,
                habit.iconKey,
                habit.isCompletedToday,
                onDelete = {
                    habitToDeleteId = habit.id
                },
                onCheck = {
                    viewModel.onEvent(HabitsUiEvent.ToggleHabit(habit.id))
                }
            )
        }
    }
}





@Composable
fun HabitCard(
    name: String = "wakeup early",
    iconIndex: Int = 0,
    isChecked: Boolean = false,
    onDelete: () -> Unit = {},
    onCheck: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if(isChecked) Color.Green else Color.DarkGray,
            contentColor = if(isChecked) Color.Black else Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = habitIcons[iconIndex],
                contentDescription = null
            )
            Text(
                text = name,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            )
            Checkbox(
                checked = isChecked,
                onCheckedChange = {onCheck()}
            )
            IconButton(
                onClick = {onDelete()}
            ) {
                Icon(
                    imageVector = TablerIcons.Outlined.Trash,
                    contentDescription = null,
                    tint = Color.Red
                )
            }

        }
    }

}
