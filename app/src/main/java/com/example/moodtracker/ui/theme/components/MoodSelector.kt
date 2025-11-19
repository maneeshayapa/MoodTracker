package com.example.moodtracker.ui.theme.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MoodSelector(
    moods: List<String>,
    onMoodSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        moods.forEach { mood ->

            val bgColor = when {
                mood.contains("Happy") -> Color(0xFF4CAF50)
                mood.contains("Calm") -> Color(0xFF81C784)
                mood.contains("Neutral") -> Color(0xFFFFF176)
                mood.contains("Sad") -> Color(0xFF64B5F6)
                mood.contains("Anxious") -> Color(0xFFE57373)
                else -> Color.LightGray
            }

            // Separate Label + Emoji ("Happy 😊")
            val parts = mood.split(" ")
            val label = parts.dropLast(1).joinToString(" ")
            val emoji = parts.lastOrNull().orEmpty()

            Card(
                modifier = Modifier
                    .size(60.dp)
                    .clickable { onMoodSelected(mood) },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = bgColor)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Weighted spacer pushes emoji toward visual center
                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = emoji,
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}
