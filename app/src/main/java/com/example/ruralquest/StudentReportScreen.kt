package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.activity.compose.BackHandler
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.api.ProgressData
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.ui.theme.RuralQuestTheme

@Composable
fun StudentReportScreen(
    studentName: String = "Priya Sharma",
    selectedGrade: String = "8",
    progressData: ProgressData? = null,
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    onBackClick: () -> Unit = {}
) {
    val unlockedAchievements = remember(progressData) {
        val list = mutableListOf<String>()
        progressData?.earnedBadges?.values?.forEach { badgesMap ->
            list.addAll(badgesMap.values)
        }
        list
    }
    BackHandler(onBack = onBackClick)
    Scaffold(
        topBar = {
            StudentReportHeader(isOnline, showOnlinePill, onBackClick)
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Profile Summary Card
            StudentReportProfileCard(studentName, selectedGrade, unlockedAchievements)

            Spacer(modifier = Modifier.height(24.dp))

            // Stats Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ReportStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_book_icon,
                    value = (progressData?.completedChapters?.values?.sumOf { it.size } ?: 0).toString(),
                    label = "Lessons",
                    iconTint = colorResource(id = R.color.blue_primary)
                )
                ReportStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_target,
                    value = "${progressData?.averageAccuracy ?: 0}%",
                    label = "Accuracy",
                    iconTint = colorResource(id = R.color.green_primary)
                )
                ReportStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_clock,
                    value = "${(progressData?.totalStudyTime ?: 0) / 60}h",
                    label = "Active",
                    iconTint = colorResource(id = R.color.purple_accent)
                )
                ReportStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_growth,
                    value = "${progressData?.totalXp ?: 0}",
                    label = "Total XP",
                    iconTint = Color(0xFFFFA000)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Weekly Performance Chart
            WeeklyPerformanceCard(progressData)

            Spacer(modifier = Modifier.height(32.dp))

            // Subject Progress
            SubjectProgressCard(progressData)

            Spacer(modifier = Modifier.height(32.dp))

            // Recent Achievements
            RecentAchievementsCard(unlockedAchievements)

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun StudentReportHeader(isOnline: Boolean, showOnlinePill: Boolean, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        Text(
            text = "Student Report",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
        )
        
        if (showOnlinePill) {
            OnlineStatusPill(isOnline = isOnline)
        }
    }
}

