package com.example.raksha_kavach.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.raksha_kavach.model.SafetyGear
import com.example.raksha_kavach.model.TaskRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen(taskId: String, onNavigateUp: () -> Unit) {
    val task = TaskRepository.getTaskById(taskId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Worker Avatar — ${task?.name ?: "Unknown"}") },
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
        if (task == null) {
            Box(modifier = Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Task not found", color = MaterialTheme.colorScheme.onSurface)
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Mandatory PPE for ${task.name}",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Simulated 2D avatar drawn on Canvas
            Canvas(
                modifier = Modifier
                    .size(260.dp, 380.dp)
            ) {
                drawWorkerAvatar(task.mandatoryGear)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Gear legend
            Text(
                text = "Required Gear:",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            task.mandatoryGear.forEach { gear ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Canvas(modifier = Modifier.size(12.dp)) {
                        drawCircle(color = gearColor(gear))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = gear.displayName,
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White
                    )
                }
            }
        }
    }
}

private fun gearColor(gear: SafetyGear): Color = when (gear) {
    SafetyGear.HELMET -> Color(0xFFFFC107)
    SafetyGear.GLOVES -> Color(0xFF2196F3)
    SafetyGear.BOOTS -> Color(0xFF795548)
    SafetyGear.GOGGLES -> Color(0xFF00BCD4)
    SafetyGear.HARNESS -> Color(0xFFFF5722)
    SafetyGear.FACE_SHIELD -> Color(0xFF9C27B0)
}

private fun DrawScope.drawWorkerAvatar(gear: List<SafetyGear>) {
    val bodyColor = Color(0xFF616161)
    val skinColor = Color(0xFFFFCC80)
    val centerX = size.width / 2

    // Head
    drawCircle(color = skinColor, radius = 38f, center = Offset(centerX, 60f))

    // Helmet if required
    if (gear.contains(SafetyGear.HELMET)) {
        drawRoundRect(
            color = gearColor(SafetyGear.HELMET),
            topLeft = Offset(centerX - 44f, 18f),
            size = Size(88f, 50f),
            cornerRadius = CornerRadius(20f, 20f)
        )
    }

    // Torso
    drawRoundRect(
        color = bodyColor,
        topLeft = Offset(centerX - 55f, 100f),
        size = Size(110f, 140f),
        cornerRadius = CornerRadius(12f, 12f)
    )

    // Harness if required
    if (gear.contains(SafetyGear.HARNESS)) {
        val harnessColor = gearColor(SafetyGear.HARNESS)
        // Straps
        drawRect(color = harnessColor, topLeft = Offset(centerX - 40f, 100f), size = Size(10f, 140f))
        drawRect(color = harnessColor, topLeft = Offset(centerX + 30f, 100f), size = Size(10f, 140f))
        drawRect(color = harnessColor, topLeft = Offset(centerX - 40f, 160f), size = Size(80f, 10f))
    }

    // Arms
    drawRoundRect(color = bodyColor, topLeft = Offset(centerX - 80f, 108f), size = Size(25f, 100f), cornerRadius = CornerRadius(8f))
    drawRoundRect(color = bodyColor, topLeft = Offset(centerX + 55f, 108f), size = Size(25f, 100f), cornerRadius = CornerRadius(8f))

    // Hands / Gloves
    val handColor = if (gear.contains(SafetyGear.GLOVES)) gearColor(SafetyGear.GLOVES) else skinColor
    drawCircle(color = handColor, radius = 14f, center = Offset(centerX - 67f, 218f))
    drawCircle(color = handColor, radius = 14f, center = Offset(centerX + 67f, 218f))

    // Legs
    drawRoundRect(color = Color(0xFF424242), topLeft = Offset(centerX - 40f, 242f), size = Size(30f, 100f), cornerRadius = CornerRadius(8f))
    drawRoundRect(color = Color(0xFF424242), topLeft = Offset(centerX + 10f, 242f), size = Size(30f, 100f), cornerRadius = CornerRadius(8f))

    // Boots
    val bootColor = if (gear.contains(SafetyGear.BOOTS)) gearColor(SafetyGear.BOOTS) else Color(0xFF424242)
    drawRoundRect(color = bootColor, topLeft = Offset(centerX - 45f, 335f), size = Size(40f, 26f), cornerRadius = CornerRadius(6f))
    drawRoundRect(color = bootColor, topLeft = Offset(centerX + 5f, 335f), size = Size(40f, 26f), cornerRadius = CornerRadius(6f))

    // Face Shield / Goggles
    if (gear.contains(SafetyGear.FACE_SHIELD)) {
        drawRoundRect(
            color = gearColor(SafetyGear.FACE_SHIELD).copy(alpha = 0.5f),
            topLeft = Offset(centerX - 34f, 38f),
            size = Size(68f, 42f),
            cornerRadius = CornerRadius(8f)
        )
    } else if (gear.contains(SafetyGear.GOGGLES)) {
        drawRoundRect(
            color = gearColor(SafetyGear.GOGGLES),
            topLeft = Offset(centerX - 30f, 48f),
            size = Size(60f, 16f),
            cornerRadius = CornerRadius(8f)
        )
    }
}
