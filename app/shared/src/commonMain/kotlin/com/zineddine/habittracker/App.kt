package com.zineddine.habittracker

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.zineddine.habittracker.addScreen.ui.AddScreen
import com.zineddine.habittracker.homeScreen.ui.HomeScreen
import com.zineddine.habittracker.mainStructure.ui.HabitTrackerTheme
import com.zineddine.habittracker.mainStructure.ui.LocalAppStrings
import com.zineddine.habittracker.mainStructure.ui.NavBottom
import com.zineddine.habittracker.mainStructure.ui.getStrings
import com.zineddine.habittracker.settingsScreen.data.SettingsRepository
import com.zineddine.habittracker.settingsScreen.ui.SettingsScreen
import com.zineddine.habittracker.statisticsScreen.ui.StatisticsScreen
import org.koin.compose.koinInject

@Composable
@Preview
fun App() {
    val settingsRepository = koinInject<SettingsRepository>()
    val isDarkMode by settingsRepository.isDarkMode.collectAsState()
    val currentLang by settingsRepository.language.collectAsState()
    val strings = getStrings(currentLang)

    CompositionLocalProvider(LocalAppStrings provides strings) {
        HabitTrackerTheme(darkTheme = isDarkMode) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                MobileApp()
            }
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
                    Modifier.padding(innerPadding)
                )

            }
            composable("add_screen") {
                AddScreen(
                    modifier = Modifier
                        .padding(innerPadding)
                )
            }
            composable("settings_screen") {
                SettingsScreen(Modifier.padding(innerPadding))

            }
        }
    }
}
