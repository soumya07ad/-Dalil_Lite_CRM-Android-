package com.example.dalil_ai.ui.people

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dalil_ai.ui.viewmodel.PeopleViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Screen for creating a new person.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePersonScreen(
    viewModel: PeopleViewModel,
    onNavigateBack: () -> Unit
) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    
    var firstNameError by remember { mutableStateOf<String?>(null) }
    var lastNameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    
    // Show error snackbar when there's an error
    LaunchedEffect(errorMessage) {
        errorMessage?.let {
            snackbarHostState.showSnackbar(
                message = it,
                duration = SnackbarDuration.Short
            )
            viewModel.clearError()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Person") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // First Name
            OutlinedTextField(
                value = firstName,
                onValueChange = {
                    firstName = it
                    firstNameError = null
                },
                label = { Text("First Name *") },
                isError = firstNameError != null,
                supportingText = firstNameError?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            )
            
            // Last Name
            OutlinedTextField(
                value = lastName,
                onValueChange = {
                    lastName = it
                    lastNameError = null
                },
                label = { Text("Last Name *") },
                isError = lastNameError != null,
                supportingText = lastNameError?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            )
            
            // Email
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = null
                },
                label = { Text("Email *") },
                isError = emailError != null,
                supportingText = emailError?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Save Button
            Button(
                onClick = {
                    // Validate inputs
                    var isValid = true
                    
                    if (firstName.isBlank()) {
                        firstNameError = "First name is required"
                        isValid = false
                    }
                    
                    if (lastName.isBlank()) {
                        lastNameError = "Last name is required"
                        isValid = false
                    }
                    
                    if (email.isBlank()) {
                        emailError = "Email is required"
                        isValid = false
                    } else if (!email.contains("@")) {
                        emailError = "Invalid email format"
                        isValid = false
                    }
                    
                    if (isValid) {
                        viewModel.createPerson(firstName, lastName, email)
                        // Navigate back after a short delay to allow the list to refresh
                        coroutineScope.launch {
                            delay(500)
                            onNavigateBack()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text("Save Person")
            }
        }
    }
}
