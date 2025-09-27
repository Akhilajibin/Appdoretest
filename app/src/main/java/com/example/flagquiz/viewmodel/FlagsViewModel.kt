package com.example.flagquiz.viewmodel

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.flagquiz.data.model.Option
import com.example.flagquiz.data.model.SampleQuestion
import com.example.flagquiz.domain.repository.QuestionsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "flags_prefs")


sealed class FlagsUiState {
    object Idle : FlagsUiState()
    data class Waiting(val scheduledTime: Long) : FlagsUiState()
    data class Countdown(val timeLeft: Long) : FlagsUiState()
    data class Question(
        val question: SampleQuestion,
        val remainingTime: Int,
        val selectedAnswer: Int? = null, // Tracks which option user selected
        val isCorrect: Boolean? = null   // Null until timer ends and correctness is determined
    ) : FlagsUiState()
    data class Interval(val timeLeft: Int) : FlagsUiState()
    object GameOver : FlagsUiState() // Changed to object since it just shows "GAME OVER"
    data class ScoreScreen(val finalScore: Int) : FlagsUiState() // New state for score display
}

@HiltViewModel
class FlagsViewModel @Inject constructor(
    application: Application,
    private val repository: QuestionsRepository
) : AndroidViewModel(application) {
    private val _uiState = MutableStateFlow<FlagsUiState>(FlagsUiState.Idle)
    val uiState: StateFlow<FlagsUiState> = _uiState

    private val questions = repository.getDemoQuestions().also {
        Log.d("FlagsVM", "Loaded ${it.size} questions")
    }
    private var scheduledStartTime: Long = 0L
    // Fix: Remove the commented line and declare currentIndex properly
    private var _currentIndex = 0
    val currentIndex: Int
        get() = _currentIndex

    private var score = 0

    // DataStore using the extension property
    private val dataStore: DataStore<Preferences> = application.applicationContext.dataStore

    init {
        // load persisted state
        viewModelScope.launch {
            val prefs = dataStore.data.first()
            _currentIndex = prefs[intPreferencesKey("current_index")] ?: 0
            score = prefs[intPreferencesKey("score")] ?: 0
            val savedRemaining = prefs[intPreferencesKey("remaining_time")] ?: -1
            if (savedRemaining > 0 && _currentIndex < questions.size) {
                // restore to question with remaining time
                _uiState.value = FlagsUiState.Question(questions[_currentIndex], savedRemaining)
                startQuestionTimer(resume=true)
            }
        }
    }

    fun startChallenge(delayMillis: Long) {
        scheduledStartTime = System.currentTimeMillis() + delayMillis

        viewModelScope.launch {
            _uiState.value = FlagsUiState.Waiting(scheduledStartTime)

            while (true) {
                val currentTime = System.currentTimeMillis()
                val timeLeft = scheduledStartTime - currentTime

                if (timeLeft <= 0L) {
                    // Start challenge
                    nextQuestion()
                    break
                }

                if (timeLeft <= 20_000L) {
                    // Switch to countdown state
                    _uiState.value = FlagsUiState.Countdown(timeLeft)
                    delay(1000)
                    continue
                }

                // Still waiting
                delay(1000)
            }
        }
    }

    private fun nextQuestion() {
        if (_currentIndex >= questions.size) {
            _uiState.value = FlagsUiState.GameOver
            // Then after a delay, show Score screen
            viewModelScope.launch {
                delay(2000) // Show Game Over for 2 seconds (changed from 3 to 2)
                _uiState.value = FlagsUiState.ScoreScreen(score)
                clearSavedState()
            }
            return
        }
        val q = questions[_currentIndex]
        _uiState.value = FlagsUiState.Question(question = q, remainingTime = 30)
        startQuestionTimer()
    }

private fun startQuestionTimer(resume: Boolean = false) {
    viewModelScope.launch {
        var t = if (resume) {
            val state = _uiState.value as? FlagsUiState.Question
            state?.remainingTime ?: 30
        } else 30

        while (t > 0) {
            delay(1000)
            t -= 1

            val state = _uiState.value
            if (state is FlagsUiState.Question) {
                _uiState.value = state.copy(remainingTime = t)

                // Persist state
                dataStore.edit { prefs ->
                    prefs[intPreferencesKey("current_index")] = _currentIndex
                    prefs[intPreferencesKey("remaining_time")] = t
                    prefs[intPreferencesKey("score")] = score
                }
            } else return@launch
        }

        // Time's up - handle based on whether user selected an option or not
        val currentState = _uiState.value
        if (currentState is FlagsUiState.Question) {
            if (currentState.selectedAnswer != null) {
                // User selected an option - show correct/wrong answer
                val isCorrect = currentState.selectedAnswer == currentState.question.correctOptionId

                if (isCorrect) {
                    score++  // <-- increment score here
                    // persist score
                    dataStore.edit { prefs ->
                        prefs[intPreferencesKey("score")] = score
                    }
                }
                _uiState.value = currentState.copy(isCorrect = isCorrect)

                // Show feedback for 1 second
                delay(1000)
            } else {
                // User didn't select anything - treat as wrong but don't show correct answer
                _uiState.value = currentState.copy(
                    selectedAnswer = -1, // Mark as timeout
                    isCorrect = false
                )

                // Show timeout feedback for 1 second
                delay(1000)
            }

            // Then move to next question automatically
            if (_currentIndex >= questions.size - 1) {
                // This was the last question, show Game Over
                _uiState.value = FlagsUiState.GameOver
                delay(2000)
                _uiState.value = FlagsUiState.ScoreScreen(score)
                clearSavedState()
            } else {
                // Move to interval screen
                _currentIndex++
                _uiState.value = FlagsUiState.Interval(5)

                // Clear persisted time
                dataStore.edit { prefs ->
                    prefs.remove(intPreferencesKey("remaining_time"))
                }

                var intervalLeft = 5
                while (intervalLeft > 0) {
                    delay(1000)
                    intervalLeft--
                    _uiState.value = FlagsUiState.Interval(intervalLeft)
                }

                nextQuestion()
            }
        }
    }
}


    fun answerSelected(optionId: Int) {
        val state = _uiState.value
        if (state is FlagsUiState.Question && state.selectedAnswer == null) {
            // Store the selected answer immediately (so we can show grey color)
            _uiState.value = state.copy(selectedAnswer = optionId)

            // Don't check correctness yet - wait for timer to end
            // Don't increment score yet - wait for timer to end

            // Persist the selection
            viewModelScope.launch {
                dataStore.edit { prefs ->
                    prefs[intPreferencesKey("current_index")] = _currentIndex
                    prefs[intPreferencesKey("score")] = score
                }
            }
        }
    }



    fun nextAfterAnswer() {
        _currentIndex++

        // Check if this was the last question
        if (_currentIndex >= questions.size) {
            // Show Game Over immediately
            _uiState.value = FlagsUiState.GameOver
            // Then show Score screen after delay
            viewModelScope.launch {
                delay(2000) // Show Game Over for 2 seconds
                _uiState.value = FlagsUiState.ScoreScreen(score)
                clearSavedState()
            }
        } else {
            // Not the last question, proceed normally
            viewModelScope.launch {
                _uiState.value = FlagsUiState.Interval(5)
                var it = 5
                while (it > 0) {
                    delay(1000)
                    it -= 1
                    _uiState.value = FlagsUiState.Interval(it)
                }
                nextQuestion()
            }
        }
    }

    fun restart() {
        _currentIndex = 0
        score = 0
        viewModelScope.launch {
            dataStore.edit { prefs ->
                prefs[intPreferencesKey("current_index")] = 0
                prefs[intPreferencesKey("score")] = 0
                prefs.remove(intPreferencesKey("remaining_time"))
            }
        }
        _uiState.value = FlagsUiState.Idle
    }

    private fun clearSavedState() {
        viewModelScope.launch {
            dataStore.edit { prefs ->
                prefs.remove(intPreferencesKey("current_index"))
                prefs.remove(intPreferencesKey("remaining_time"))
                prefs.remove(intPreferencesKey("score"))
            }
        }
    }



}
