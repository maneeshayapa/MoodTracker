package com.example.moodtracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.data.MoodEntry
import com.example.moodtracker.repository.MoodRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MoodViewModel(private val repository: MoodRepository) : ViewModel() {

    private val _moods = MutableStateFlow<List<MoodEntry>>(emptyList())
    val moods: StateFlow<List<MoodEntry>> = _moods

    val availableMoods = listOf("Happy 😊", "Calm 🙂", "Neutral 😐", "Sad 😟", "Anxious 😬")

    init {
        viewModelScope.launch {
            repository.allMoods.collectLatest { list ->
                _moods.value = list
            }
        }
    }

    fun addMood(mood: String) {
        val entry = MoodEntry(mood = mood)
        viewModelScope.launch {
            repository.addMood(entry)
        }
    }

    fun deleteMood(entry: MoodEntry) {
        viewModelScope.launch {
            repository.deleteMood(entry)
        }
    }
}
