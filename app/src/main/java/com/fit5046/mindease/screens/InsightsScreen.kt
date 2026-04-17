package com.fit5046.mindease.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fit5046.mindease.ui.theme.CardBackground
import com.fit5046.mindease.ui.theme.PurplePrimary

@Composable
fun InsightsScreen() {
    // Sample 7-day mood scores (1=Sad, 5=Happy)
    val moodScores = listOf(3f, 2f, 4f, 3f, 5f, 4f, 4f)
    val sleepScores = listOf(6.5f, 5.5f, 8f, 6.5f, 8.5f, 7f, 7.5f)
    val dayLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F0FF))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Weekly Insights",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = PurplePrimary
        )
        Text(
            text = "Apr 11 – Apr 17, 2026",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Summary stats row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            InsightStatCard(
                modifier = Modifier.weight(1f),
                label = "Avg Mood",
                value = "3.6/5",
                emoji = "😊",
                color = Color(0xFFEDE7F6)
            )
            InsightStatCard(
                modifier = Modifier.weight(1f),
                label = "Avg Sleep",
                value = "7.1 hrs",
                emoji = "😴",
                color = Color(0xFFE3F2FD)
            )
            InsightStatCard(
                modifier = Modifier.weight(1f),
                label = "Check-ins",
                value = "7/7",
                emoji = "🔥",
                color = Color(0xFFFFF8E1)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Mood Trend Chart
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(3.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Mood Trend (7 Days)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Score: 1 (Sad) → 5 (Happy)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))

                MoodLineChart(
                    dataPoints = moodScores,
                    labels = dayLabels,
                    lineColor = PurplePrimary,
                    maxValue = 5f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sleep Trend Chart
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(3.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Sleep Duration (7 Days)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Hours of sleep per night",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))

                MoodLineChart(
                    dataPoints = sleepScores,
                    labels = dayLabels,
                    lineColor = Color(0xFF1976D2),
                    maxValue = 12f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Trend insights cards
        Text(
            text = "AI-Powered Insights",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(10.dp))

        TrendInsightCard(
            icon = Icons.Filled.TrendingUp,
            iconColor = Color(0xFF4CAF50),
            backgroundColor = Color(0xFFE8F5E9),
            title = "Mood Improving",
            description = "Your mood has improved by 33% compared to last week. Keep up the great habits!"
        )

        Spacer(modifier = Modifier.height(10.dp))

        TrendInsightCard(
            icon = Icons.Filled.TrendingDown,
            iconColor = Color(0xFFF57C00),
            backgroundColor = Color(0xFFFFF3E0),
            title = "Sleep Alert",
            description = "Tuesday's sleep (5.5 hrs) was below the recommended 7–8 hours. Try to maintain consistency."
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Mood distribution
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardBackground),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Mood Distribution",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(12.dp))
                MoodDistributionBar(label = "😄 Happy", percentage = 0.43f, color = Color(0xFF4CAF50))
                Spacer(modifier = Modifier.height(6.dp))
                MoodDistributionBar(label = "😊 Calm", percentage = 0.29f, color = Color(0xFF2196F3))
                Spacer(modifier = Modifier.height(6.dp))
                MoodDistributionBar(label = "😐 Neutral", percentage = 0.14f, color = Color(0xFF9E9E9E))
                Spacer(modifier = Modifier.height(6.dp))
                MoodDistributionBar(label = "😟 Anxious", percentage = 0.14f, color = Color(0xFFFF9800))
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
private fun MoodLineChart(
    dataPoints: List<Float>,
    labels: List<String>,
    lineColor: Color,
    maxValue: Float,
    modifier: Modifier = Modifier
) {
    val dotColor = lineColor
    val fillColor = lineColor.copy(alpha = 0.12f)

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize().padding(bottom = 20.dp)) {
            if (dataPoints.size < 2) return@Canvas

            val width = size.width
            val height = size.height
            val stepX = width / (dataPoints.size - 1)

            fun xFor(i: Int) = i * stepX
            fun yFor(v: Float) = height - (v / maxValue) * height

            // Fill path
            val fillPath = Path().apply {
                moveTo(xFor(0), yFor(dataPoints[0]))
                dataPoints.forEachIndexed { i, v ->
                    if (i > 0) lineTo(xFor(i), yFor(v))
                }
                lineTo(xFor(dataPoints.lastIndex), height)
                lineTo(xFor(0), height)
                close()
            }
            drawPath(fillPath, color = fillColor)

            // Line
            val linePath = Path().apply {
                moveTo(xFor(0), yFor(dataPoints[0]))
                dataPoints.forEachIndexed { i, v ->
                    if (i > 0) lineTo(xFor(i), yFor(v))
                }
            }
            drawPath(linePath, color = lineColor, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))

            // Dots
            dataPoints.forEachIndexed { i, v ->
                drawCircle(color = dotColor, radius = 5.dp.toPx(), center = Offset(xFor(i), yFor(v)))
                drawCircle(color = Color.White, radius = 3.dp.toPx(), center = Offset(xFor(i), yFor(v)))
            }
        }

        // X-axis labels
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            labels.forEach { label ->
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 10.sp
                )
            }
        }
    }
}

@Composable
private fun InsightStatCard(modifier: Modifier, label: String, value: String, emoji: String, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 24.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = PurplePrimary)
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun TrendInsightCard(
    icon: ImageVector,
    iconColor: Color,
    backgroundColor: Color,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
            Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(text = title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, color = iconColor)
                Text(text = description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun MoodDistributionBar(label: String, percentage: Float, color: Color) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(text = label, modifier = Modifier.width(90.dp), style = MaterialTheme.typography.labelSmall)
        LinearProgressIndicator(
            progress = { percentage },
            modifier = Modifier
                .weight(1f)
                .height(10.dp),
            color = color,
            trackColor = Color.LightGray.copy(alpha = 0.3f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "${(percentage * 100).toInt()}%",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.width(30.dp)
        )
    }
}
