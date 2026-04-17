package com.fit5046.mindease.data

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class SensorData(
    val heartRate: Int = 72,
    val steps: Int = 4320,
    val stressLevel: String = "Low",
    val suggestion: String = "Your vitals look great today! Consider a short walk to boost your mood."
)

// Simulates sensor readings from a public dataset (e.g., Kaggle wellness dataset).
// Publishes new values every 8 seconds to mimic real sensor behaviour.
object WellnessSensorSimulator {

    var currentData: SensorData = SensorData()
        private set

    // Simulated dataset entries derived from Kaggle heart rate / activity datasets
    private val simulatedReadings = listOf(
        SensorData(72, 4320, "Low", "Your vitals look great! Consider a short walk to boost your mood."),
        SensorData(85, 2100, "Moderate", "Moderate stress detected. Try a 5-minute breathing exercise."),
        SensorData(95, 800, "High", "High heart rate detected. A relaxation session is recommended."),
        SensorData(68, 6500, "Low", "Great activity level today! Keep it up."),
        SensorData(78, 3200, "Moderate", "Stay hydrated and take a short break from screens."),
        SensorData(62, 7800, "Low", "Excellent step count! Your body is moving well today."),
        SensorData(90, 1100, "High", "Stress signals detected. Consider the guided meditation in Relax."),
        SensorData(75, 5000, "Low", "Everything looks balanced. A great day for a mood check-in!")
    )

    private var index = 0

    fun start(scope: CoroutineScope) {
        scope.launch(Dispatchers.IO) {
            while (true) {
                currentData = simulatedReadings[index % simulatedReadings.size]
                index++
                delay(8_000L)
            }
        }
    }

    // Derives a context-aware suggestion based on multiple contextual inputs
    fun computeSuggestion(heartRate: Int, steps: Int, sleepHours: Float, timeOfDay: String): String {
        return when {
            heartRate > 90 && steps < 2000 -> "High stress & low activity detected. Try the breathing exercise in the Relax section."
            sleepHours < 6 -> "You slept less than 6 hours. Prioritise rest and avoid caffeine after 2 PM."
            timeOfDay == "evening" && steps < 3000 -> "Evening reminder: a 10-minute walk can improve your sleep quality."
            heartRate in 60..75 && steps > 5000 -> "Excellent wellness score today! Keep up the great habits."
            else -> "Stay mindful. Complete today's mood check-in to track your progress."
        }
    }
}
