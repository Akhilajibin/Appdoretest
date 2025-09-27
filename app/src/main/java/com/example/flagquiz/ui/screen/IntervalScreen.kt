package com.example.flagquiz.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay


/* ---------- Interval ---------- */
/* ---------- Interval ---------- */
@Composable
fun IntervalScreen(timeLeft: Int) {
    var t by remember { mutableStateOf(timeLeft) }

    LaunchedEffect(timeLeft) {
        t = timeLeft
        while (t > 0) {
            delay(1000)
            t -= 1
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Next question in",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.Gray
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "$t",
                style = MaterialTheme.typography.displayLarge.copy(
                    color = Color(0xFF2196F3)
                ),
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "seconds",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray
            )
        }
    }
}
