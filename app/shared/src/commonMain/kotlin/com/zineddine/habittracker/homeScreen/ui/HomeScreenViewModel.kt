package com.zineddine.habittracker.homeScreen.ui

import com.zineddine.habittracker.mainStructure.data.HabitRepoProvider
import com.zineddine.habittracker.homeScreen.ui.HomeViewModel.Companion.todayDate
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import com.zineddine.habittracker.mainStructure.data.TodayHabitItem
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Duration.Companion.seconds

data class HabitsUiState(
    val currentDate: LocalDate = todayDate(),
    val habits: List<TodayHabitItem> = emptyList(),
    val completedCount: Int = 0,
    val totalCount: Int = 0,
    val progressPercentage: Int = 0,
    /*val unlockedMilestones: List<String> = emptyList(),
    val newHabitName: String = "",
    val selectedIconKey: String = "water",
    val isAddDialogOpen: Boolean = false
*/)

sealed interface HabitsUiEvent {
    data class ToggleHabit(val habitId: String) : HabitsUiEvent
    data class DeleteHabit(val habitId: String) : HabitsUiEvent
    data object SaveNewHabit : HabitsUiEvent
}

class HomeViewModel(
    private val repository: HabitRepo = HabitRepoProvider.get()
) : ViewModel() {
    private val scope: CoroutineScope = viewModelScope
    private val _uiState = MutableStateFlow(HabitsUiState())
    val uiState: StateFlow<HabitsUiState> = _uiState.asStateFlow()

    private var observeJob: Job? = null

    init {
        observeDateAndHabits()
    }

    private fun observeDateAndHabits() {
        observeJob?.cancel()
        observeJob = scope.launch {
            observeCurrentDate().collectLatest { date ->
                _uiState.update { it.copy(currentDate = date) }

                repository.observeTodayHabits(date).collectLatest { items ->
                    val total = items.size
                    val completed = items.count { it.isCompletedToday }
                    val percent = if (total == 0) 0 else ((completed * 100f) / total).toInt()

                    /*val milestones = items.flatMap { habit ->
                        buildList {
                            if (habit.totalCompletionsCount >= 20) {
                                add("${habit.name}: 20 completions")
                            }
                            if (habit.totalCompletionsCount >= 90) {
                                add("${habit.name}: 90 completions")
                            }
                        }
                    }*/

                    _uiState.update { state ->
                        state.copy(
                            currentDate = date,
                            habits = items,
                            completedCount = completed,
                            totalCount = total,
                            progressPercentage = percent,
                            //unlockedMilestones = milestones
                        )
                    }
                }
            }
        }
    }

    fun onEvent(event: HabitsUiEvent) {
        when (event) {
            is HabitsUiEvent.ToggleHabit -> {
                scope.launch {
                    repository.toggleHabitCompletion(
                        habitId = event.habitId,
                        date = _uiState.value.currentDate
                    )
                }
            }

            is HabitsUiEvent.DeleteHabit -> {
                scope.launch {
                    repository.deleteHabit(event.habitId)
                }
            }

            HabitsUiEvent.SaveNewHabit -> {/*
                val nameToSave = _uiState.value.newHabitName
                val iconToSave = _uiState.value.selectedIconKey
                if (nameToSave.isBlank()) return

                scope.launch {
                    repository.addHabit(name = nameToSave, iconKey = iconToSave)
                    _uiState.update {
                        it.copy(
                            newHabitName = "",
                            isAddDialogOpen = false
                        )
                    }
                }
            */}
        }
    }

    private fun observeCurrentDate(): Flow<LocalDate> = flow {
        var current = todayDate()
        emit(current)
        while (true) {
            delay(30.seconds)
            val updated = todayDate()
            if (updated != current) {
                current = updated
                emit(current)
            }
        }
    }.distinctUntilChanged()

    companion object {
        fun todayDate(): LocalDate =
            kotlin.time.Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
    }
}