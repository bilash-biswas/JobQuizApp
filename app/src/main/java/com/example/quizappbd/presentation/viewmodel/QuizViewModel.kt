package com.example.quizappbd.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizappbd.data.model.Quiz
import com.example.quizappbd.data.model.QuizResult
import com.example.quizappbd.data.model.UserAnswer
import com.example.quizappbd.domain.model.Result
import com.example.quizappbd.domain.repository.QuizRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repository: QuizRepository
) : ViewModel() {

    private val _quizzes = MutableStateFlow<List<Quiz>>(emptyList())
    val quizzes: StateFlow<List<Quiz>> = _quizzes.asStateFlow()

    private val _selectedQuiz = MutableStateFlow<Quiz?>(null)
    val selectedQuiz: StateFlow<Quiz?> = _selectedQuiz.asStateFlow()

    private val _submissionResult = MutableStateFlow<Result<QuizResult>?>(null)
    val submissionResult: StateFlow<Result<QuizResult>?> = _submissionResult.asStateFlow()

    private val _loadingState = MutableStateFlow<Result<Unit>>(Result.Idle)
    val loadingState: StateFlow<Result<Unit>> = _loadingState.asStateFlow()

    fun loadQuizzes() {
        viewModelScope.launch {
            _loadingState.value = Result.Loading
            when (val result = repository.getQuizzes()) {
                is Result.Success -> {
                    _quizzes.value = result.data
                    _loadingState.value = Result.Success(Unit)
                }
                is Result.Error -> {
                    _loadingState.value = Result.Error(result.message)
                }
                else -> {}
            }
        }
    }

    fun selectQuiz(quiz: Quiz) {
        viewModelScope.launch {
            _selectedQuiz.value = quiz
        }
        Log.e("QuizViewModel", "Selected quiz: ${_selectedQuiz.value}")
    }

    fun submitQuiz(quizId: Int, answers: List<UserAnswer>) {
        viewModelScope.launch {
            _submissionResult.value = Result.Loading
            _submissionResult.value = repository.submitQuiz(quizId, answers)
        }
    }

    fun resetSubmissionState() {
        _submissionResult.value = null
    }
}