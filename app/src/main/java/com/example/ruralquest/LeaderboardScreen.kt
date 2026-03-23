package com.example.ruralquest

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.api.LeaderboardEntry
import com.example.ruralquest.ui.OnlineStatusPill

@Composable
fun LeaderboardScreen(
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    sessionManager: SessionManager? = null,
    totalXp: Int = 0,
    classRank: Int = 0,
    leaderboardData: List<LeaderboardEntry> = emptyList()
) {
    BackHandler(onBack = onBackClick)
    val studentName = sessionManager?.getFullName() ?: "Student"
    val currentUserId = sessionManager?.getUserId() ?: ""

    // Build ranking list from real data
    val allStudents = leaderboardData.mapIndexed { index, entry ->
        val initials = entry.name.split(" ").filter { it.isNotEmpty() }.take(2).map { it.take(1) }.joinToString("")
        val colors = listOf(
            Color(0xFF42A5F5), Color(0xFF66BB6A), Color(0xFFEF5350),
            Color(0xFFAB47BC), Color(0xFFFF7043), Color(0xFF26A69A),
            Color(0xFF5C6BC0), Color(0xFFEC407A), Color(0xFF8D6E63)
        )
        RankingData(
            rank = index + 1,
            name = entry.name,
            xp = "${String.format("%,d", entry.xp)} XP",
            streak = entry.streak.toString(),
            initials = initials,
            color = colors[index % colors.size],
            xpValue = entry.xp,
            id = entry.id
        )
    }

    // Find current user's rank
    val userRank = allStudents.indexOfFirst { it.id == currentUserId }.let { if (it >= 0) it + 1 else classRank }

    Scaffold(
        topBar = {
            LeaderboardHeader(onBackClick, isOnline, showOnlinePill)
        },
        bottomBar = {
            val userRole = sessionManager?.getSavedRole()?.lowercase() ?: "student"
            when {
                userRole == "teacher" || userRole == "faculty" -> {
                    TeacherBottomNavigation(
                        currentScreen = "TeacherAnalytics", // Closest match for Teacher
                        onHomeClick = onHomeClick,
                        onStudentsClick = onSubjectsClick, // Using onSubjectsClick as onStudentsClick for Teachers in this context
                        onAnalyticsClick = onRewardsClick, // Using onRewardsClick as onAnalyticsClick for Teachers
                        onContentClick = onReportsClick, // Using onReportsClick as onContentClick for Teachers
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
                        currentScreen = "Rewards",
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
                            Color(0xFFFFF8E1).copy(alpha = 0.5f)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            val initials = studentName.split(" ").filter { it.isNotEmpty() }.take(2).map { it.take(1) }.joinToString("")

            PodiumSection(allStudents)

            Spacer(modifier = Modifier.height(24.dp))

            // Your Position Card
            YourPositionCard(studentName, initials, totalXp = totalXp, classRank = userRank)

            Spacer(modifier = Modifier.height(24.dp))

            // Class Rankings List
            ClassRankingsSection(allStudents, currentUserId)
        }
    }
}

@Composable
fun PodiumSection(allStudents: List<RankingData>) {
    val first = allStudents.getOrNull(0)
    val second = allStudents.getOrNull(1)
    val third = allStudents.getOrNull(2)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        // 2nd Place
        if (second != null) {
            PodiumItem(
                rank = "2nd",
                name = second.name,
                score = second.xp,
                bgColor = Color(0xFFE0E0E0),
                initials = second.initials,
                initialsBg = second.color,
                height = 140.dp
            )
        } else {
            Spacer(modifier = Modifier.width(100.dp))
        }

        // 1st Place
        if (first != null) {
            PodiumItem(
                rank = "1st",
                name = first.name,
                score = first.xp,
                bgColor = Color(0xFFFFD54F),
                initials = first.initials,
                initialsBg = first.color,
                height = 180.dp,
                isWinner = true
            )
        } else {
            Spacer(modifier = Modifier.width(100.dp))
        }

        // 3rd Place
        if (third != null) {
            PodiumItem(
                rank = "3rd",
                name = third.name,
                score = third.xp,
                bgColor = Color(0xFF8D6E63),
                initials = third.initials,
                initialsBg = third.color,
                height = 120.dp
            )
        } else {
            Spacer(modifier = Modifier.width(100.dp))
        }
    }
}

@Composable
fun PodiumItem(
    rank: String,
    name: String,
    score: String,
    bgColor: Color,
    initials: String,
    initialsBg: Color,
    height: Dp,
    isWinner: Boolean = false
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(100.dp)
    ) {
        // Avatar
        Box(contentAlignment = Alignment.TopEnd) {
            Box(
                modifier = Modifier
                    .size(if (isWinner) 80.dp else 64.dp)
                    .background(initialsBg, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initials,
                    color = Color.White,
                    fontSize = if (isWinner) 24.sp else 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            if (isWinner) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(colorResource(id = R.color.daily_challenge_yellow_bg), CircleShape)
                        .border(1.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_lightning),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Podium Pillar
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(height),
            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp),
            colors = CardDefaults.cardColors(containerColor = bgColor)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_trophy),
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.8f),
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = rank,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = name,
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 12.sp
                )
                Text(
                    text = score,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun YourPositionCard(studentName: String, studentInitials: String, totalXp: Int = 0, classRank: Int = 0) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(MaterialTheme.colorScheme.primary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "#$classRank", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xFF42A5F5), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = studentInitials, color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = studentName,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Your Position",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${String.format("%,d", totalXp)} XP",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                // Level based on XP
                val level = 1 + (totalXp / 500)
                Text(
                    text = "Level $level",
                    fontSize = 12.sp,
                    color = Color(0xFF4CAF50),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ClassRankingsSection(allStudents: List<RankingData>, currentUserId: String) {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Text(
            text = "Class Rankings",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (allStudents.isEmpty()) {
            Text(
                text = "No students have completed quizzes yet.",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            allStudents.forEach { data ->
                val isUser = data.id == currentUserId
                RankingItem(
                    rank = data.rank,
                    name = data.name,
                    xp = data.xp,
                    streak = data.streak,
                    initials = data.initials,
                    initialsColor = data.color,
                    isFirst = data.rank == 1,
                    isSecond = data.rank == 2,
                    isThird = data.rank == 3,
                    isUser = isUser
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

data class RankingData(val rank: Int, val name: String, val xp: String, val streak: String, val initials: String, val color: Color, val xpValue: Int = 0, val id: String = "")

@Composable
fun RankingItem(
    rank: Int,
    name: String,
    xp: String,
    streak: String,
    initials: String,
    initialsColor: Color,
    isFirst: Boolean = false,
    isSecond: Boolean = false,
    isThird: Boolean = false,
    isUser: Boolean = false
) {
    val borderColor = when {
        isFirst -> colorResource(id = R.color.daily_challenge_yellow_bg)
        isSecond -> Color.LightGray
        isThird -> Color(0xFF8D6E63)
        else -> Color.Transparent
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (borderColor != Color.Transparent) Modifier.border(1.dp, borderColor, RoundedCornerShape(16.dp)) else Modifier),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = if (isUser) MaterialTheme.colorScheme.primary.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isFirst || isSecond || isThird) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_trophy),
                    contentDescription = null,
                    tint = when {
                        isFirst -> colorResource(id = R.color.daily_challenge_yellow_bg)
                        isSecond -> Color.LightGray
                        else -> Color(0xFF8D6E63)
                    },
                    modifier = Modifier.size(24.dp)
                )
            } else {
                Text(
                    text = rank.toString(),
                    modifier = Modifier.width(24.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(initialsColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = initials, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = name,
                        fontWeight = FontWeight.Bold,
                        color = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                    if (isUser) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "(You)", fontSize = 10.sp, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(text = xp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_fire),
                        contentDescription = null,
                        tint = Color(0xFFFF5722),
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = streak, fontSize = 12.sp, color = Color(0xFFFF9800), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun LeaderboardHeader(onBackClick: () -> Unit, isOnline: Boolean = true, showOnlinePill: Boolean = true) {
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
            text = "Leaderboard",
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

@Preview
@Composable
fun LeaderboardScreenPreview() {
    LeaderboardScreen()
}
