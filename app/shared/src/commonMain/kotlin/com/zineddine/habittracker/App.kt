package com.zineddine.habittracker

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors
import androidx.compose.runtime.*
import androidx.compose.runtime.internal.composableLambda
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.zineddine.habittracker.addScreen.ui.AddScreen
import com.zineddine.habittracker.homeScreen.ui.HomeScreen
import com.zineddine.habittracker.mainStructure.ui.HabitTrackerTheme
import com.zineddine.habittracker.mainStructure.ui.NavBottom
import com.zineddine.habittracker.statisticsScreen.ui.StatisticsScreen
import com.zineddine.habittracker.statisticsScreen.ui.StatisticsUiState
import org.jetbrains.compose.resources.painterResource

import habittracker.app.shared.generated.resources.Res
import habittracker.app.shared.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.stringResource

@Composable
@Preview
fun App() {
    HabitTrackerTheme {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            MobileApp()
        }
    }


}


@Composable
fun DesktopApp() {

}

@Composable
fun MobileApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    Scaffold(
        bottomBar = {NavBottom(navController)}
    ) {innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home_screen"
        ) {
            composable("home_screen") {
                HomeScreen(
                    Modifier.padding(innerPadding)
                )
            }
            composable("statistics_screen") {
                StatisticsScreen(
                    Modifier.padding(innerPadding),
                    uiState = StatisticsUiState()
                )

            }
            composable("add_screen") {
                AddScreen(
                    modifier = Modifier
                        .padding(innerPadding)
                )
            }
            composable("settings_screen") {
                Text("settings_screen")

            }
        }
    }
}