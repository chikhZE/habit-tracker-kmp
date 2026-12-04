package com.zineddine.habittracker.addScreen.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zineddine.habittracker.mainStructure.data.habitIcons
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.outlined.Apple
import dev.seyfarth.tablericons.outlined.Barbell
import dev.seyfarth.tablericons.outlined.Book
import dev.seyfarth.tablericons.outlined.Code
import dev.seyfarth.tablericons.outlined.Droplet
import dev.seyfarth.tablericons.outlined.Moon
import dev.seyfarth.tablericons.outlined.Run
import org.koin.compose.viewmodel.koinViewModel

private data class HabitTemplate(
    val name: String,
    val icon: ImageVector,
    val iconIndex: Int
)

@Composable
fun AddScreen(
    modifier: Modifier = Modifier,
    viewModel: AddViewModel = koinViewModel<AddViewModel>()
) {
    var selectedIconIndex by remember { mutableStateOf(0) }
    var habitNameValue by remember { mutableStateOf("") }

    val templates = remember {
        listOf(
            HabitTemplate(
                name = "Eat healthy",
                icon = TablerIcons.Outlined.Apple,
                iconIndex = 32
            ),
            HabitTemplate(
                name = "Read books",
                icon = TablerIcons.Outlined.Book,
                iconIndex = 2
            ),
            HabitTemplate(
                name = "Drink water",
                icon = TablerIcons.Outlined.Droplet,
                iconIndex =0
            ),
            HabitTemplate(
                name = "Workout",
                icon = TablerIcons.Outlined.Barbell,
                iconIndex = 3
            ),
            HabitTemplate(
                name = "Morning run",
                icon = TablerIcons.Outlined.Run,
                iconIndex = 4
            ),
            HabitTemplate(
                name = "Coding practice",
                icon = TablerIcons.Outlined.Code,
                iconIndex = 8
            ),
            HabitTemplate(
                name = "Sleep early",
                icon = TablerIcons.Outlined.Moon,
                iconIndex = 48
            )
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Habit Name",
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = habitNameValue,
            onValueChange = { newV -> habitNameValue = newV },
            placeholder = { Text("ex: Wake Up Early") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Habit icon",
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(48.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(168.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(habitIcons) { index, icon ->
                val isSelected = index == selectedIconIndex
                Card(
                    modifier = Modifier.clickable { selectedIconIndex = index },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) Color(0xFF1B3358) else Color.DarkGray
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Quick Templates",
            fontWeight = FontWeight.Medium,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(bottom = 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(templates) { template ->
                val isCurrentTemplate = habitNameValue.equals(template.name, ignoreCase = true) &&
                        selectedIconIndex == template.iconIndex

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            habitNameValue = template.name
                            selectedIconIndex = template.iconIndex
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCurrentTemplate) Color(0xFF1B3358) else Color.DarkGray
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = template.icon,
                            contentDescription = template.name,
                            tint = Color(0xFF27C93F),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = template.name,
                            color = White,
                            fontSize = 15.sp,
                            modifier = Modifier.weight(1f)
                        )

                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                if (habitNameValue.isNotBlank()) {
                    viewModel.SaveNewHabit(habitNameValue, selectedIconIndex)
                    habitNameValue = ""
                    selectedIconIndex = 0
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.primary)
        ) {
            Text(
                text = "Save Habit",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = White
            )
        }
    }
}