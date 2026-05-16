package com.example.raksha_kavach.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RiskMeter(totalGear: Int, checkedGear: Int) {
    val unchecked = totalGear - checkedGear
    val riskFraction = if (totalGear > 0) unchecked.toFloat() / totalGear.toFloat() else 0f

    val riskLevel = when {
        riskFraction == 0f -> "Safe"
        riskFraction <= 0.33f -> "Low Risk"
        riskFraction <= 0.66f -> "Medium Risk"
        else -> "Likely Injury"
    }

    val riskColor by animateColorAsState(
        targetValue = when {
            riskFraction == 0f -> Color(0xFF4CAF50)
            riskFraction <= 0.33f -> Color(0xFFFFC107)
            riskFraction <= 0.66f -> Color(0xFFFF9800)
            else -> Color(0xFFF44336)
        },
        animationSpec = tween(500),
        label = "riskColor"
    )

    val animatedFraction by animateFloatAsState(
        targetValue = riskFraction,
        animationSpec = tween(600),
        label = "riskBar"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Risk Meter",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = riskLevel,
                color = riskColor,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF333333))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(animatedFraction)
                    .clip(RoundedCornerShape(12.dp))
                    .background(riskColor)
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "$checkedGear / $totalGear gear checked",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
    }
}
