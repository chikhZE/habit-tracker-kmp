package com.zineddine.habittracker.statisticsScreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zineddine.habittracker.mainStructure.data.getColorFromNum
import com.zineddine.habittracker.mainStructure.data.habitIcons
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.filled.Flame
import dev.seyfarth.tablericons.filled.Star
import dev.seyfarth.tablericons.filled.Trophy
import dev.seyfarth.tablericons.outlined.Checkbox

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
    val overallAdherence: Int = 88, // %
    val topHabits: List<HabitStatsItem> = sampleTopHabits
)
val sampleTopHabits = listOf(
    HabitStatsItem(
        id = "h_read",
        name = "Read 15 pages",
        iconKey = 0,
        completionRate = 95
    ),
    HabitStatsItem(
        id = "h_code",
        name = "Kotlin & KMP practice",
        iconKey = 1,
        completionRate = 88
    ),
    HabitStatsItem(
        id = "h_train",
        name = "Morning workout",
        iconKey = 2,
        completionRate = 80
    ),
    HabitStatsItem(
        id = "h_water",
        name = "Drink 2.5L water",
        iconKey = 3,
        completionRate = 50
    )
)

val sampleUiState = StatisticsUiState(
    periodSummary = "Performance this Week",
    currentStreak = 12,
    longestStreak = 28,
    totalCompletions = 146,
    overallAdherence = 82,
    topHabits = sampleTopHabits
)
@Composable
fun StatisticsScreen(
    modifier: Modifier = Modifier,
    uiState: StatisticsUiState,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary, shape = MaterialTheme.shapes.medium)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = uiState.periodSummary,
                    fontSize = 20.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "${uiState.overallAdherence}%",
                    fontSize = 60.sp,
                    fontWeight = FontWeight.Bold,
                    color = getColorFromNum(uiState.overallAdherence)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Overall Habit Adherence",
                    color = Color.White
                )
            }
        }

        item {
            Text(
                text = "Performance Highlights",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StatCard(
                    title = "Current Streak",
                    value = "${uiState.currentStreak} Days",
                    icon = TablerIcons.Filled.Flame,
                    color = Color(0xFFFF9800),
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Longest Streak",
                    value = "${uiState.longestStreak} Days",
                    icon = TablerIcons.Filled.Trophy,
                    color = Color(0xFFFFC107),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StatCard(
                    title = "Total Completed",
                    value = "${uiState.totalCompletions}",
                    icon = TablerIcons.Filled.Star,
                    color = Color(0xFF27C93F),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.weight(1f))
            }
        }

        item {
            Text(
                text = "Top Performer Habits",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
        }

        items(
            items = uiState.topHabits.sortedByDescending { it.completionRate },
            key = { it.id }
        ) { habit ->
            TopHabitItemCard(habit)
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.DarkGray),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = value,
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TopHabitItemCard(habit: HabitStatsItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.DarkGray)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = habitIcons.getOrElse(habit.iconKey) { TablerIcons.Outlined.Checkbox },
                contentDescription = null,
                tint = getColorFromNum(habit.completionRate),
                modifier = Modifier.size(28.dp)
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = habit.name,
                color = Color.White,
                modifier = Modifier.weight(1f),
                fontSize = 16.sp
            )
            Text(
                text = "${habit.completionRate}%",
                color = getColorFromNum(habit.completionRate),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }
    }
}