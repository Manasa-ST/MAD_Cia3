package com.example.cia3_2547133

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cia3_2547133.data.entity.Task
import com.example.cia3_2547133.ui.Screen
import com.example.cia3_2547133.ui.screens.AddTaskScreen
import com.example.cia3_2547133.ui.screens.ManageTaskScreen
import com.example.cia3_2547133.ui.screens.TaskListScreen
import com.example.cia3_2547133.ui.theme.*
import com.example.cia3_2547133.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Cia3_2547133Theme {
                TaskManagerApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskManagerApp() {
    val navController = rememberNavController()
    val viewModel: TaskViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    var taskToEdit by remember { mutableStateOf<Task?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "Task Manager", 
                        fontWeight = FontWeight.Bold,
                        color = White
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = White)
                    }
                },
                actions = {
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent
                ),
                modifier = Modifier.background(
                    brush = Brush.verticalGradient(listOf(Black, DarkerRed))
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = DarkGrey,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Tasks") },
                    label = { Text("Tasks") },
                    selected = currentRoute == Screen.Tasks.route,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = White,
                        selectedTextColor = LightRed,
                        indicatorColor = DeepRed,
                        unselectedIconColor = Grey,
                        unselectedTextColor = Grey
                    ),
                    onClick = {
                        navController.navigate(Screen.Tasks.route) {
                            popUpTo(navController.graph.startDestinationId)
                            launchSingleTop = true
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Manage") },
                    label = { Text("Manage") },
                    selected = currentRoute == Screen.Manage.route,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = White,
                        selectedTextColor = LightRed,
                        indicatorColor = DeepRed,
                        unselectedIconColor = Grey,
                        unselectedTextColor = Grey
                    ),
                    onClick = {
                        navController.navigate(Screen.Manage.route) {
                            popUpTo(navController.graph.startDestinationId)
                            launchSingleTop = true
                        }
                    }
                )
            }
        },
        floatingActionButton = {
            if (currentRoute == Screen.Tasks.route) {
                FloatingActionButton(
                    onClick = {
                        taskToEdit = null
                        navController.navigate(Screen.AddTask.route)
                    },
                    containerColor = Color.Transparent,
                    contentColor = White,
                    shape = RoundedCornerShape(16.dp),
                    elevation = FloatingActionButtonDefaults.elevation(0.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(
                                brush = Brush.linearGradient(RedGradient),
                                shape = RoundedCornerShape(16.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add, 
                            contentDescription = "Add Task",
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Tasks.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Tasks.route) {
                TaskListScreen(
                    viewModel = viewModel,
                    onEditTask = { task ->
                        taskToEdit = task
                        navController.navigate(Screen.AddTask.route)
                    }
                )
            }
            composable(Screen.AddTask.route) {
                AddTaskScreen(
                    viewModel = viewModel,
                    taskToEdit = taskToEdit,
                    onTaskSaved = {
                        navController.popBackStack()
                    }
                )
            }
            composable(Screen.Manage.route) {
                ManageTaskScreen(viewModel = viewModel)
            }
        }
    }
}
