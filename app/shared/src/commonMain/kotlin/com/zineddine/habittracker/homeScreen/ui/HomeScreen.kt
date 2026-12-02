package com.zineddine.habittracker.homeScreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.outlined.Trash


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    //hiltViewModel: HabitViewModel = hiltViewModel()
) {
    //val habitList by hiltViewModel.habitList.collectAsState()
    val habitCount = 5 // by hiltViewModel.habitCount.collectAsState()
    val habitCompleted = 4// by hiltViewModel.completedHabitCount.collectAsState()
    //val habitCompletedRate by hiltViewModel.completedHabitRate.collectAsState()

    val habitList =
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .height(300.dp)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Text(
                text = if(habitCount> 0) "50%" else "there is no habits",
                fontSize = if(habitCount> 0) 60.sp else 24.sp,
                color = Color(0xff00ff)
            )
            Spacer(Modifier.height(16.dp))

            Text(
                text = "$habitCompleted/$habitCount" + "Habit Completed",
                color = Color.White
            )

        }
        LazyColumn(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(5){ item ->
                HabitCard(
                    "hello",
                    0,
                    true,
                    onDelete = {/*hiltViewModel.deleteHabitById(item.id)*/},
                    onCheck = {/*hiltViewModel.updateHabit(item,!item.isCompleted)*/}
                )
            }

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
                imageVector = TablerIcons.Outlined.Trash,//habitIcons[iconIndex],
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