package com.example.flagquiz.ui.screen

import androidx.compose.runtime.*
import com.example.flagquiz.viewmodel.FlagsUiState
import com.example.flagquiz.viewmodel.FlagsViewModel



/**
 * Composable function that displays the main screen of the flag quiz game.
 *
 * It observes the [FlagsUiState] from the [viewModel] and displays different screens
 * based on the current state:
 * - [FlagsUiState.Idle]: Shows the [ScheduleScreen] to allow the user to start the challenge.
 * - [FlagsUiState.Waiting]: Shows the [WaitingScreen] while waiting for the scheduled start time.
 * - [FlagsUiState.Countdown]: Shows the [CountdownScreen] before the challenge begins.
 * - [FlagsUiState.Question]: Shows the [QuestionScreen] to display the current flag question.
 * - [FlagsUiState.Interval]: Shows the [IntervalScreen] between questions.
 * - [FlagsUiState.GameOver]: Shows the [GameOverScreen] when the game ends.
 * - [FlagsUiState.ScoreScreen]: Shows the [ScoreScreen] to display the final score.
 *
 * @param viewModel The [FlagsViewModel] that provides the UI state and handles game logic.
 */
@Composable
fun FlagsScreen(viewModel: FlagsViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    when (val s = uiState) {
        is FlagsUiState.Idle -> ScheduleScreen(
            onStart = { delayMillis -> viewModel.startChallenge(delayMillis) }
        )

        is FlagsUiState.Waiting -> WaitingScreen(
            scheduledTime = s.scheduledTime
        )

        is FlagsUiState.Countdown -> CountdownScreen(
            timeLeft = s.timeLeft,
            onChallengeStart = { /* No-op, handled by ViewModel */ }
        )

        is FlagsUiState.Question -> QuestionScreen(
            state = s,
            onAnswer = { viewModel.answerSelected(it) },
            onContinue = {
                //viewModel.nextAfterAnswer()
                         },
            questionNumber = viewModel.currentIndex + 1
        )

        is FlagsUiState.Interval -> IntervalScreen(
            timeLeft = s.timeLeft
        )

        is FlagsUiState.GameOver -> GameOverScreen(
        )
        is FlagsUiState.ScoreScreen -> ScoreScreen( // Show Score screen
            score = s.finalScore,
            onRestart = { viewModel.restart() }
        )
    }
}



