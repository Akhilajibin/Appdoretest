package com.example.flagquiz.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flagquiz.util.FlagImage
import com.example.flagquiz.viewmodel.FlagsUiState

/**
 * Composable function that displays the question screen of the flag quiz.
 *
 * This screen shows the timer, the current question number, the flag image, and the answer options.
 * It allows the user to select an answer and provides feedback on whether the answer is correct or incorrect.
 *
 * @param state The current state of the question screen, containing information like the current question,
 *              selected answer, remaining time, etc.
 * @param onAnswer Callback function invoked when the user selects an answer. It passes the ID of the selected option.
 * @param onContinue Callback function invoked when the user is ready to proceed to the next question or results.
 *                   (Currently not implemented with a visible button in the provided code).
 * @param questionNumber The current question number being displayed.
 */
@Composable
fun QuestionScreen(
    state: FlagsUiState.Question,
    onAnswer: (Int) -> Unit,
    onContinue: () -> Unit,
    questionNumber: Int
) {
    val formattedTime = remember(state.remainingTime) {
        val minutes = state.remainingTime / 60
        val seconds = state.remainingTime % 60
        String.format("%02d:%02d", minutes, seconds)
    }
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Orange App Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(Color(0xFFFF5722)),
                contentAlignment = Alignment.Center
            ) {

            }

            // Section 1: Timer and Flags Challenge text
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .background(Color.Black, RoundedCornerShape(6.dp))
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = formattedTime,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp
                            ),
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    // Flags Challenge Text
                    Text(
                        text = "FLAGS CHALLENGE",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        ),
                        color = Color(0xFFFF5722)
                    )
                }

                // Section 2: Question Number and Guess the Country in same row

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Question Number Section with Black Square Background (20% width)
                    Box(
                        modifier = Modifier
                            .weight(0.2f)
                            .height(40.dp)
                            .background(Color.Black, RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        // Orange Circle with White Number
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .background(Color(0xFFFF5722), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = questionNumber.toString(),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                ),
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    // Guess the Country Text (80% width, white background)
                    Text(
                        text = "GUESS THE COUNTRY FROM THE FLAG?",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        ),
                        color = Color.Black,
                        modifier = Modifier.weight(0.8f)
                    )
                }

                // Flag Image and Options in a Row - Properly aligned
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Flag Image (Left side - 40% width)
                    FlagImage(
                        imageName = state.question.imageName,
                        modifier = Modifier
                            .weight(0.4f)
                            .height(250.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    // Options in 2x2 grid (Right side - 60% width)
                    Column(
                        modifier = Modifier.weight(0.6f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // First row: Option 1 + Option 2
                        // First row: Option 1 + Option 2
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            OptionWithFeedback(
                                option = state.question.options[0],
                                selectedAnswer = state.selectedAnswer,
                                correctOptionId = state.question.correctOptionId,
                                remainingTime = state.remainingTime,
                                onAnswer = { onAnswer(state.question.options[0].id) },
                                modifier = Modifier.weight(1f)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            OptionWithFeedback(
                                option = state.question.options[1],
                                selectedAnswer = state.selectedAnswer,
                                correctOptionId = state.question.correctOptionId,
                                remainingTime = state.remainingTime,
                                onAnswer = { onAnswer(state.question.options[1].id) },
                                modifier = Modifier.weight(1f)
                            )
                        }


                        // Second row: Option 3 + Option 4
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            OptionWithFeedback(
                                option = state.question.options[2],
                                selectedAnswer = state.selectedAnswer,
                                correctOptionId = state.question.correctOptionId,
                                remainingTime = state.remainingTime,
                                onAnswer = { onAnswer(state.question.options[2].id) },
                                modifier = Modifier.weight(1f)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            OptionWithFeedback(
                                option = state.question.options[3],
                                selectedAnswer = state.selectedAnswer,
                                correctOptionId = state.question.correctOptionId,
                                remainingTime = state.remainingTime,
                                onAnswer = { onAnswer(state.question.options[3].id) },
                                modifier = Modifier.weight(1f)
                            )
                        }

                    }
                }


            }
        }
    }
}