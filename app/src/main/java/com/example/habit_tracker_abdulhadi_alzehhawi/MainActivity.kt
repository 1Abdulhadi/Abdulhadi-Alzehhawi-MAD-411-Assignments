package com.example.habit_tracker_abdulhadi_alzehhawi

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

data class Habit(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val isCompleted: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                HabitTrackerApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitTrackerApp() {
    val habits = remember { mutableStateListOf<Habit>() }

    var habitInput by rememberSaveable { mutableStateOf("") }

    var hasTriedSubmit by rememberSaveable { mutableStateOf(false) }

    val context = LocalContext.current

    val trimmedInput = habitInput.trim()

    val isDuplicate = habits.any { it.title.equals(trimmedInput, ignoreCase = true) }

    val showError = hasTriedSubmit && (trimmedInput.isEmpty() || isDuplicate)

    val errorMessage = when {
        trimmedInput.isEmpty() -> "Habit title cannot be empty"
        isDuplicate -> "That habit already exists"
        else -> ""
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Student Habit Tracker") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    hasTriedSubmit = true

                    when {
                        trimmedInput.isEmpty() -> {
                        }
                        isDuplicate -> {
                        }
                        else -> {
                            habits.add(Habit(title = trimmedInput))
                            habitInput = ""
                            hasTriedSubmit = false
                            Toast.makeText(context, "Habit added!", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add habit")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            HabitInputSection(
                habitInput = habitInput,
                onHabitInputChange = {
                    habitInput = it
                    hasTriedSubmit = false
                },
                isError = showError,
                errorMessage = errorMessage
            )

            Spacer(modifier = Modifier.height(16.dp))

            HabitList(
                habits = habits,
                onToggleComplete = { index ->
                    habits[index] = habits[index].copy(isCompleted = !habits[index].isCompleted)
                },
                onDeleteHabit = { index ->
                    habits.removeAt(index)
                }
            )
        }
    }
}

@Composable
fun HabitInputSection(
    habitInput: String,
    onHabitInputChange: (String) -> Unit,
    isError: Boolean,
    errorMessage: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = habitInput,
            onValueChange = onHabitInputChange,
            label = { Text("Enter a new habit") },
            isError = isError,
            modifier = Modifier.fillMaxWidth()
        )

        if (isError && errorMessage.isNotBlank()) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun HabitList(
    habits: List<Habit>,
    onToggleComplete: (Int) -> Unit,
    onDeleteHabit: (Int) -> Unit
) {
    if (habits.isEmpty()) {
        Text("No habits yet. Add one using the button below.")
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = habits,
            key = { habit -> habit.id }
        ) { habit ->
            val index = habits.indexOf(habit)
            HabitItem(
                habit = habit,
                onToggleComplete = { onToggleComplete(index) },
                onDelete = { onDeleteHabit(index) }
            )
        }
    }
}

@Composable
fun HabitItem(
    habit: Habit,
    onToggleComplete: () -> Unit,
    onDelete: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = habit.title,
                textDecoration = if (habit.isCompleted) TextDecoration.LineThrough else null,
                color = if (habit.isCompleted) Color.Gray else Color.Black,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            )

            Button(onClick = onToggleComplete) {
                Text("Completed")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = onDelete) {
                Text("Delete")
            }
        }
    }
}