package com.zineddine.habittracker.addScreen.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zineddine.habittracker.mainStructure.data.HabitRepo
import kotlinx.coroutines.launch

class AddViewModel(
    private val repository: HabitRepo
) : ViewModel() {

    fun SaveNewHabit(name: String, icon: Int) {
        viewModelScope.launch {
            repository.addHabit(name = name, iconKey = icon)
        }
    }
}
