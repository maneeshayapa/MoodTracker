package com.example.moodtracker.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.moodtracker.ui.theme.components.AddMoodFab
import com.example.moodtracker.ui.theme.components.EmptyState
import com.example.moodtracker.ui.theme.components.MoodHistory
import com.example.moodtracker.ui.theme.components.MoodSelector
import com.example.moodtracker.ui.theme.components.MoodTrackerTopAppBar
import com.example.moodtracker.viewmodel.MoodViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MoodViewModel) {
    val moods by viewModel.moods.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { MoodTrackerTopAppBar() },
        floatingActionButton = { AddMoodFab(onClick = { showDialog = true }) },
        floatingActionButtonPosition = FabPosition.Center
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (moods.isEmpty()) {
                EmptyState()
            } else {
                MoodHistory(moods = moods, onDelete = { viewModel.deleteMood(it) })
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("How are you feeling?") },
            text = {
                MoodSelector(moods = viewModel.availableMoods, onMoodSelected = {
                    viewModel.addMood(it)
                    showDialog = false
                })
            },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
