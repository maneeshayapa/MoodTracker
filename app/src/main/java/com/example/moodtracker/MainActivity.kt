package com.example.moodtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.moodtracker.data.MoodDatabase
import com.example.moodtracker.repository.MoodRepository
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import com.example.moodtracker.ui.theme.screens.MainScreen
import com.example.moodtracker.viewmodel.MoodViewModel
import com.example.moodtracker.viewmodel.MoodViewModelFactory

class MainActivity : ComponentActivity() {

    private val db by lazy { MoodDatabase.getDatabase(this) }
    private val repository by lazy { MoodRepository(db.moodDao()) }
    private val viewModel: MoodViewModel by viewModels {
        MoodViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoodTrackerTheme {
                MainScreen(viewModel = viewModel)
            }
        }
    }
}
