package com.fit5046.mindease.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fit5046.mindease.ui.theme.CardBackground
import com.fit5046.mindease.ui.theme.PurplePrimary

data class MoodEntry(
    val id: Int,
    val date: String,
    val mood: String,
    val moodEmoji: String,
    val stressLevel: String,
    val sleepHours: Float,
    val notes: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    onEditClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var entryToDelete by remember { mutableStateOf<MoodEntry?>(null) }

    val sampleEntries = remember {
        listOf(
            MoodEntry(1, "Apr 17, 2026", "Happy", "😄", "Level 2 – Low", 7.5f, "Had a productive study session."),
            MoodEntry(2, "Apr 16, 2026", "Anxious", "😟", "Level 4 – High", 5.5f, "Big assignment due tomorrow."),
            MoodEntry(3, "Apr 15, 2026", "Calm", "😊", "Level 1 – Very Low", 8f, "Went for a walk in the park."),
            MoodEntry(4, "Apr 14, 2026", "Neutral", "😐", "Level 3 – Moderate", 6.5f, "Ordinary day, nothing special."),
            MoodEntry(5, "Apr 13, 2026", "Happy", "😄", "Level 2 – Low", 8.5f, "Had brunch with friends!"),
            MoodEntry(6, "Apr 12, 2026", "Sad", "😢", "Level 4 – High", 4.5f, "Felt overwhelmed by coursework."),
            MoodEntry(7, "Apr 11, 2026", "Calm", "😊", "Level 1 – Very Low", 7f, "Meditation session helped a lot.")
        )
    }

    val filteredEntries = sampleEntries.filter { entry ->
        searchQuery.isEmpty() ||
                entry.mood.contains(searchQuery, ignoreCase = true) ||
                entry.date.contains(searchQuery, ignoreCase = true) ||
                entry.notes.contains(searchQuery, ignoreCase = true)
    }

    if (showDeleteDialog && entryToDelete != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Entry") },
            text = { Text("Are you sure you want to delete the entry from ${entryToDelete?.date}?") },
            confirmButton = {
                TextButton(
                    onClick = { showDeleteDialog = false },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F0FF))
    ) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 2.dp
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Mood History",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = PurplePrimary
                )
                Text(
                    text = "${sampleEntries.size} entries recorded",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Search bar (Functionality 5: Search)
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search by mood, date, or notes…") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = PurplePrimary) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PurplePrimary,
                        unfocusedBorderColor = Color.LightGray
                    )
                )
            }
        }

        if (filteredEntries.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🔍", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No entries found",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredEntries, key = { it.id }) { entry ->
                    MoodEntryCard(
                        entry = entry,
                        onEditClick = onEditClick,
                        onDeleteClick = {
                            entryToDelete = entry
                            showDeleteDialog = true
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun MoodEntryCard(
    entry: MoodEntry,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    val moodColor = when (entry.mood) {
        "Happy" -> Color(0xFFE8F5E9)
        "Calm" -> Color(0xFFE3F2FD)
        "Anxious" -> Color(0xFFFFF3E0)
        "Sad" -> Color(0xFFE8EAF6)
        else -> CardBackground
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = moodColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = entry.moodEmoji, fontSize = 30.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = entry.mood,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = entry.date,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Row {
                    IconButton(onClick = onEditClick, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit", tint = PurplePrimary, modifier = Modifier.size(18.dp))
                    }
                    IconButton(onClick = onDeleteClick, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                    }
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = Color.Black.copy(alpha = 0.06f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatLabel(label = "Stress", value = entry.stressLevel.take(9))
                StatLabel(label = "Sleep", value = "${entry.sleepHours} hrs")
            }

            if (entry.notes.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = entry.notes,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
private fun StatLabel(label: String, value: String) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
    }
}
