package com.reshmenammapride.presentation.screens.analytics

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.patrykandpatrick.vico.compose.axis.horizontal.rememberBottomAxis
import com.patrykandpatrick.vico.compose.axis.vertical.rememberStartAxis
import com.patrykandpatrick.vico.compose.chart.Chart
import com.patrykandpatrick.vico.compose.chart.line.lineChart
import com.patrykandpatrick.vico.core.entry.entryModelOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    batchId: Long,
    onBack: () -> Unit,
    viewModel: AnalyticsViewModel = hiltViewModel()
) {
    val entries by viewModel.entries.collectAsState()

    LaunchedEffect(batchId) {
        viewModel.loadAnalytics(batchId)
    }

    val tempEntries = entries.mapIndexed { index, entry -> index to entry.temperature }
    val humidityEntries = entries.mapIndexed { index, entry -> index to entry.humidity }

    // Use spread operator to pass the list as varargs
    val tempModel = if (tempEntries.isNotEmpty()) {
        entryModelOf(*tempEntries.map { it.second }.toTypedArray())
    } else null

    val humidityModel = if (humidityEntries.isNotEmpty()) {
        entryModelOf(*humidityEntries.map { it.second }.toTypedArray())
    } else null

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Analytics") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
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
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text("Temperature Trend (°C)", style = MaterialTheme.typography.titleMedium)
            if (tempModel != null) {
                Chart(
                    chart = lineChart(),
                    model = tempModel,
                    startAxis = rememberStartAxis(),
                    bottomAxis = rememberBottomAxis(),
                    modifier = Modifier.height(200.dp)
                )
            } else {
                Text("Not enough data for chart.")
            }

            Text("Humidity Trend (%)", style = MaterialTheme.typography.titleMedium)
            if (humidityModel != null) {
                Chart(
                    chart = lineChart(),
                    model = humidityModel,
                    startAxis = rememberStartAxis(),
                    bottomAxis = rememberBottomAxis(),
                    modifier = Modifier.height(200.dp)
                )
            } else {
                Text("Not enough data for chart.")
            }
            
            // Additional stats
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Summary", style = MaterialTheme.typography.titleSmall)
                    Spacer(modifier = Modifier.height(8.dp))
                    val avgTemp = if (entries.isNotEmpty()) entries.map { it.temperature }.average() else 0.0
                    val avgHum = if (entries.isNotEmpty()) entries.map { it.humidity }.average() else 0.0
                    Text("Average Temperature: ${String.format("%.1f", avgTemp)}°C")
                    Text("Average Humidity: ${String.format("%.1f", avgHum)}%")
                }
            }
        }
    }
}
