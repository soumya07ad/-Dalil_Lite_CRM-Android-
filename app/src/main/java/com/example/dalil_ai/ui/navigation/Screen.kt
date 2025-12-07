package com.example.dalil_ai.ui.navigation

/**
 * Sealed class representing navigation routes in the app.
 */
sealed class Screen(val route: String) {
    object PeopleList : Screen("people_list")
    object CreatePerson : Screen("create_person")
    object TasksList : Screen("tasks_list")
    object CreateTask : Screen("create_task")
}

/**
 * Bottom navigation tabs.
 */
enum class BottomNavTab(val route: String, val title: String) {
    PEOPLE("people_list", "People"),
    TASKS("tasks_list", "Tasks")
}
