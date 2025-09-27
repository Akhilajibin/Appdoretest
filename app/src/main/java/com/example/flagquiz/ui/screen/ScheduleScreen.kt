package com.example.flagquiz.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.example.flagquiz.util.OutlinedTitle
import com.example.flagquiz.util.TimeInputRow


@Composable
fun ScheduleScreen(onStart: (Long) -> Unit) {
    var hours by remember { mutableStateOf("0") }
    var minutes by remember { mutableStateOf("0") }
    var seconds by remember { mutableStateOf("20") }

    val totalMillis = remember(hours, minutes, seconds) {
        val h = hours.toIntOrNull() ?: 0
        val m = minutes.toIntOrNull() ?: 0
        val s = seconds.toIntOrNull() ?: 0
        (h * 3600 + m * 60 + s) * 1000L
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top
    ) {
        // Top App Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .background(Color(0xFFFF5722)),
            contentAlignment = Alignment.Center
        ) {
            OutlinedTitle("FLAGS CHALLENGE")
        }

        Spacer(Modifier.height(32.dp))

        // Subtitle
        Text(
            text = "CHALLENGE SCHEDULE",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color.Black
            ),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(32.dp))

        // Hour, Minute, Second in a Row

        TimeInputRow(
            hours = hours,
            minutes = minutes,
            seconds = seconds,
            onHoursChange = { hours = it },
            onMinutesChange = { minutes = it },
            onSecondsChange = { seconds = it }
        )


        Spacer(Modifier.height(40.dp))

        // Save button
        Button(
            onClick = { if (totalMillis > 0) onStart(totalMillis) },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .fillMaxWidth(0.6f)
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF5722),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(10.dp),
            enabled = totalMillis > 0
        ) {
            Text("Save", fontWeight = FontWeight.Bold)
        }
    }
}


