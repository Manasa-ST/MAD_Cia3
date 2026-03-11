package com.example.cia3_2547133.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.example.cia3_2547133.data.entity.Task
import com.example.cia3_2547133.ui.components.TaskItem
import com.example.cia3_2547133.ui.theme.Black
import com.example.cia3_2547133.ui.theme.DarkerRed
import com.example.cia3_2547133.ui.theme.DeepRed
import com.example.cia3_2547133.viewmodel.TaskViewModel

@Composable
fun TaskListScreen(viewModel: TaskViewModel, onEditTask: (Task) -> Unit) {
    val tasks by viewModel.allTasks.collectAsState(initial = emptyList())

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Black, DarkerRed, DeepRed)
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tasks) { task ->
                TaskItem(
                    task = task,
                    onDelete = { viewModel.deleteTask(task) },
                    onEdit = { onEditTask(task) }
                )
            }
        }
    }
}
