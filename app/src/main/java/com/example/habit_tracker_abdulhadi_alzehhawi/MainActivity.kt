package com.example.habit_tracker_abdulhadi_alzehhawi
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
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
            onAddHabit = { }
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