package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill
import androidx.activity.compose.BackHandler
import androidx.compose.ui.draw.clip

@Composable
fun ReportsScreen(
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    selectedGrade: String = "8",
    completedChapters: Map<String, Set<String>> = emptyMap(),
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    sessionManager: SessionManager? = null,
    weeklyXp: Int = 0,
    averageAccuracy: Int = 0,
    totalStudyTime: Int = 0, // in minutes
    weeklyXpDays: List<Int>? = null
) {
    BackHandler { 
        onBackClick() 
    }
    val studentGrade = sessionManager?.getSavedGrade() ?: selectedGrade

    Scaffold(
        topBar = {
            ReportsHeader(isOnline, showOnlinePill, onBackClick)
        },
        bottomBar = {
            val userRole = sessionManager?.getSavedRole()?.lowercase() ?: "student"
            when {
                userRole == "teacher" || userRole == "faculty" -> {
                    TeacherBottomNavigation(
                        currentScreen = "TeacherAnalytics",
                        onHomeClick = onHomeClick,
                        onStudentsClick = onSubjectsClick,
                        onAnalyticsClick = onRewardsClick,
                        onContentClick = onReportsClick,
                        onProfileClick = onProfileClick
                    )
                }
                userRole == "admin" || userRole == "administrator" -> {
                    AdminBottomNavigation(
                        currentScreen = "SystemAnalytics",
                        onHomeClick = onHomeClick,
                        onUsersClick = onSubjectsClick,
                        onAnnounceClick = onRewardsClick,
                        onAnalyticsClick = onReportsClick,
                        onSettingsClick = onProfileClick
                    )
                }
                else -> {
                    DashboardBottomNavigation(
                        currentScreen = "Reports",
                        onHomeClick = onHomeClick,
                        onSubjectsClick = onSubjectsClick,
                        onRewardsClick = onRewardsClick,
                        onReportsClick = onReportsClick,
                        onProfileClick = onProfileClick
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.background,
                            Color(0xFFF3E5F5).copy(alpha = 0.5f) // Light Purple
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            // This Week's Summary
            Text(
                text = "This Week's Summary",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            val totalCompletedForGrade = completedChapters.entries
                .filter { it.key.startsWith("$studentGrade-") }
                .sumOf { it.value.size }

            val studyTimeDisplay = if (totalStudyTime >= 60) {
                String.format("%.1fh", totalStudyTime / 60.0)
            } else {
                "${totalStudyTime}m"
            }

            WeeklySummaryCard(
                totalLessons = totalCompletedForGrade.toString(),
                accuracy = "$averageAccuracy%",
                studyTime = studyTimeDisplay
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Weekly XP Earned
            Text(
                text = "Weekly XP Earned",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            WeeklyXPChart(sessionManager = sessionManager, weeklyXpDays = weeklyXpDays)

            Spacer(modifier = Modifier.height(24.dp))

            // Subject Progress
            Text(
                text = "Subject Progress",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            SubjectProgressSection(studentGrade, completedChapters)

            Spacer(modifier = Modifier.height(24.dp))

            // Weekly Insights
            WeeklyInsightsCard(
                weeklyXp = weeklyXp,
                averageAccuracy = averageAccuracy,
                totalStudyTime = totalStudyTime,
                studentGrade = studentGrade,
                completedChapters = completedChapters
            )
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun WeeklySummaryCard(totalLessons: String, accuracy: String, studyTime: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SummaryItem(
                iconRes = R.drawable.ic_book_icon,
                iconTint = colorResource(id = R.color.online_green_text),
                bgColor = colorResource(id = R.color.online_green_bg),
                value = totalLessons,
                label = "Lessons"
            )
            SummaryItem(
                iconRes = R.drawable.ic_clock,
                iconTint = Color(0xFF2196F3),
                bgColor = Color(0xFFE3F2FD),
                value = studyTime,
                label = "Study Time"
            )
            SummaryItem(
                iconRes = R.drawable.ic_target,
                iconTint = Color(0xFFFFA000),
                bgColor = Color(0xFFFFF3E0),
                value = accuracy,
                label = "Accuracy"
            )
        }
    }
}

@Composable
fun SummaryItem(iconRes: Int, iconTint: Color, bgColor: Color, value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(bgColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

@Composable
fun WeeklyXPChart(sessionManager: SessionManager? = null, weeklyXpDays: List<Int>? = null) {
    val weeklyData = weeklyXpDays ?: sessionManager?.getWeeklyXpData() ?: listOf(0, 0, 0, 0, 0, 0, 0)
    val maxXp = weeklyData.max().coerceAtLeast(1) // avoid divide-by-zero

    // Determine today's index (0=Mon, 6=Sun)
    val cal = java.util.Calendar.getInstance()
    val dayOfWeek = cal.get(java.util.Calendar.DAY_OF_WEEK)
    val todayIndex = if (dayOfWeek == java.util.Calendar.SUNDAY) 6 else dayOfWeek - java.util.Calendar.MONDAY

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

                days.forEachIndexed { index, day ->
                    val xpValue = weeklyData[index]
                    val barHeight = if (xpValue > 0) (xpValue.toFloat() / maxXp).coerceIn(0.05f, 1f) else 0.03f
                    val isToday = index == todayIndex
                    val isFuture = index > todayIndex

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        // XP label above bar
                        if (xpValue > 0) {
                            Text(
                                text = "$xpValue",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isToday) colorResource(id = R.color.green_primary) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                        }
                        Box(
                            modifier = Modifier
                                .width(30.dp)
                                .height(120.dp * barHeight)
                                .background(
                                    color = when {
                                        isToday -> colorResource(id = R.color.green_primary)
                                        isFuture -> Color.LightGray.copy(alpha = 0.2f)
                                        xpValue > 0 -> colorResource(id = R.color.green_primary).copy(alpha = 0.6f)
                                        else -> Color.LightGray.copy(alpha = 0.3f)
                                    },
                                    shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                                )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = day,
                            fontSize = 10.sp,
                            fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal,
                            color = if (isToday) colorResource(id = R.color.green_primary) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Divider(color = Color.LightGray.copy(alpha = 0.3f))
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Total XP this week", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                Text(text = "${weeklyData.sum()} XP", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = colorResource(id = R.color.green_primary))
            }
        }
    }
}

@Composable
fun SubjectProgressSection(selectedGrade: String, completedChapters: Map<String, Set<String>>) {
    val syllabusMap = mapOf(
        "8" to mapOf(
            "Mathematics" to 15,
            "Science" to 18,
            "English" to 10,
            "Social Studies" to 10,
            "Hindi" to 18,
            "Telugu" to 8
        ),
        "9" to mapOf(
            "Mathematics" to 12,
            "Science" to 12,
            "English" to 9,
            "Social Studies" to 12,
            "Hindi" to 8,
            "Telugu" to 8
        )
    )

    val currentSyllabus = syllabusMap[selectedGrade] ?: syllabusMap["8"]!!
    
    val mathComp = completedChapters["$selectedGrade-Mathematics"]?.size ?: 0
    val scienceComp = completedChapters["$selectedGrade-Science"]?.size ?: 0
    val englishComp = completedChapters["$selectedGrade-English"]?.size ?: 0
    val ssComp = completedChapters["$selectedGrade-Social Studies"]?.size ?: 0
    val hindiComp = completedChapters["$selectedGrade-Hindi"]?.size ?: 0
    val teluguComp = completedChapters["$selectedGrade-Telugu"]?.size ?: 0

    val mathTotal = currentSyllabus["Mathematics"] ?: 12
    val scienceTotal = currentSyllabus["Science"] ?: 12
    val englishTotal = currentSyllabus["English"] ?: 10
    val ssTotal = currentSyllabus["Social Studies"] ?: 12
    val hindiTotal = currentSyllabus["Hindi"] ?: 10
    val teluguTotal = currentSyllabus["Telugu"] ?: 8

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            SubjectProgressItem("Mathematics", mathComp / mathTotal.toFloat(), "${(mathComp / mathTotal.toFloat() * 100).toInt()}%", "+8%", true)
            Spacer(modifier = Modifier.height(16.dp))
            SubjectProgressItem("Science", scienceComp / scienceTotal.toFloat(), "${(scienceComp / scienceTotal.toFloat() * 100).toInt()}%", "+12%", true)
            Spacer(modifier = Modifier.height(16.dp))
            SubjectProgressItem("English", englishComp / englishTotal.toFloat(), "${(englishComp / englishTotal.toFloat() * 100).toInt()}%", " - ", null)
            Spacer(modifier = Modifier.height(16.dp))
            SubjectProgressItem("Social Studies", ssComp / ssTotal.toFloat(), "${(ssComp / ssTotal.toFloat() * 100).toInt()}%", "-3%", false)
            Spacer(modifier = Modifier.height(16.dp))
            SubjectProgressItem("Hindi", hindiComp / hindiTotal.toFloat(), "${(hindiComp / hindiTotal.toFloat() * 100).toInt()}%", "+5%", true)
            Spacer(modifier = Modifier.height(16.dp))
            SubjectProgressItem("Telugu", teluguComp / teluguTotal.toFloat(), "${(teluguComp / teluguTotal.toFloat() * 100).toInt()}%", " - ", null)
        }
    }
}

@Composable
fun SubjectProgressItem(subject: String, progress: Float, progressText: String, trend: String, isPositive: Boolean?) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = subject, 
                fontWeight = FontWeight.Bold, 
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    text = progressText, 
                    fontSize = 13.sp, 
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                
                if (isPositive != null) {
                    Spacer(modifier = Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .background(
                                color = if (isPositive) colorResource(id = R.color.online_green_bg) else Color.Red.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = if (isPositive) R.drawable.ic_growth else R.drawable.ic_arrow_drop_down),
                                contentDescription = null,
                                tint = if (isPositive) colorResource(id = R.color.online_green_text) else Color.Red,
                                modifier = Modifier.size(10.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = trend, 
                                fontSize = 11.sp, 
                                color = if (isPositive) colorResource(id = R.color.online_green_text) else Color.Red,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                } else {
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = trend, 
                        fontSize = 11.sp, 
                        color = Color.Gray,
                        modifier = Modifier.padding(horizontal = 6.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp)),
            color = colorResource(id = R.color.green_primary),
            trackColor = colorResource(id = R.color.green_primary).copy(alpha = 0.1f),
            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
        )
    }
}

@Composable
fun WeeklyInsightsCard(
    weeklyXp: Int,
    averageAccuracy: Int,
    totalStudyTime: Int,
    studentGrade: String,
    completedChapters: Map<String, Set<String>>
) {
    val totalLessons = completedChapters.entries
        .filter { it.key.startsWith("$studentGrade-") }
        .sumOf { it.value.size }

    // Generate Dynamic Insights
    val insights = mutableListOf<String>()
    
    // Performance based insights
    if (averageAccuracy >= 90) {
        insights.add("Exceptional accuracy! You're mastering the concepts 🌟")
    } else if (averageAccuracy >= 75) {
        insights.add("Great consistency! Keep pushing for that 90% mark")
    } else if (averageAccuracy > 0) {
        insights.add("Keep practicing! Every quiz makes you stronger 💪")
    }

    // Progress based insights
    if (totalLessons > 0) {
        insights.add("You've completed $totalLessons lessons this week. Keep the momentum!")
    } else {
        insights.add("Ready to start a new lesson? Your goal is waiting! 📚")
    }

    // Subject focus (Dynamic recommendation)
    val subjects = listOf("Mathematics", "Science", "English", "Social Studies")
    val leastProgressSubject = subjects.minByOrNull { 
        completedChapters["$studentGrade-$it"]?.size ?: 0 
    }
    leastProgressSubject?.let {
        insights.add("Try focusing more on $it to balance your progress")
    }

    // Activity based insights
    if (totalStudyTime > 120) {
        insights.add("Impressive study streak! Don't forget to take small breaks ☕")
    } else if (totalStudyTime > 0) {
        insights.add("Good active time! Consistency is the key to success")
    }

    // Default if empty
    if (insights.isEmpty()) {
        insights.add("Welcome to RuralQuest! Start your first lesson to see insights")
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp, 
            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_reports),
                    contentDescription = null,
                    tint = Color(0xFF2196F3),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Weekly Insights",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            insights.take(4).forEach { insight ->
                Row(modifier = Modifier.padding(vertical = 4.dp)) {
                    Text(text = "•", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = insight, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
                }
            }
        }
    }
}

@Composable
fun ReportsHeader(isOnline: Boolean, showOnlinePill: Boolean, onBackClick: () -> Unit) {
    val headerGradient = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFF1976D2),
            Color(0xFF42A5F5)
        )
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(headerGradient)
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Back",
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onBackClick() },
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Progress Report",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        
        if (showOnlinePill) {
            OnlineStatusPill(isOnline = isOnline)
        }
    }
}

@Preview
@Composable
fun ReportsPreview() {
    ReportsScreen()
}
