package com.zineddine.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import com.zineddine.habittracker.mainStructure.data.HabitRepoProvider
import com.zineddine.habittracker.mainStructure.data.getHabitDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        HabitRepoProvider.initialize {
            val builder = getAndroidDatabaseBuilder(applicationContext)
            val db = getHabitDatabase(builder)
            HabitRepo(db.habitDao())
        }

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}
