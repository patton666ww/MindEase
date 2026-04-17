package com.fit5046.mindease.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fit5046.mindease.ui.theme.CardBackground
import com.fit5046.mindease.ui.theme.PurplePrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodCheckInScreen(onSaveClick: () -> Unit) {

    // Form state
    var selectedMood by remember { mutableStateOf("") }
    var moodDropdownExpanded by remember { mutableStateOf(false) }
    var stressLevel by remember { mutableStateOf("Level 3") }
    var sleepHours by remember { mutableFloatStateOf(7f) }
    var notes by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf("Today, April 17 2026") }
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    val moodOptions = listOf("😄 Happy", "😊 Calm", "😐 Neutral", "😟 Anxious", "😢 Sad", "😠 Angry")
    val stressOptions = listOf("Level 1 – Very Low", "Level 2 – Low", "Level 3 – Moderate", "Level 4 – High", "Level 5 – Very High")

    // Date picker dialog
    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    showDatePicker = false
                    datePickerState.selectedDateMillis?.let {
                        selectedDate = "Selected date"
                    }
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mood Check-In", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onSaveClick) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F0FF))
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Date Picker field (Form Guideline 3: logical field order)
            FormCard(title = "📅  Date") {
                OutlinedTextField(
                    value = selectedDate,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Check-in Date") },
                    trailingIcon = {
                        IconButton(onClick = { showDatePicker = true }) {
                            Icon(Icons.Filled.CalendarMonth, contentDescription = "Pick date", tint = PurplePrimary)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            // Mood Dropdown (Form Guideline 1: dropdown for constrained choices)
            FormCard(title = "😊  How are you feeling?") {
                ExposedDropdownMenuBox(
                    expanded = moodDropdownExpanded,
                    onExpandedChange = { moodDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = selectedMood,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Select Mood") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = moodDropdownExpanded) },
                        placeholder = { Text("Choose your current mood") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = moodDropdownExpanded,
                        onDismissRequest = { moodDropdownExpanded = false }
                    ) {
                        moodOptions.forEach { mood ->
                            DropdownMenuItem(
                                text = { Text(mood) },
                                onClick = {
                                    selectedMood = mood
                                    moodDropdownExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            // Stress Level RadioButtons (Form Guideline 1)
            FormCard(title = "⚡  Stress Level") {
                Column(modifier = Modifier.selectableGroup()) {
                    stressOptions.forEach { option ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = stressLevel == option,
                                    onClick = { stressLevel = option },
                                    role = Role.RadioButton
                                )
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = stressLevel == option,
                                onClick = null,
                                colors = RadioButtonDefaults.colors(selectedColor = PurplePrimary)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = option, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            // Sleep Slider (Form Guideline 1)
            FormCard(title = "😴  Sleep Duration") {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Hours slept last night",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${sleepHours.toInt()} hrs",
                            fontWeight = FontWeight.SemiBold,
                            color = PurplePrimary,
                            fontSize = 16.sp
                        )
                    }
                    Slider(
                        value = sleepHours,
                        onValueChange = { sleepHours = it },
                        valueRange = 0f..12f,
                        steps = 11,
                        colors = SliderDefaults.colors(thumbColor = PurplePrimary, activeTrackColor = PurplePrimary),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("0 hrs", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("12 hrs", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            // Notes field (Form Guideline 2: inline validation + helper text)
            FormCard(title = "📝  Notes (Optional)") {
                OutlinedTextField(
                    value = notes,
                    onValueChange = { if (it.length <= 300) notes = it },
                    label = { Text("How was your day?") },
                    placeholder = { Text("Describe what influenced your mood today...") },
                    supportingText = { Text("${notes.length}/300 characters") },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            // Save button
            Button(
                onClick = onSaveClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary)
            ) {
                Text("Save Check-In", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun FormCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 10.dp)
            )
            content()
        }
    }
}
