package com.zineddine.habittracker.addScreen.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import com.zineddine.habittracker.mainStructure.data.HabitRepoProvider
import kotlinx.coroutines.launch

class AddViewModel : ViewModel() {
    private val repository: HabitRepo = HabitRepoProvider.get()

    fun SaveNewHabit(name: String, icon: Int) {
        viewModelScope.launch {
            repository.addHabit(name = name, iconKey = icon)
        }
    }
}
