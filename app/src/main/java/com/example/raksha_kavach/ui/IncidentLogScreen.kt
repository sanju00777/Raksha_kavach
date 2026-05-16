package com.example.raksha_kavach.ui

import android.app.Application
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.raksha_kavach.data.AppDatabase
import com.example.raksha_kavach.data.NearMiss
import com.example.raksha_kavach.model.TaskRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncidentLogScreen(onNavigateUp: () -> Unit) {
    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val dao = db.nearMissDao()
    val scope = rememberCoroutineScope()

    var selectedTaskId by remember { mutableStateOf(TaskRepository.tasks.first().id) }
    var description by remember { mutableStateOf("") }
    var showHistory by remember { mutableStateOf(false) }
    val allLogs by dao.getAllNearMisses().collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Incident Log") },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Entry form
            item {
                Text("Log a Near Miss", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
            }

            item {
                // Task selector dropdown
                var expanded by remember { mutableStateOf(false) }
                val selectedTask = TaskRepository.getTaskById(selectedTaskId)
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                    OutlinedTextField(
                        value = selectedTask?.name ?: "",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Task") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        TaskRepository.tasks.forEach { task ->
                            DropdownMenuItem(
                                text = { Text(task.name) },
                                onClick = {
                                    selectedTaskId = task.id
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
            }

            item {
                Button(
                    onClick = {
                        if (description.isNotBlank()) {
                            val taskName = TaskRepository.getTaskById(selectedTaskId)?.name ?: ""
                            scope.launch {
                                dao.insert(
                                    NearMiss(
                                        task = taskName,
                                        description = description,
                                        timestamp = System.currentTimeMillis()
                                    )
                                )
                                // Reset safety score on near miss
                                val prefs = context.getSharedPreferences("safety_score", 0)
                                prefs.edit().putInt("streak", 0).apply()
                                description = ""
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Submit Near Miss", color = MaterialTheme.colorScheme.onPrimary)
                }
            }

            // Divider + history toggle
            item {
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = { showHistory = !showHistory },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (showHistory) "Hide History" else "Show History")
                }
            }

            if (showHistory) {
                items(allLogs) { log ->
                    IncidentLogItem(log)
                }
            }
        }
    }
}

@Composable
fun IncidentLogItem(nearMiss: NearMiss) {
    val dateFormat = remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()) }
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(nearMiss.task, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
            Text(nearMiss.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(
                dateFormat.format(Date(nearMiss.timestamp)),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}
