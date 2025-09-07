package com.example.quizappbd.presentation.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.quizappbd.data.model.UserAnswer
import com.example.quizappbd.domain.model.Result
import com.example.quizappbd.presentation.navigation.Screen
import com.example.quizappbd.presentation.viewmodel.QuizViewModel

@Composable
fun QuizScreen(viewModel: QuizViewModel, navController: NavController, quizId: Int?) {
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedOptionId by remember { mutableStateOf<Int?>(null) }
    val userAnswers = remember { mutableListOf<UserAnswer>() }

    val selectedQuiz by viewModel.selectedQuiz.collectAsState()
    Log.e("QuizScreen", "Selected Quiz: $selectedQuiz")
    val submissionResult by viewModel.submissionResult.collectAsState()

    // Get questions from the selected quiz (already loaded in HomeScreen)
    val questions = selectedQuiz?.questions ?: emptyList()
    Log.e("QuizScreen", "Questions: $questions")
    Log.e("QuizScreen", "Current Question Index: $currentQuestionIndex")
    Log.e("QuizId", "QuizId: ${selectedQuiz?.id}")

    val currentQuestion = questions.getOrNull(currentQuestionIndex)

    Scaffold { innerPadding->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            if (questions.isNotEmpty() && currentQuestion != null) {
                // Quiz progress header
                Text(
                    text = "Question ${currentQuestionIndex + 1}/${questions.size}",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Question card
                Card(
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = currentQuestion.text,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        // Options list
                        currentQuestion.options.forEach { option ->
                            OptionItem(
                                option = option,
                                isSelected = selectedOptionId == option.id,
                                onSelect = { selectedOptionId = option.id }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Next/Submit button
                Button(
                    onClick = {
                        selectedOptionId?.let { optionId ->
                            userAnswers.add(UserAnswer(currentQuestion.id, optionId))

                            if (currentQuestionIndex < questions.size - 1) {
                                currentQuestionIndex++
                                selectedOptionId = null
                            } else {
                                // Submit all answers
                                viewModel.submitQuiz(selectedQuiz?.id ?: 1, userAnswers)
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = selectedOptionId != null
                ) {
                    Text(if (currentQuestionIndex < questions.size - 1) "Next Question" else "Submit Quiz")
                }
            } else if (questions.isEmpty()) {
                Text(
                    text = "No questions available for this quiz",
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            } else {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            }

            // Handle submission result
            when (submissionResult) {
                is Result.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                }
                is Result.Success -> {
                    LaunchedEffect(submissionResult) {
                        navController.navigate(Screen.Result.createRoute(selectedQuiz?.id ?: 1)) {
                            popUpTo(Screen.Quiz.createRoute(selectedQuiz?.id ?: 1)) { inclusive = true }
                        }
                    }
                }
                is Result.Error -> {
                    Text(
                        text = "Submission failed: ${(submissionResult as Result.Error).message}",
                        color = Color.Red,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
                else -> {}
            }
        }
    }
}

@Composable
fun OptionItem(
    option: com.example.quizappbd.data.model.Option,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        RadioButton(
            selected = isSelected,
            onClick = onSelect
        )
        Text(
            text = option.text,
            modifier = Modifier.padding(start = 8.dp, top = 8.dp)
        )
    }
}