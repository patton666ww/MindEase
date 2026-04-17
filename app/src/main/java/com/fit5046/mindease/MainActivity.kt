package com.fit5046.mindease

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fit5046.mindease.navigation.MindEaseNavGraph
import com.fit5046.mindease.ui.theme.MindEaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MindEaseTheme {
                MindEaseNavGraph()
            }
        }
    }
}
