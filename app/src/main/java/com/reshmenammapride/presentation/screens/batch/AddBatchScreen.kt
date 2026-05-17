package com.reshmenammapride.presentation.screens.batch

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import java.util.Date
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBatchScreen(
    onBatchAdded: () -> Unit,
    viewModel: AddBatchViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var breed by remember { mutableStateOf("") }
    
    // Simplification: In a real app, use a DatePicker
    val startDate = remember { Date() }
    val harvestDate = remember {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, 30)
        cal.time
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("New Silkworm Batch") },
                navigationIcon = {
                    IconButton(onClick = onBatchAdded) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Batch Name (e.g. Batch Oct 2023)") },
                modifier = Modifier.fillMaxWidth()
            )
            
            OutlinedTextField(
                value = breed,
                onValueChange = { breed = it },
                label = { Text("Breed Type (e.g. Bivoltine)") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Text("Start Date: ${startDate}", style = MaterialTheme.typography.bodyMedium)
            Text("Expected Harvest: ${harvestDate}", style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = {
                    if (name.isNotBlank() && breed.isNotBlank()) {
                        viewModel.addBatch(name, breed, startDate, harvestDate, onBatchAdded)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = name.isNotBlank() && breed.isNotBlank()
            ) {
                Text("Create Batch")
            }
        }
    }
}
