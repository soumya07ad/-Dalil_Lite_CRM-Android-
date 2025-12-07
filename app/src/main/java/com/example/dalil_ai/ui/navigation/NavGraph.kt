package com.example.dalil_ai.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dalil_ai.ui.people.CreatePersonScreen
import com.example.dalil_ai.ui.people.PeopleListScreen
import com.example.dalil_ai.ui.tasks.CreateTaskScreen
import com.example.dalil_ai.ui.tasks.TasksListScreen
import com.example.dalil_ai.ui.viewmodel.PeopleViewModel
import com.example.dalil_ai.ui.viewmodel.TasksViewModel

/**
 * Main app composable with bottom navigation and NavHost.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DalilApp(
    peopleViewModel: PeopleViewModel,
    tasksViewModel: TasksViewModel
) {
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.PeopleList.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            // People screens
            composable(Screen.PeopleList.route) {
                PeopleListScreen(
                    viewModel = peopleViewModel,
                    onNavigateToCreate = {
                        navController.navigate(Screen.CreatePerson.route)
                    }
                )
            }
            
            composable(Screen.CreatePerson.route) {
                CreatePersonScreen(
                    viewModel = peopleViewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
            
            // Tasks screens
            composable(Screen.TasksList.route) {
                TasksListScreen(
                    viewModel = tasksViewModel,
                    onNavigateToCreate = {
                        navController.navigate(Screen.CreateTask.route)
                    }
                )
            }
            
            composable(Screen.CreateTask.route) {
                CreateTaskScreen(
                    viewModel = tasksViewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

/**
 * Bottom navigation bar with People and Tasks tabs.
 */
@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "People") },
            label = { Text("People") },
            selected = currentRoute == Screen.PeopleList.route,
            onClick = {
                if (currentRoute != Screen.PeopleList.route) {
                    navController.navigate(Screen.PeopleList.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }
        )
        
        NavigationBarItem(
            icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Tasks") },
            label = { Text("Tasks") },
            selected = currentRoute == Screen.TasksList.route,
            onClick = {
                if (currentRoute != Screen.TasksList.route) {
                    navController.navigate(Screen.TasksList.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }
        )
    }
}
