package com.example.cia3_2547133.ui

sealed class Screen(val route: String) {
    object Tasks : Screen("tasks")
    object AddTask : Screen("add_task")
    object Manage : Screen("manage")
}
