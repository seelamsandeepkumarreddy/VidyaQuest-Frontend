package com.example.ruralquest

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill
import kotlinx.coroutines.delay
import com.example.ruralquest.api.QuestionDto
import com.example.ruralquest.api.RetrofitClient

@Composable
fun QuizScreen(
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    grade: String = "8",
    subject: String = "Mathematics",
    chapter: String = "Fractions",
    chapterId: Int = -1,
    studentName: String = "Student",
    onBackClick: () -> Unit = {},
    onClaimRewards: (Int) -> Unit = {},
    customQuestions: List<QuestionDto>? = null,
    formulas: List<String> = emptyList()
) {
    BackHandler(onBack = onBackClick)
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var timeRemaining by remember { mutableStateOf(300) } // 5 minutes in seconds
    var isQuizFinished by remember { mutableStateOf(false) }
    val userAnswers = remember { mutableStateListOf<Int?>() }
    val dynamicQuestions = remember { mutableStateListOf<Question>() }

    // Fetch dynamic questions if online
    LaunchedEffect(chapterId) {
        dynamicQuestions.clear()
        if (isOnline && chapterId != -1) {
            try {
                val response = com.example.ruralquest.api.RetrofitClient.instance.getQuiz(chapterId)
                if (response.isSuccessful) {
                    val data = response.body()?.data ?: emptyList()
                    // Filter out placeholder questions (e.g., "Review Question 1 for ...")
                    val realQuestions = data.filter { dto ->
                        !dto.text.startsWith("Review Question", ignoreCase = true)
                    }
                    if (realQuestions.isNotEmpty()) {
                        dynamicQuestions.clear()
                        dynamicQuestions.addAll(realQuestions.map { dto ->
                            Question(
                                text = dto.text,
                                options = dto.options,
                                correctAnswerIndex = dto.correctOptionIndex,
                                reason = dto.reviewText ?: ""
                            )
                        })
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("QuizScreen", "Failed to fetch quiz: ${e.message}")
            }
        }
    }

    // Questions fetched dynamically (chapterId), passed in (customQuestions), or fall back to provider
    val questions = if (customQuestions != null) {
        customQuestions.map { dto ->
            Question(
                text = dto.text,
                options = dto.options,
                correctAnswerIndex = dto.correctOptionIndex,
                reason = dto.reviewText ?: ""
            )
        }
    } else if (dynamicQuestions.isNotEmpty()) {
        dynamicQuestions
    } else {
        QuizProvider.getQuestions(grade, subject, chapter, formulas)
    }

    // Timer Logic
    LaunchedEffect(key1 = isQuizFinished) {
        if (!isQuizFinished) {
            while (timeRemaining > 0) {
                delay(1000L)
                timeRemaining--
            }
            // Auto finish on timeout
             isQuizFinished = true
        }
    }

    val formattedTime = remember(timeRemaining) {
        val minutes = timeRemaining / 60
        val seconds = timeRemaining % 60
        String.format("%02d:%02d", minutes, seconds)
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            QuizHeader(
                title = if (isQuizFinished) "Quiz Results" else "Quiz: $chapter",
                subtitle = "Grade $grade $subject",
                isOnline = isOnline,
                showOnlinePill = showOnlinePill,
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        if (!isQuizFinished) {
            // Main Quiz Screen
           Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.background,
                                colorResource(id = R.color.daily_challenge_yellow_bg).copy(alpha = 0.2f)
                            )
                        )
                    )
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
               // Progress and Timer
                Row(
                   modifier = Modifier.fillMaxWidth(),
                   horizontalArrangement = Arrangement.SpaceBetween,
                   verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Question ${currentQuestionIndex + 1} of ${questions.size}",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(id = R.color.green_primary)
                    )
                    
                    Row(verticalAlignment = Alignment.CenterVertically) {
                         Icon(
                            painter = painterResource(id = R.drawable.ic_clock),
                            contentDescription = null,
                            tint = if (timeRemaining < 30) Color.Red else colorResource(id = R.color.text_grey),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = formattedTime,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (timeRemaining < 30) Color.Red else colorResource(id = R.color.text_dark)
                        )
                    }
                }
                
                // Progress Bar
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = (currentQuestionIndex + 1) / questions.size.toFloat(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = colorResource(id = R.color.green_primary),
                    trackColor = colorResource(id = R.color.green_light_bg),
                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                )
                
                // Wrap Question and Options in a scrollable column so the Next button stays at the bottom
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    // Question
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { /* Question clicked - provide visual feedback */ },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Text(
                            modifier = Modifier.padding(16.dp),
                            text = questions[currentQuestionIndex].text,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(id = R.color.text_dark),
                            lineHeight = 32.sp
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    // Options
                    questions[currentQuestionIndex].options.forEachIndexed { index, option ->
                        QuizOption(
                            text = option,
                            index = index,
                            isSelected = selectedOption == index,
                            onSelect = { selectedOption = index }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Next Button
                Button(
                    onClick = {
                        userAnswers.add(selectedOption)
                        if (currentQuestionIndex < questions.size - 1) {
                            currentQuestionIndex++
                            selectedOption = null
                        } else {
                            isQuizFinished = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary)),
                    enabled = selectedOption != null
                ) {
                    Text(
                        text = if (currentQuestionIndex < questions.size - 1) "Next Question" else "Submit Quiz",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        } else {
            QuizResultsScreen(
                studentName = studentName,
                questions = questions,
                userAnswers = userAnswers,
                chapter = chapter,
                innerPadding = innerPadding,
                onRetryClick = {
                    currentQuestionIndex = 0
                    selectedOption = null
                    timeRemaining = 300 // Reset to 5 minutes
                    userAnswers.clear()
                    isQuizFinished = false
                },
                onBackClick = onBackClick,
                onClaimRewards = onClaimRewards
            )
        }
    }
}



@Composable
fun QuizResultsScreen(
    studentName: String,
    questions: List<Question>,
    userAnswers: List<Int?>,
    chapter: String,
    innerPadding: PaddingValues,
    onRetryClick: () -> Unit,
    onBackClick: () -> Unit,
    onClaimRewards: (Int) -> Unit
) {
    val correctCount = questions.indices.count { userAnswers.getOrNull(it) == questions[it].correctAnswerIndex }
    val accuracy = (correctCount.toFloat() / questions.size * 100).toInt()
    val xpEarned = correctCount * 20

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        colorResource(id = R.color.daily_challenge_yellow_bg).copy(alpha = 0.2f)
                    )
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // Hero Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_trophy),
                    contentDescription = null,
                    tint = colorResource(id = R.color.badge_gold_icon),
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Well done, $studentName!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.text_dark),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🎉", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "You completed the $chapter Quiz",
                        fontSize = 16.sp,
                        color = colorResource(id = R.color.online_green_text),
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "$correctCount / ${questions.size} Correct",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.online_green_text)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Stats Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(modifier = Modifier.weight(1f), iconRes = R.drawable.ic_star_outline, iconTint = colorResource(id = R.color.badge_gold_icon), value = "+$xpEarned", label = "XP Earned")
            StatCard(modifier = Modifier.weight(1f), iconRes = R.drawable.ic_target, iconTint = colorResource(id = R.color.online_green_text), value = "$accuracy%", label = "Accuracy")
            StatCard(modifier = Modifier.weight(1f), iconRes = R.drawable.ic_growth, iconTint = colorResource(id = R.color.blue_primary), value = "+5%", label = "Improvement")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Question Review
        Text(
            text = "Quiz Review", 
            fontWeight = FontWeight.Bold, 
            fontSize = 16.sp, 
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(16.dp))
        questions.forEachIndexed { index, question ->
            val isCorrect = userAnswers.getOrNull(index) == question.correctAnswerIndex
            ReviewItem(
                index = index + 1,
                question = question,
                userAnswerIndex = userAnswers.getOrNull(index),
                xp = if (isCorrect) "+20 XP" else "Review"
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Tips Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = colorResource(id = R.color.blue_light_bg).copy(alpha = 0.3f)),
            border = androidx.compose.foundation.BorderStroke(1.dp, colorResource(id = R.color.blue_light_bg))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "💡", fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Tips for Improvement", fontWeight = FontWeight.Bold, color = colorResource(id = R.color.blue_primary))
                }
                Spacer(modifier = Modifier.height(12.dp))
                TipItem("Review the key concepts from $chapter again.")
                TipItem("Try to solve the problems manually before selecting options.")
                TipItem("Focus on understanding the 'why' behind each correct answer.")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Action Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                onClick = onRetryClick,
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, colorResource(id = R.color.online_green_text))
            ) {
                Icon(painter = painterResource(id = R.drawable.ic_lightning), contentDescription = null, modifier = Modifier.size(18.dp), tint = colorResource(id = R.color.online_green_text))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Retry Quiz", color = colorResource(id = R.color.online_green_text), fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = { onClaimRewards(accuracy) },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.button_green))
            ) {
                Text(text = "Claim Rewards", fontWeight = FontWeight.Bold)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}


