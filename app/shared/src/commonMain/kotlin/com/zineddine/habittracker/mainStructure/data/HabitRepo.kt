package com.zineddine.habittracker.mainStructure.data
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

data class TodayHabitItem(
    val id: String,
    val name: String,
    val iconKey: Int,
    val isCompletedToday: Boolean,
    val totalCompletionsCount: Int
)

interface HabitRepository {
    fun observeTodayHabits(date: LocalDate): Flow<List<TodayHabitItem>>
    suspend fun addHabit(name: String, iconKey: Int)
    suspend fun toggleHabitCompletion(habitId: String, date: LocalDate)
    suspend fun deleteHabit(habitId: String)
    suspend fun clearAllData()
    suspend fun getAllHabits(): List<HabitEntity>
    suspend fun getAllCompletions(): List<HabitCompletionEntity>
    suspend fun insertHabitExternal(habit: HabitEntity)
    suspend fun insertCompletionExternal(completion: HabitCompletionEntity)
}

class HabitRepo(
    private val dao: HabitDao
) : HabitRepository {

    override fun observeTodayHabits(date: LocalDate): Flow<List<TodayHabitItem>> {
        val targetDay = date.toEpochDays().toInt()
        return combine(
            dao.observeAllHabits(),
            dao.observeAllCompletions()
        ) { habits, allCompletions ->
            val completionsByHabit = allCompletions.groupBy { it.habitId }

            habits.map { habit ->
                val habitCompletions = completionsByHabit[habit.id].orEmpty()
                val completedToday = habitCompletions.any { it.completedDateEpochDays == targetDay }

                TodayHabitItem(
                    id = habit.id,
                    name = habit.name,
                    iconKey = habit.iconKey,
                    isCompletedToday = completedToday,
                    totalCompletionsCount = habitCompletions.size
                )
            }
        }
    }

    override suspend fun addHabit(
        name: String,
        iconKey: Int,
    ) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return

        val today = currentLocalDate()
        val id = "${today.toEpochDays()}_${cleanName.hashCode()}_${kotlin.time.Clock.System.now().toEpochMilliseconds()}"

        dao.insertHabit(
            HabitEntity(
                id = id,
                name = cleanName,
                iconKey = iconKey,
                createdDateEpochDays = today.toEpochDays().toInt()
            )
        )
    }

    override suspend fun toggleHabitCompletion(habitId: String, date: LocalDate) {
        val day = date.toEpochDays()
        val existing = dao.getCompletion(habitId = habitId, dateEpochDays = day.toInt())
        if (existing != null) {
            dao.deleteCompletion(habitId = habitId, dateEpochDays = day.toInt())
        } else {
            dao.insertCompletion(
                HabitCompletionEntity(
                    id = "${habitId}_$day",
                    habitId = habitId,
                    completedDateEpochDays = day.toInt()
                )
            )
        }
    }

    override suspend fun deleteHabit(habitId: String) {
        dao.deleteHabit(habitId)
    }

    override suspend fun clearAllData() {
        dao.clearAllData()
    }

    override suspend fun getAllHabits(): List<HabitEntity> = dao.getAllHabitsList()
    override suspend fun getAllCompletions(): List<HabitCompletionEntity> = dao.getAllCompletionsList()
    override suspend fun insertHabitExternal(habit: HabitEntity) = dao.insertHabitEntity(habit)
    override suspend fun insertCompletionExternal(completion: HabitCompletionEntity) = dao.insertCompletionEntity(completion)

    private fun currentLocalDate(): LocalDate =
        kotlin.time.Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
}