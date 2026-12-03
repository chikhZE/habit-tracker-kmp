package com.zineddine.habittracker.addScreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.TablerIcons.Outlined
import dev.seyfarth.tablericons.outlined.Alarm
import dev.seyfarth.tablericons.outlined.Apple
import dev.seyfarth.tablericons.outlined.Award
import dev.seyfarth.tablericons.outlined.Barbell
import dev.seyfarth.tablericons.outlined.Bed
import dev.seyfarth.tablericons.outlined.Bike
import dev.seyfarth.tablericons.outlined.Book
import dev.seyfarth.tablericons.outlined.Book2
import dev.seyfarth.tablericons.outlined.Brain
import dev.seyfarth.tablericons.outlined.Briefcase
import dev.seyfarth.tablericons.outlined.Brush
import dev.seyfarth.tablericons.outlined.BuildingMosque
import dev.seyfarth.tablericons.outlined.Bulb
import dev.seyfarth.tablericons.outlined.CalendarCheck
import dev.seyfarth.tablericons.outlined.Camera
import dev.seyfarth.tablericons.outlined.Cash
import dev.seyfarth.tablericons.outlined.Certificate
import dev.seyfarth.tablericons.outlined.ChartLine
import dev.seyfarth.tablericons.outlined.Checklist
import dev.seyfarth.tablericons.outlined.CircleCheck
import dev.seyfarth.tablericons.outlined.Clock
import dev.seyfarth.tablericons.outlined.Code
import dev.seyfarth.tablericons.outlined.Coffee
import dev.seyfarth.tablericons.outlined.Coin
import dev.seyfarth.tablericons.outlined.Compass
import dev.seyfarth.tablericons.outlined.Cup
import dev.seyfarth.tablericons.outlined.DeviceLaptop
import dev.seyfarth.tablericons.outlined.DeviceMobile
import dev.seyfarth.tablericons.outlined.Droplet
import dev.seyfarth.tablericons.outlined.Eye
import dev.seyfarth.tablericons.outlined.Flame
import dev.seyfarth.tablericons.outlined.GlassFull
import dev.seyfarth.tablericons.outlined.Headphones
import dev.seyfarth.tablericons.outlined.Heart
import dev.seyfarth.tablericons.outlined.HeartHandshake
import dev.seyfarth.tablericons.outlined.Heartbeat
import dev.seyfarth.tablericons.outlined.Home
import dev.seyfarth.tablericons.outlined.Hourglass
import dev.seyfarth.tablericons.outlined.Language
import dev.seyfarth.tablericons.outlined.Leaf
import dev.seyfarth.tablericons.outlined.ListCheck
import dev.seyfarth.tablericons.outlined.LockOpen
import dev.seyfarth.tablericons.outlined.Medal
import dev.seyfarth.tablericons.outlined.Microphone
import dev.seyfarth.tablericons.outlined.MoodHappy
import dev.seyfarth.tablericons.outlined.MoodSmile
import dev.seyfarth.tablericons.outlined.Moon
import dev.seyfarth.tablericons.outlined.Mountain
import dev.seyfarth.tablericons.outlined.Music
import dev.seyfarth.tablericons.outlined.Notebook
import dev.seyfarth.tablericons.outlined.Palette
import dev.seyfarth.tablericons.outlined.Paw
import dev.seyfarth.tablericons.outlined.Pencil
import dev.seyfarth.tablericons.outlined.PigMoney
import dev.seyfarth.tablericons.outlined.Pill
import dev.seyfarth.tablericons.outlined.Pizza
import dev.seyfarth.tablericons.outlined.Pray
import dev.seyfarth.tablericons.outlined.Rocket
import dev.seyfarth.tablericons.outlined.Run
import dev.seyfarth.tablericons.outlined.Salad
import dev.seyfarth.tablericons.outlined.School
import dev.seyfarth.tablericons.outlined.ShieldCheck
import dev.seyfarth.tablericons.outlined.ShoppingCart
import dev.seyfarth.tablericons.outlined.Sparkles
import dev.seyfarth.tablericons.outlined.Star
import dev.seyfarth.tablericons.outlined.Stopwatch
import dev.seyfarth.tablericons.outlined.Sun
import dev.seyfarth.tablericons.outlined.Sunrise
import dev.seyfarth.tablericons.outlined.Sunset
import dev.seyfarth.tablericons.outlined.Swimming
import dev.seyfarth.tablericons.outlined.TargetArrow
import dev.seyfarth.tablericons.outlined.ToolsKitchen2
import dev.seyfarth.tablericons.outlined.Trash
import dev.seyfarth.tablericons.outlined.TrendingUp
import dev.seyfarth.tablericons.outlined.Trophy
import dev.seyfarth.tablericons.outlined.UsersGroup
import dev.seyfarth.tablericons.outlined.Walk
import dev.seyfarth.tablericons.outlined.Wallet
import dev.seyfarth.tablericons.outlined.WashHand
import dev.seyfarth.tablericons.outlined.Yoga


@Composable
fun AddScreen(
    modifier: Modifier = Modifier,
    //hiltviewModel: HabitViewModel = hiltViewModel()
) {
    var selectedIconIndex by remember { mutableStateOf(0) }
    var habitNameValue by remember { mutableStateOf("") }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {
        Text(text = "Habit Name",Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = habitNameValue,
            onValueChange = {newV -> habitNameValue = newV },
            placeholder = { Text("ex: Wake Up Early") },
            modifier = Modifier.fillMaxWidth()

        )
        Spacer(Modifier.height(16.dp))
        Text("Habit icon",Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        LazyVerticalGrid(
            columns = GridCells.Adaptive(40.dp),
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        )
        {
            itemsIndexed(habitIcons) {index,icon ->
                val isSelected = index == selectedIconIndex
                Card(
                    modifier = Modifier
                        .clickable {selectedIconIndex =index},
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) Color(0xFF1B3358) else Color.DarkGray
                    ),

                    ) {
                    Column(
                        modifier = Modifier
                            .height(50.dp)
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center

                    ) {
                        Icon(
                            icon,
                            null,
                            tint = Color.White
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {/*
                if(habitNameValue.isNotBlank()) {
                    hiltviewModel.insertNewHabit(habitNameValue,selectedIconIndex)
                    habitNameValue = ""
                    selectedIconIndex = 0
                }*/
            },
            modifier = Modifier
                .fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.primary)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
            ) {
                Text(
                    text = "Save Habit",
                    modifier = Modifier
                        .fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = White
                )
            }
        }

    }


}




val habitIcons = listOf(
    Outlined.Droplet,
    Outlined.Sun,
    Outlined.Book,
    Outlined.Barbell,
    Outlined.Run,
    Outlined.Bed,
    Outlined.Coffee,
    Outlined.Yoga,
    Outlined.Code,
    Outlined.Language,
    Outlined.Brush,
    Outlined.Music,
    Outlined.ToolsKitchen2,
    Outlined.CircleCheck,
    Outlined.Pencil,
    Outlined.Hourglass,
    Outlined.PigMoney,
    Outlined.ShoppingCart,
    Outlined.Pill,
    Outlined.Paw,
    Outlined.WashHand,
    Outlined.Leaf,
    Outlined.Clock,
    Outlined.DeviceLaptop,
    Outlined.DeviceMobile,
    Outlined.Heart,
    Outlined.Star,
    Outlined.Home,
    Outlined.Pizza,
    Outlined.Cash,
    Outlined.BuildingMosque,
    Outlined.MoodHappy,

    )