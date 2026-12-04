package com.zineddine.habittracker.mainStructure.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import dev.seyfarth.tablericons.TablerIcons
import dev.seyfarth.tablericons.outlined.ChartColumn
import dev.seyfarth.tablericons.outlined.Home
import dev.seyfarth.tablericons.outlined.Plus
import dev.seyfarth.tablericons.outlined.Settings


@Composable
fun NavBottom(
    navController: NavController
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val strings = LocalAppStrings.current
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primary,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = currentRoute == "home_screen",
            onClick = {
                if(currentRoute != "home_screen") {
                    navController.navigate("home_screen"){
                        popUpTo("home_screen") {inclusive = false}
                    }
                }
            },

            icon = { Icon(TablerIcons.Outlined.Home, contentDescription = null, tint = Color.White) },
            label = { Text(text = strings.home, color = Color.White) },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.secondary,
            )
        )
        NavigationBarItem(
            selected = currentRoute == "statistics_screen",
            onClick = {
                if(currentRoute != "statistics_screen") {
                    navController.navigate("statistics_screen"){
                        popUpTo("home_screen") {inclusive = false}
                    }
                }
            },

            icon = { Icon(TablerIcons.Outlined.ChartColumn, contentDescription = null, tint = Color.White) },
            label = { Text(text = strings.statistics, color = Color.White) },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.secondary,
            )
        )
        NavigationBarItem(
            selected = currentRoute == "add_screen",
            onClick = {
                if(currentRoute != "add_screen") {
                    navController.navigate("add_screen"){
                        popUpTo("home_screen") {inclusive = false}
                        launchSingleTop = true

                    }
                }

            },

            icon = { Icon(TablerIcons.Outlined.Plus, contentDescription = null, tint = Color.White) },
            label = { Text(text = strings.add, color = Color.White) },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.secondary,
            )
        )
        NavigationBarItem(
            selected = currentRoute == "settings_screen",
            onClick = {
                if(currentRoute != "settings_screen") {
                    navController.navigate("settings_screen"){
                        popUpTo("home_screen") {inclusive = false}
                    }
                }
            },

            icon = { Icon(TablerIcons.Outlined.Settings, contentDescription = null, tint = Color.White) },
            label = { Text(text = strings.settings, color = Color.White) },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.secondary,
            )
        )
    }
}
