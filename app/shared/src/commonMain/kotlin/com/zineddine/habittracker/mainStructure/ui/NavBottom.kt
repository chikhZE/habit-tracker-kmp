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
import dev.seyfarth.tablericons.outlined.Home


@Composable
fun NavBottom(
    navController: NavController
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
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
            label = { Text(text = "stringResource(R.string.home)", color = Color.White) },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.secondary,
            )
        )
        /*NavigationBarItem(
            selected = false,
            onClick = {  },

            icon = { Icon(Icons.Filled.StackedLineChart, contentDescription = null, tint = Color.White) },
            label = { Text(text = stringResource(R.string.statistics), color = Color.White) },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = SecondColor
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

            icon = { Icon(Icons.Filled.Add, contentDescription = null, tint = Color.White) },
            label = { Text(text = stringResource(R.string.add), color = Color.White) },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = SecondColor
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = {  },

            icon = { Icon(Icons.Filled.Settings, contentDescription = null, tint = Color.White) },
            label = { Text(text = stringResource(R.string.settings), color = Color.White) },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = SecondColor
            )
        )*/
    }
}