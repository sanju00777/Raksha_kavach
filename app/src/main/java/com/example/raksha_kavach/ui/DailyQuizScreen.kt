package com.example.raksha_kavach.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.raksha_kavach.model.QuizQuestion
import com.example.raksha_kavach.model.QuizRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyQuizScreen(onNavigateUp: () -> Unit) {
    val questions = remember { QuizRepository.getDailyQuestions(3) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableIntStateOf(-1) }
    var hasAnswered by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var quizFinished by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daily Safety Quiz") },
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
        if (quizFinished) {
            // Results
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Quiz Complete!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Score: $score / ${questions.size}",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                val feedback = when {
                    score == questions.size -> "Excellent! Perfect safety knowledge!"
                    score >= questions.size / 2 -> "Good job! Keep learning."
                    else -> "Review your safety training."
                }
                Text(text = feedback, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = onNavigateUp) {
                    Text("Done", color = MaterialTheme.colorScheme.onPrimary)
                }
            }
        } else {
            val q = questions[currentIndex]
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                // Progress
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size },
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = Color(0xFF333333)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Question ${currentIndex + 1} of ${questions.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = q.question,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(20.dp))

                q.options.forEachIndexed { index, option ->
                    val bgColor = when {
                        !hasAnswered -> {
                            if (selectedOption == index) MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                            else MaterialTheme.colorScheme.surface
                        }
                        index == q.correctIndex -> Color(0xFF4CAF50).copy(alpha = 0.3f)
                        index == selectedOption -> Color(0xFFF44336).copy(alpha = 0.3f)
                        else -> MaterialTheme.colorScheme.surface
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = bgColor),
                        onClick = {
                            if (!hasAnswered) {
                                selectedOption = index
                            }
                        }
                    ) {
                        Text(
                            text = option,
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                if (!hasAnswered) {
                    Button(
                        onClick = {
                            if (selectedOption >= 0) {
                                hasAnswered = true
                                if (selectedOption == q.correctIndex) score++
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = selectedOption >= 0
                    ) {
                        Text("Submit Answer", color = MaterialTheme.colorScheme.onPrimary)
                    }
                } else {
                    // Feedback
                    val isCorrect = selectedOption == q.correctIndex
                    Text(
                        text = if (isCorrect) "✓ Correct!" else "✗ Wrong — The answer is: ${q.options[q.correctIndex]}",
                        color = if (isCorrect) Color(0xFF4CAF50) else Color(0xFFF44336),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Button(
                        onClick = {
                            if (currentIndex < questions.size - 1) {
                                currentIndex++
                                selectedOption = -1
                                hasAnswered = false
                            } else {
                                quizFinished = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (currentIndex < questions.size - 1) "Next Question" else "See Results",
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }
    }
}
