package com.example.raksha_kavach.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyTipScreen(onNavigateUp: () -> Unit) {
    // Simulated GenAI safety tips — in production this would call an LLM API
    val tips = listOf(
        SafetyTip(
            "Always Inspect Before You Work",
            "Before beginning any task, take 2 minutes to inspect all your PPE. Check for cracks in helmets, tears in gloves, and worn-out boot soles. A quick inspection can prevent serious injuries.",
            "General Safety"
        ),
        SafetyTip(
            "Welding: Protect Your Eyes First",
            "Welding produces intense ultraviolet and infrared radiation. Always use a proper face shield with the correct shade number. Flash burns to the eyes (arc eye) can cause temporary blindness and extreme pain.",
            "Welding"
        ),
        SafetyTip(
            "Working at Heights: Three Points of Contact",
            "When climbing ladders or scaffolding, always maintain three points of contact. This means two hands and one foot, or two feet and one hand. Always secure your safety harness before starting work.",
            "Height Work"
        ),
        SafetyTip(
            "Trench Safety: Watch for Cave-ins",
            "Trenches deeper than 5 feet require protective systems. Never enter an unprotected trench. Look for signs of instability: cracking, bulging, or water seepage in the walls.",
            "Digging Trench"
        ),
        SafetyTip(
            "Heat Stress Prevention",
            "In hot conditions, drink water every 15–20 minutes. Watch for signs of heat exhaustion: heavy sweating, weakness, cold/pale skin, nausea. Stop work immediately if symptoms appear.",
            "General Safety"
        ),
        SafetyTip(
            "Report Every Near Miss",
            "Near misses are free lessons. Every unreported near miss is a missed opportunity to prevent a real accident. If something almost went wrong, speak up — you could save a life.",
            "General Safety"
        )
    )

    var currentTipIndex by remember { mutableIntStateOf((0..tips.lastIndex).random()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Safety Tips") },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { currentTipIndex = (currentTipIndex + 1) % tips.size }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Next Tip")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            val tip = tips[currentTipIndex]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "🤖 AI-Generated Safety Tip",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = tip.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    AssistChip(
                        onClick = {},
                        label = { Text(tip.category) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = tip.body,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                        lineHeight = MaterialTheme.typography.bodyLarge.lineHeight
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { currentTipIndex = (currentTipIndex + 1) % tips.size },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate Another Tip", color = MaterialTheme.colorScheme.onPrimary)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "About This Feature",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "These safety tips are designed to educate workers about best practices. " +
                                "In a production environment, this feature would connect to a GenAI model (e.g., Gemini API) " +
                                "to generate personalized, context-aware safety recommendations based on the worker's task, " +
                                "weather conditions, and incident history.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}

private data class SafetyTip(val title: String, val body: String, val category: String)