@Composable
fun StatCard(modifier: Modifier, iconRes: Int, iconTint: Color, value: String, label: String) {
    Card(
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(32.dp).background(iconTint.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(painter = painterResource(id = iconRes), contentDescription = null, tint = iconTint, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value, 
                fontWeight = FontWeight.Bold, 
                fontSize = 16.sp, 
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label, 
                fontSize = 10.sp, 
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
            )
        }
    }
}

@Composable
fun ReviewItem(index: Int, question: Question, userAnswerIndex: Int?, xp: String) {
    var expanded by remember { mutableStateOf(false) }
    val isCorrect = userAnswerIndex == question.correctAnswerIndex
    val tint = if (isCorrect) colorResource(id = R.color.online_green_text) else Color.Red
    val actualBg = if (isCorrect) colorResource(id = R.color.online_green_bg).copy(alpha = 0.2f) else Color.Red.copy(alpha = 0.1f)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(actualBg, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded }
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Icon(
                    painter = painterResource(id = if (isCorrect) R.drawable.ic_check_circle else R.drawable.ic_cancel_circle),
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Q$index: ${if (expanded) question.text else question.text.take(30) + if (question.text.length > 30) "..." else ""}", 
                    fontSize = 14.sp, 
                    fontWeight = FontWeight.Medium, 
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(text = if (expanded) "" else xp, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = tint)
        }
        
        if (expanded) {
            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
            Spacer(modifier = Modifier.height(12.dp))
            
            Text("Your Answer: ${userAnswerIndex?.let { question.options[it] } ?: "Skipped"}", fontSize = 14.sp, color = if(isCorrect) tint else Color.Red)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Correct Answer: ${question.options[question.correctAnswerIndex]}", fontSize = 14.sp, color = colorResource(id = R.color.online_green_text), fontWeight = FontWeight.Bold)
            if (question.reason.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Reason: ${question.reason}", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
            }
        }
    }
}

@Composable
fun TipItem(text: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(text = "•", color = colorResource(id = R.color.blue_primary), fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text, fontSize = 12.sp, color = colorResource(id = R.color.text_grey))
    }
}


@Composable
fun QuizHeader(
    title: String,
    subtitle: String? = null,
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    onBackClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp, end = 8.dp)
        ) {
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
            }
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
        }
        
        if (showOnlinePill) {
            OnlineStatusPill(isOnline = isOnline)
        }
    }
}

@Composable
fun QuizOption(
    text: String,
    index: Int,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    val borderColor = if (isSelected) colorResource(id = R.color.green_primary) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
    val bgColor = if (isSelected) colorResource(id = R.color.green_light_bg).copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface
    val optionLetter = ('A' + index).toString()
    val indicatorBg = if (isSelected) colorResource(id = R.color.green_primary) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)
    val indicatorTextColor = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(12.dp)
            )
            .background(bgColor, RoundedCornerShape(12.dp))
            .clickable { onSelect() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(indicatorBg, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = optionLetter,
                fontWeight = FontWeight.Bold,
                color = indicatorTextColor
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

data class Question(
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val reason: String = ""
)

@Preview
@Composable
fun QuizScreenPreview() {
     QuizScreen()
}
