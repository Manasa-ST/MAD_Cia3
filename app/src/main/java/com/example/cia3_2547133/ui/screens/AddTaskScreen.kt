package com.example.cia3_2547133.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cia3_2547133.data.entity.Task
import com.example.cia3_2547133.ui.theme.*
import com.example.cia3_2547133.viewmodel.TaskViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    viewModel: TaskViewModel,
    taskToEdit: Task? = null,
    onTaskSaved: () -> Unit
) {
    var title by remember { mutableStateOf(taskToEdit?.title ?: "") }
    var description by remember { mutableStateOf(taskToEdit?.description ?: "") }
    var dueDate by remember { mutableStateOf(taskToEdit?.dueDate ?: "") }
    
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    val dateFormatter = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()) }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        dueDate = dateFormatter.format(Date(it))
                    }
                    showDatePicker = false
                }) {
                    Text("OK", color = DeepRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel", color = Grey)
                }
            },
            colors = DatePickerDefaults.colors(
                containerColor = DarkGrey
            )
        ) {
            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    titleContentColor = White,
                    headlineContentColor = White,
                    weekdayContentColor = Grey,
                    subheadContentColor = Grey,
                    yearContentColor = White,
                    currentYearContentColor = LightRed,
                    selectedYearContentColor = White,
                    selectedYearContainerColor = DeepRed,
                    dayContentColor = White,
                    selectedDayContainerColor = DeepRed,
                    selectedDayContentColor = White,
                    todayContentColor = LightRed,
                    todayDateBorderColor = LightRed
                )
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Black, DarkerRed, DeepRed)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = if (taskToEdit == null) "Create New Task" else "Update Task",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = White
            )

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Task Title", color = Grey) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = DeepRed,
                    unfocusedBorderColor = Grey,
                    focusedTextColor = White,
                    unfocusedTextColor = White
                ),
                shape = RoundedCornerShape(12.dp)
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description", color = Grey) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = DeepRed,
                    unfocusedBorderColor = Grey,
                    focusedTextColor = White,
                    unfocusedTextColor = White
                ),
                shape = RoundedCornerShape(12.dp)
            )

            OutlinedTextField(
                value = dueDate,
                onValueChange = { },
                label = { Text("Due Date", color = Grey) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDatePicker = true },
                enabled = false,
                readOnly = true,
                trailingIcon = {
                    Icon(
                        Icons.Default.DateRange,
                        contentDescription = "Select Date",
                        tint = DeepRed,
                        modifier = Modifier.clickable { showDatePicker = true }
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    disabledBorderColor = Grey,
                    disabledLabelColor = Grey,
                    disabledTextColor = White,
                    disabledTrailingIconColor = DeepRed
                ),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        val task = Task(
                            taskId = taskToEdit?.taskId ?: 0,
                            title = title,
                            description = description,
                            dueDate = dueDate
                        )
                        if (taskToEdit == null) {
                            viewModel.addTask(task)
                        } else {
                            viewModel.updateTask(task)
                        }
                        onTaskSaved()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DeepRed,
                    contentColor = White
                )
            ) {
                Text(
                    text = if (taskToEdit == null) "SAVE TASK" else "UPDATE TASK",
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}
