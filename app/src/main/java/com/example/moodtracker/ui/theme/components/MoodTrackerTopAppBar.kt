package com.example.moodtracker.ui.theme.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodTrackerTopAppBar() {
    TopAppBar(title = { Text("Mood Tracker") })
}