@Composable
fun StudentReportProfileCard(studentName: String, selectedGrade: String, unlockedAchievements: List<String>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // High-End Profile Header
            Box(contentAlignment = Alignment.BottomEnd) {
                Surface(
                    modifier = Modifier.size(100.dp),
                    shape = CircleShape,
                    color = colorResource(id = R.color.blue_primary).copy(alpha = 0.9f),
                    tonalElevation = 8.dp,
                    shadowElevation = 4.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        val initials = studentName.trim().split("\\s+".toRegex())
                            .filter { it.isNotEmpty() }
                            .take(2)
                            .map { it.take(1).uppercase() }
                            .joinToString("")
                        Text(
                            text = initials, 
                            color = Color.White, 
                            fontSize = 36.sp, 
                            fontWeight = FontWeight.Black,
                            letterSpacing = (-1).sp
                        )
                    }
                }
                Surface(
                    modifier = Modifier.size(34.dp),
                    shape = CircleShape,
                    color = Color(0xFFFBC02D),
                    tonalElevation = 10.dp,
                    shadowElevation = 6.dp,
                    border = androidx.compose.foundation.BorderStroke(2.5.dp, MaterialTheme.colorScheme.surface)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = unlockedAchievements.size.toString(), color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Black)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Architectural Name and Info
            Text(
                text = studentName,
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-0.8).sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
            Text(
                text = "Grade $selectedGrade • Academic Session 2024-25",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(28.dp))
            
            // Clean Badges Row
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (unlockedAchievements.isNotEmpty()) {
                    val topBadge = unlockedAchievements.first()
                    Surface(
                        color = Color(0xFFFFF3E0),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_star_filled),
                                contentDescription = null,
                                tint = Color(0xFFFFA000),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = topBadge,
                                fontSize = 12.sp,
                                color = Color(0xFFFFA000),
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                    
                    if (unlockedAchievements.size > 1) {
                        Spacer(modifier = Modifier.width(12.dp))
                        Surface(
                            color = colorResource(id = R.color.green_light_bg),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = unlockedAchievements[1],
                                fontSize = 12.sp,
                                color = colorResource(id = R.color.green_primary),
                                fontWeight = FontWeight.Black,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                } else {
                    Surface(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "Begin your journey!",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            fontWeight = FontWeight.Black,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ReportStatCard(modifier: Modifier = Modifier, iconRes: Int, value: String, label: String, iconTint: Color) {
    Card(
        modifier = modifier.height(120.dp),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                modifier = Modifier.size(40.dp),
                shape = CircleShape,
                color = iconTint.copy(alpha = 0.12f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = value, 
                fontSize = 18.sp, 
                fontWeight = FontWeight.Black, 
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label, 
                fontSize = 11.sp, 
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f), 
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun WeeklyPerformanceCard(progressData: ProgressData? = null) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Text(
                text = "Performance Highlights",
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-0.5).sp
            )
            Text(
                text = "Weekly Activity & Accuracy",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                // Since we don't have daily history, we show key metrics as architectural bars
                val metrics = listOf(
                    Triple("Avg Acc", progressData?.averageAccuracy ?: 0, colorResource(id = R.color.green_primary)),
                    Triple("Weekly XP", ((progressData?.weeklyXp ?: 0) / 10).coerceAtMost(100), colorResource(id = R.color.blue_primary)),
                    Triple("Completion", ((progressData?.quizCount ?: 0) * 10).coerceAtMost(100), colorResource(id = R.color.purple_accent))
                )
                
                metrics.forEach { (label, value, color) ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = if (label == "Weekly XP") "${progressData?.weeklyXp ?: 0}" else "$value%", 
                            fontSize = 14.sp, 
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.5f)
                                .height((value * 1.8).dp)
                                .background(
                                    color,
                                    RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
                                )
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = label, 
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f), 
                            fontSize = 11.sp, 
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SubjectProgressCard(progressData: ProgressData? = null) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Text(
                text = "Subject-Wise Mastery",
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-0.5).sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            
            val subjectsMastery = progressData?.subjectMastery
            val items = if (!subjectsMastery.isNullOrEmpty()) {
                subjectsMastery.entries.toList()
            } else {
                listOf(
                    java.util.AbstractMap.SimpleEntry("Mathematics", 0f),
                    java.util.AbstractMap.SimpleEntry("Science", 0f),
                    java.util.AbstractMap.SimpleEntry("English", 0f),
                    java.util.AbstractMap.SimpleEntry("Social Studies", 0f)
                )
            }

            // Define a vibrant, colorful palette
            val colorPalette = listOf(
                Color(0xFF00C853), // Vibrant Green
                Color(0xFF2962FF), // Deep Blue
                Color(0xFFFF6D00), // Deep Orange
                Color(0xFFAA00FF), // Deep Purple
                Color(0xFF00BFA5)  // Teal
            )

            Column(verticalArrangement = Arrangement.spacedBy(28.dp)) {
                items.forEachIndexed { index, entry ->
                    val name = entry.key
                    val progress = entry.value.coerceIn(0f, 1f)
                    val barColor = colorPalette[index % colorPalette.size]

                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = name, 
                                fontSize = 15.sp, 
                                fontWeight = FontWeight.Bold, 
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "${(progress * 100).toInt()}%", 
                                    fontSize = 14.sp, 
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_growth),
                                    contentDescription = null,
                                    tint = barColor,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp),
                            color = barColor,
                            trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RecentAchievementsCard(unlockedAchievements: List<String>) {
    val achievementMapper = mapOf(
        "Quick Learner" to Pair(R.drawable.ic_star_filled, Color(0xFFFBC02D)),
        "Quiz Master" to Pair(R.drawable.ic_trophy, Color(0xFFFFA000)),
        "Perfect Score" to Pair(R.drawable.ic_target, Color(0xFF4DB6AC)),
        "7 Day Streak" to Pair(R.drawable.ic_fire, Color(0xFFFF5722)),
        "Math Genius" to Pair(R.drawable.ic_brain, Color(0xFFEC407A)),
        "Science Explorer" to Pair(R.drawable.ic_flask, Color(0xFF42A5F5)),
        "Grammar King" to Pair(R.drawable.ic_graduation_cap, Color(0xFF66BB6A)),
        "History Buff" to Pair(R.drawable.ic_globe, Color(0xFF8D6E63)),
        "Top of Class" to Pair(R.drawable.ic_medal, Color(0xFF9575CD)),
        "Champion" to Pair(R.drawable.ic_trophy, Color(0xFFFFB74D))
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Text(
                text = "Recent Achievements",
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-0.5).sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                if (unlockedAchievements.isEmpty()) {
                    Text(
                        text = "No achievements yet. Keep learning!",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                } else {
                    unlockedAchievements.take(3).forEach { achievement ->
                        val info = achievementMapper[achievement] ?: Pair(R.drawable.ic_trophy, Color.Gray)
                        AchievementItem(iconRes = info.first, label = achievement, color = info.second)
                    }
                }
            }
        }
    }
}

@Composable
fun AchievementItem(iconRes: Int, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(color.copy(alpha = 0.08f), CircleShape)
                .border(2.dp, color.copy(alpha = 0.15f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(28.dp)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = label, 
            fontSize = 11.sp, 
            fontWeight = FontWeight.Bold, 
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun StudentReportPreview() {
    RuralQuestTheme {
        StudentReportScreen()
    }
}
