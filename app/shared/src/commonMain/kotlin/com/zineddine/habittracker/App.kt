package com.zineddine.habittracker

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.outlined.ChartColumn
import dev.seyfarth.tablericons.outlined.Home
import dev.seyfarth.tablericons.outlined.NotificationOff
import dev.seyfarth.tablericons.outlined.Plus
import dev.seyfarth.tablericons.outlined.Settings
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
                val isWideScreen = maxWidth >= 600.dp
                if(isWideScreen) {
                    DesktopApp()
                } else {
                    MobileApp()
                }
            }
        }
    }
}


@Composable
fun DesktopApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val strings = LocalAppStrings.current

    Row(modifier = Modifier.fillMaxSize()) {
        NavigationRail(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = Color.White
        ) {
            Spacer(Modifier.height(16.dp))
            NavigationRailItem(
                selected = currentRoute == "home_screen",
                onClick = {
                    if (currentRoute != "home_screen") {
                        navController.navigate("home_screen") {
                            popUpTo("home_screen") { inclusive = false }
                        }
                    }
                },
                icon = { Icon(TablerIcons.Outlined.Home, contentDescription = null, tint = Color.White) },
                label = { Text(text = strings.home, color = Color.White) },
                colors = NavigationRailItemDefaults.colors(
                    indicatorColor = MaterialTheme.colorScheme.secondary
                )
            )
            Spacer(Modifier.height(8.dp))
            NavigationRailItem(
                selected = currentRoute == "statistics_screen",
                onClick = {
                    if (currentRoute != "statistics_screen") {
                        navController.navigate("statistics_screen") {
                            popUpTo("home_screen") { inclusive = false }
                        }
                    }
                },
                icon = { Icon(TablerIcons.Outlined.ChartColumn, contentDescription = null, tint = Color.White) },
                label = { Text(text = strings.statistics, color = Color.White) },
                colors = NavigationRailItemDefaults.colors(
                    indicatorColor = MaterialTheme.colorScheme.secondary
                )
            )
            Spacer(Modifier.height(8.dp))
            NavigationRailItem(
                selected = currentRoute == "add_screen",
                onClick = {
                    if (currentRoute != "add_screen") {
                        navController.navigate("add_screen") {
                            popUpTo("home_screen") { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                },
                icon = { Icon(TablerIcons.Outlined.Plus, contentDescription = null, tint = Color.White) },
                label = { Text(text = strings.add, color = Color.White) },
                colors = NavigationRailItemDefaults.colors(
                    indicatorColor = MaterialTheme.colorScheme.secondary
                )
            )
            Spacer(Modifier.height(8.dp))
            NavigationRailItem(
                selected = currentRoute == "settings_screen",
                onClick = {
                    if (currentRoute != "settings_screen") {
                        navController.navigate("settings_screen") {
                            popUpTo("home_screen") { inclusive = false }
                        }
                    }
                },
                icon = { Icon(TablerIcons.Outlined.Settings, contentDescription = null, tint = Color.White) },
                label = { Text(text = strings.settings, color = Color.White) },
                colors = NavigationRailItemDefaults.colors(
                    indicatorColor = MaterialTheme.colorScheme.secondary
                )
            )
        }

        Box(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)
        ) {
            Scaffold { innerPadding ->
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
    }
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
        AnimatedVisibility(
            visible = true,
            enter = expandVertically(),
            exit = shrinkVertically()
        )
        {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {/*
                        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                            data = Uri.fromParts("package", context.packageName, null)
                        }
                        context.startActivity(intent)*/
                    },
                color = Color(0xFFE65100)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = TablerIcons.Outlined.NotificationOff,
                        contentDescription = "No Notifications",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Notifications disabled. Tap to enable in Settings.",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        textDecoration = TextDecoration.Underline
                    )
                }
            }
        }
    }
}
