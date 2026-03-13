package com.example.habit_tracker_abdulhadi_alzehhawi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HabitTrackerApp()
        }
    }
}

@Composable
fun HabitTrackerApp() {
    var habitInput by remember { mutableStateOf("") }
    val habits = remember { mutableStateListOf<Habit>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Student Habit Tracker",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        HabitInputSection(
            habitInput = habitInput,
            onHabitInputChange = { habitInput = it },
            onAddHabit = {
                if (habitInput.isNotBlank()) {
                    habits.add(Habit(name = habitInput))
                    habitInput = ""
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        HabitList(
            habits = habits,
            onToggleComplete = { index ->
                habits[index] = habits[index].copy(isCompleted = !habits[index].isCompleted)
            }
        )
    }
}

@Composable
fun HabitInputSection(
    habitInput: String,
    onHabitInputChange: (String) -> Unit,
    onAddHabit: () -> Unit
) {
    OutlinedTextField(
        value = habitInput,
        onValueChange = onHabitInputChange,
        label = { Text("Enter a new habit") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    Button(
        onClick = onAddHabit,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Add Habit")
    }
}

@Composable
fun HabitList(
    habits: List<Habit>,
    onToggleComplete: (Int) -> Unit
) {
    LazyColumn {
        items(habits.size) { index ->
            HabitItem(
                habit = habits[index],
                onToggleComplete = { onToggleComplete(index) }
            )
        }
    }
}

@Composable
fun HabitItem(
    habit: Habit,
    onToggleComplete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = habit.name,
            fontSize = 18.sp,
            textDecoration = if (habit.isCompleted) TextDecoration.LineThrough else null,
            color = if (habit.isCompleted) Color.Gray else Color.Black,
            modifier = Modifier.weight(1f)
        )

        Button(onClick = onToggleComplete) {
            Text("Completed")
        }
    }
}

data class Habit(
    val name: String,
    val isCompleted: Boolean = false
)