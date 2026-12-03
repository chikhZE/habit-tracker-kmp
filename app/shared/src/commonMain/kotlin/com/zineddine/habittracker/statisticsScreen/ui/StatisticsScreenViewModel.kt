package com.zineddine.habittracker.statisticsScreen.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zineddine.habittracker.mainStructure.data.HabitDao
import com.zineddine.habittracker.mainStructure.data.HabitCompletionEntity
import com.zineddine.habittracker.mainStructure.data.HabitEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

data class HabitStatsItem(
    val id: String,
    val name: String,
    val iconKey: Int,
    val completionRate: Int
)



data class StatisticsUiState(
    val periodSummary: String = "Last 7 Days",
    val currentStreak: Int = 12,
    val longestStreak: Int = 45,
    val totalCompletions: Int = 205,
    val overallAdherence: Int = 88,
    val topHabits: List<HabitStatsItem> = sampleTopHabits
)


class StatisticsViewModel(
    private val dao: HabitDao
) : ViewModel() {
    val uiState: StateFlow<StatisticsUiState> = combine(
        dao.observeAllHabits(),
        dao.observeAllCompletions()
    ) { habits, completions ->
        computeStatistics(habits = habits, completions = completions)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StatisticsUiState()
    )

    @OptIn(ExperimentalTime::class)
    private fun computeStatistics(
        habits: List<HabitEntity>,
        completions: List<HabitCompletionEntity>
    ): StatisticsUiState {
        if (habits.isEmpty()) {
            return StatisticsUiState(
                periodSummary = "All Time",
                currentStreak = 0,
                longestStreak = 0,
                totalCompletions = 0,
                overallAdherence = 0,
                topHabits = emptyList()
            )
        }

        val todayEpoch = Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
            .date
            .toEpochDays()
            .toInt()

        val completionsByHabit = completions.groupBy { it.habitId }
        val activeDays = completions.map { it.completedDateEpochDays }.toSet()

        val currentStreak = calculateCurrentStreak(
            activeDays = activeDays,
            todayEpoch = todayEpoch
        )
        val longestStreak = calculateLongestStreak(activeDays = activeDays)

        var totalPossibleDays = 0
        val habitStats = habits.map { habit ->
            val countForHabit = completionsByHabit[habit.id]?.size ?: 0
            val daysSinceCreation = (todayEpoch - habit.createdDateEpochDays + 1).coerceAtLeast(1)
            totalPossibleDays += daysSinceCreation

            val rate = ((countForHabit * 100f) / daysSinceCreation)
                .toInt()
                .coerceIn(0, 100)

            HabitStatsItem(
                id = habit.id,
                name = habit.name,
                iconKey = habit.iconKey,
                completionRate = rate
            )
        }

        val overallAdherence = if (totalPossibleDays == 0) {
            0
        } else {
            (((completions.size.coerceAtMost(totalPossibleDays)) * 100f) / totalPossibleDays)
                .toInt()
                .coerceIn(0, 100)
        }

        val topHabits = habitStats
            .sortedByDescending { it.completionRate }

        return StatisticsUiState(
            periodSummary = "All Time Performance",
            currentStreak = currentStreak,
            longestStreak = longestStreak,
            totalCompletions = completions.size,
            overallAdherence = overallAdherence,
            topHabits = topHabits
        )
    }

    private fun calculateCurrentStreak(
        activeDays: Set<Int>,
        todayEpoch: Int
    ): Int {
        if (activeDays.isEmpty()) return 0

        val startDay = when {
            todayEpoch in activeDays -> todayEpoch
            (todayEpoch - 1) in activeDays -> todayEpoch - 1
            else -> return 0
        }

        var streak = 0
        var cursor = startDay
        while (cursor in activeDays) {
            streak++
            cursor--
        }
        return streak
    }

    private fun calculateLongestStreak(activeDays: Set<Int>): Int {
        if (activeDays.isEmpty()) return 0

        val sortedDays = activeDays.sorted()
        var best = 1
        var current = 1

        for (i in 1 until sortedDays.size) {
            if (sortedDays[i] == sortedDays[i - 1] + 1) {
                current++
                if (current > best) best = current
            } else {
                current = 1
            }
        }
        return best
    }
}