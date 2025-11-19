package com.example.moodtracker.ui.theme.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.moodtracker.data.MoodEntry

@Composable
fun MoodHistory(moods: List<MoodEntry>, onDelete: (MoodEntry) -> Unit) {
    LazyColumn {
        items(moods) { mood ->
            MoodHistoryItem(entry = mood, onDelete = onDelete)
        }
    }
}
