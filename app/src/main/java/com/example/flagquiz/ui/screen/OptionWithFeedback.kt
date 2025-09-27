package com.example.flagquiz.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flagquiz.data.model.Option


@Composable
fun OptionWithFeedback(
    option: Option,
    selectedAnswer: Int?,
    correctOptionId: Int,
    remainingTime: Int,
    onAnswer: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
        modifier = modifier
    ) {
        OptionItem(
            option = option,
            isSelected = selectedAnswer == option.id,
            isCorrect = correctOptionId == option.id,
            selectedAnswer = selectedAnswer,
            remainingTime = remainingTime,
            onClick = { onAnswer(option.id) },
            modifier = Modifier.fillMaxWidth()
        )

        // Only show feedback when timer has ended (remainingTime == 0) AND user selected an option
        if (remainingTime == 0 && selectedAnswer != null && selectedAnswer != -1) {
            if (selectedAnswer == option.id) {
                if (correctOptionId == option.id) {
                    FeedbackText("Correct", Color.Green)
                } else {
                    FeedbackText("Wrong", Color.Red)
                }
            } else if (correctOptionId == option.id) {
                FeedbackText("Correct", Color.Green)
            }
        }

        // Show timeout message if no option was selected
        if (remainingTime == 0 && selectedAnswer == -1 && option.id == -1) {
            FeedbackText("Time's Up!", Color.Red)
        }
    }
}

@Composable
fun OptionItem(
    option: Option,
    isSelected: Boolean,
    isCorrect: Boolean,
    selectedAnswer: Int?,
    remainingTime: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when {
        // Timer ended and user selected an option - show correct/wrong colors
        remainingTime == 0 && selectedAnswer != null && selectedAnswer != -1 && isCorrect -> Color.Green.copy(alpha = 0.2f)
        remainingTime == 0 && selectedAnswer != null && selectedAnswer != -1 && isSelected && !isCorrect -> Color.Red.copy(alpha = 0.2f)

        // User selected this option during the timer - show grey to indicate selection
        isSelected && remainingTime > 0 -> Color.Gray.copy(alpha = 0.3f)

        // Default state
        else -> Color.LightGray.copy(alpha = 0.3f)
    }

    val borderColor = when {
        // Timer ended and user selected an option - show correct/wrong borders
        remainingTime == 0 && selectedAnswer != null && selectedAnswer != -1 && isCorrect -> Color.Green
        remainingTime == 0 && selectedAnswer != null && selectedAnswer != -1 && isSelected && !isCorrect -> Color.Red

        // User selected this option during the timer - show darker border
        isSelected && remainingTime > 0 -> Color.DarkGray

        // Default state
        else -> Color.Gray
    }

    Box(
        modifier = modifier
            .height(45.dp)
            .background(backgroundColor, RoundedCornerShape(8.dp))
            .border(1.dp, borderColor, RoundedCornerShape(8.dp))
            .clickable(
                enabled = selectedAnswer == null && remainingTime > 0, // Only enable when time is left and no answer selected
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = option.text,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 8.dp),
            color = Color.Black,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun FeedbackText(text: String, color: Color) {
    Text(
        text = text,
        color = color,
        fontWeight = FontWeight.Bold,
        fontSize = 10.sp
    )
}