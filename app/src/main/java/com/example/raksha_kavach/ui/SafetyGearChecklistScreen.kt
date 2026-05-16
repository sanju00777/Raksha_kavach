package com.example.raksha_kavach.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.raksha_kavach.model.SafetyGear
import com.example.raksha_kavach.model.TaskRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyGearChecklistScreen(taskId: String, onNavigateUp: () -> Unit, onViewAvatar: (String) -> Unit = {}) {
    val task = TaskRepository.getTaskById(taskId)
    if (task == null) {
        Text("Task not found")
        return
    }

    val checkedState = remember { mutableStateMapOf<SafetyGear, Boolean>() }
    val checkedCount by remember { derivedStateOf { checkedState.count { it.value } } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(task.name + " — Safety Gear", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
            // Risk Meter at top
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    RiskMeter(totalGear = task.mandatoryGear.size, checkedGear = checkedCount)
                }
            }

            item {
                Text(
                    text = "Check off each item as you put it on:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            items(task.mandatoryGear) { gear ->
                val isChecked = checkedState[gear] ?: false
                SafetyGearRow(
                    gear = gear,
                    isChecked = isChecked,
                    onCheckedChange = { checked -> checkedState[gear] = checked }
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { onViewAvatar(taskId) },
                    modifier = Modifier.fillMaxWidth(),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Icon(Icons.Outlined.Person, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("View Worker Avatar")
                }
            }

            item {
                Button(
                    onClick = { /* TODO Phase 3 / Finalize */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                        .height(52.dp),
                    enabled = checkedCount == task.mandatoryGear.size
                ) {
                    Text(
                        if (checkedCount == task.mandatoryGear.size) "✓ Ready for Work" else "Check all gear first",
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

private fun gearIcon(gear: SafetyGear): ImageVector = when (gear) {
    SafetyGear.HELMET -> Icons.Outlined.Construction
    SafetyGear.GLOVES -> Icons.Outlined.BackHand
    SafetyGear.BOOTS -> Icons.Outlined.DownhillSkiing
    SafetyGear.GOGGLES -> Icons.Outlined.Visibility
    SafetyGear.HARNESS -> Icons.Outlined.FitnessCenter
    SafetyGear.FACE_SHIELD -> Icons.Outlined.Face
}

@Composable
fun SafetyGearRow(gear: SafetyGear, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (isChecked)
                MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
            else
                MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            1.dp,
            if (isChecked) MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
            else MaterialTheme.colorScheme.outline
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = gearIcon(gear),
                    contentDescription = null,
                    tint = if (isChecked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = gear.displayName,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = if (isChecked) FontWeight.SemiBold else FontWeight.Normal
                )
            }
            Checkbox(
                checked = isChecked,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colorScheme.primary,
                    uncheckedColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
