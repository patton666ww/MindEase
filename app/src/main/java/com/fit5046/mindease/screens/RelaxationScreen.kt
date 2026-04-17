package com.fit5046.mindease.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fit5046.mindease.ui.theme.PurplePrimary

data class RelaxationExercise(
    val id: Int,
    val title: String,
    val description: String,
    val duration: String,
    val emoji: String,
    val category: String,
    val cardColor: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RelaxationScreen(onBackClick: () -> Unit) {

    val exercises = listOf(
        RelaxationExercise(1, "4-7-8 Breathing", "Inhale for 4s, hold for 7s, exhale for 8s. Reduces anxiety and stress.", "5 min", "🌬️", "Breathing", Color(0xFFEDE7F6)),
        RelaxationExercise(2, "Box Breathing", "Breathe in, hold, breathe out, hold — each for 4 seconds.", "5 min", "📦", "Breathing", Color(0xFFE8EAF6)),
        RelaxationExercise(3, "Body Scan Meditation", "Progressively relax each part of your body from head to toe.", "10 min", "🧘", "Meditation", Color(0xFFE3F2FD)),
        RelaxationExercise(4, "Mindfulness Meditation", "Focus on the present moment and observe thoughts without judgment.", "10 min", "🌿", "Meditation", Color(0xFFE8F5E9)),
        RelaxationExercise(5, "Progressive Muscle Relaxation", "Tense and release each muscle group to relieve physical tension.", "15 min", "💪", "Stretching", Color(0xFFFFF3E0)),
        RelaxationExercise(6, "Neck & Shoulder Stretch", "Simple stretches to release tension from studying or screen time.", "5 min", "🤸", "Stretching", Color(0xFFFCE4EC)),
        RelaxationExercise(7, "Gratitude Journaling", "Write down three things you are grateful for today.", "5 min", "📔", "Mindfulness", Color(0xFFF3E5F5)),
        RelaxationExercise(8, "Short Outdoor Walk", "A 10-minute walk outside to reset your nervous system.", "10 min", "🚶", "Activity", Color(0xFFE0F2F1))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Relaxation Exercises", fontWeight = FontWeight.Bold)
                        Text(
                            "Choose an activity to calm your mind",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F0FF))
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Category filter chips
            item {
                val categories = listOf("All", "Breathing", "Meditation", "Stretching", "Mindfulness", "Activity")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.take(4).forEach { cat ->
                        FilterChip(
                            selected = cat == "All",
                            onClick = {},
                            label = { Text(cat, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PurplePrimary,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
            }

            items(exercises, key = { it.id }) { exercise ->
                RelaxationCard(exercise = exercise)
            }
        }
    }
}

@Composable
private fun RelaxationCard(exercise: RelaxationExercise) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = exercise.cardColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Emoji icon
            Surface(
                modifier = Modifier.size(56.dp),
                shape = RoundedCornerShape(14.dp),
                color = Color.White.copy(alpha = 0.7f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = exercise.emoji, fontSize = 26.sp)
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = exercise.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = PurplePrimary.copy(alpha = 0.12f)
                    ) {
                        Text(
                            text = exercise.category,
                            style = MaterialTheme.typography.labelSmall,
                            color = PurplePrimary,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = exercise.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.Timer,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = exercise.duration,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            FilledIconButton(
                onClick = {},
                modifier = Modifier.size(38.dp),
                colors = IconButtonDefaults.filledIconButtonColors(containerColor = PurplePrimary)
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = "Start", modifier = Modifier.size(20.dp), tint = Color.White)
            }
        }
    }
}
