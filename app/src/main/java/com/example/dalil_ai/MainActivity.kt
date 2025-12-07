package com.example.dalil_ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dalil_ai.ui.navigation.DalilApp
import com.example.dalil_ai.ui.theme.DalilTheme
import com.example.dalil_ai.ui.viewmodel.PeopleViewModel
import com.example.dalil_ai.ui.viewmodel.TasksViewModel

/**
 * Main activity for the Dalil CRM app.
 * Single-activity architecture using Jetpack Compose and Navigation Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            DalilTheme {
                // Create ViewModels
                val peopleViewModel: PeopleViewModel = viewModel()
                val tasksViewModel: TasksViewModel = viewModel()
                
                // Render main app with navigation
                DalilApp(
                    peopleViewModel = peopleViewModel,
                    tasksViewModel = tasksViewModel
                )
            }
        }
    }
}