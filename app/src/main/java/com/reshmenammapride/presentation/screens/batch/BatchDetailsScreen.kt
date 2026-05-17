package com.reshmenammapride.presentation.screens.batch

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.reshmenammapride.domain.util.RecommendationEngine
import com.reshmenammapride.presentation.components.ClimateDial
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BatchDetailsScreen(
    batchId: Long,
    onAddClimate: () -> Unit,
    onViewHistory: () -> Unit,
    onViewAnalytics: () -> Unit,
    onBack: () -> Unit,
    viewModel: BatchDetailsViewModel = hiltViewModel()
) {
    val batch by viewModel.batch.collectAsState()
    val entries by viewModel.climateEntries.collectAsState()
    val recommendation by viewModel.recommendation.collectAsState()

    LaunchedEffect(batchId) {
        viewModel.loadBatchDetails(batchId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(batch?.batchName ?: "Batch Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (batch == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    InfoCard(batch!!)
                }

                if (entries.isNotEmpty()) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            val latest = entries.first()
                            ClimateDial(
                                value = latest.temperature,
                                minValue = 10f,
                                maxValue = 45f,
                                unit = "°C",
                                label = "Temp"
                            )
                            ClimateDial(
                                value = latest.humidity,
                                minValue = 20f,
                                maxValue = 100f,
                                unit = "%",
                                label = "Humidity"
                            )
                        }
                    }
                }

                item {
                    recommendation?.let {
                        RecommendationCard(it)
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(onClick = onAddClimate, modifier = Modifier.weight(1f)) {
                            Text("Log Climate")
                        }
                        OutlinedButton(onClick = onViewAnalytics, modifier = Modifier.weight(1f)) {
                            Text("Analytics")
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Recent Entries", style = MaterialTheme.typography.titleMedium)
                        TextButton(onClick = onViewHistory) {
                            Text("See All")
                        }
                    }
                }

                items(entries.take(5)) { entry ->
                    ClimateEntryRow(entry)
                }
            }
        }
    }
}

@Composable
fun InfoCard(batch: com.reshmenammapride.domain.model.SilkwormBatch) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Instar Stage: ${batch.currentInstar}", style = MaterialTheme.typography.titleLarge)
            Text("Age: ${batch.ageInDays} days", style = MaterialTheme.typography.bodyLarge)
            LinearProgressIndicator(
                progress = { (batch.ageInDays / 30f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
            )
            Text("Breed: ${batch.breedType}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun RecommendationCard(rec: RecommendationEngine.Recommendation) {
    val bgColor = when (rec.riskLevel) {
        RecommendationEngine.RiskLevel.SAFE -> Color(0xFFE8F5E9)
        RecommendationEngine.RiskLevel.CAUTION -> Color(0xFFFFF3E0)
        RecommendationEngine.RiskLevel.DANGER -> Color(0xFFFFEBEE)
    }
    
    val textColor = when (rec.riskLevel) {
        RecommendationEngine.RiskLevel.SAFE -> Color(0xFF2E7D32)
        RecommendationEngine.RiskLevel.CAUTION -> Color(0xFFEF6C00)
        RecommendationEngine.RiskLevel.DANGER -> Color(0xFFC62828)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Smart Advice", fontWeight = FontWeight.Bold, color = textColor)
            Spacer(modifier = Modifier.height(4.dp))
            Text(rec.advice, color = textColor)
        }
    }
}

@Composable
fun ClimateEntryRow(entry: com.reshmenammapride.data.local.entity.ClimateEntryEntity) {
    val sdf = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault())
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(sdf.format(java.util.Date(entry.timestamp)), style = MaterialTheme.typography.labelMedium)
                Text("${entry.temperature}°C | ${entry.humidity}% RH", style = MaterialTheme.typography.bodyLarge)
            }
            Text(entry.riskLevel, color = when(entry.riskLevel) {
                "Safe" -> Color(0xFF4CAF50)
                "Caution" -> Color(0xFFFF9800)
                else -> Color(0xFFF44336)
            }, fontWeight = FontWeight.Bold)
        }
    }
}
