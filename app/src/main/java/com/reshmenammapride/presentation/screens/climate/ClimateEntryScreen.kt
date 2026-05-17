package com.reshmenammapride.presentation.screens.climate

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClimateEntryScreen(
    batchId: Long,
    onEntrySaved: () -> Unit,
    viewModel: ClimateEntryViewModel = hiltViewModel()
) {
    var temp by remember { mutableStateOf("") }
    var humidity by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Log Climate Data") },
                navigationIcon = {
                    IconButton(onClick = onEntrySaved) {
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
                value = temp,
                onValueChange = { if (it.isEmpty() || it.toFloatOrNull() != null) temp = it },
                label = { Text("Temperature (°C)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = humidity,
                onValueChange = { if (it.isEmpty() || it.toFloatOrNull() != null) humidity = it },
                label = { Text("Humidity (%)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    val t = temp.toFloatOrNull() ?: 0f
                    val h = humidity.toFloatOrNull() ?: 0f
                    if (t in 10f..45f && h in 20f..100f) {
                        viewModel.saveClimateEntry(batchId, t, h, onEntrySaved)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = temp.isNotBlank() && humidity.isNotBlank()
            ) {
                Text("Save Entry")
            }
        }
    }
}
