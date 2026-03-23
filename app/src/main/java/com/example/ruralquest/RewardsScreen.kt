package com.example.ruralquest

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
import androidx.activity.compose.BackHandler

@Composable
fun RewardsScreen(
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    unlockedAchievements: List<String> = emptyList(),
    earnedSubjectBadges: Map<String, Map<String, String>> = emptyMap(),
    streakCount: Int = 0,
    sessionManager: SessionManager? = null
) {
    BackHandler(onBack = onBackClick)
    Scaffold(
        topBar = {
            AchievementsHeader(isOnline, showOnlinePill, streakCount, onBackClick)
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
                            Color(0xFFFFE0B2).copy(alpha = 0.3f) // Light Orange
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            val allBadges = listOf(
                BadgeData("Quick Learner", "Complete 10 lessons", "Today", R.drawable.ic_star_outline, Color(0xFFFFD54F), Color(0xFFFFF8E1)),
                BadgeData("Quiz Master", "Score 80%+ on 5 quizzes", "Today", R.drawable.ic_trophy, Color(0xFFFFA000), Color(0xFFFFF3E0)),
                BadgeData("Perfect Score", "Get 100% on any quiz", "Today", R.drawable.ic_target, Color(0xFF4DB6AC), Color(0xFFE0F2F1)),
                BadgeData("Bookworm", "Visit the Dashboard 5 times", "Today", R.drawable.ic_book_icon, Color(0xFF81C784), Color(0xFFE8F5E9)),
                BadgeData("7 Day Streak", "Learn for 7 days in a row", "Today", R.drawable.ic_fire, Color(0xFFFF7043), Color(0xFFFFE0B2)),
                BadgeData("Math Genius", "Complete all Math chapters", "Today", R.drawable.ic_brain, Color(0xFFEC407A), Color(0xFFFCE4EC)),
                BadgeData("Science Explorer", "Complete all Science chapters", "Today", R.drawable.ic_flask, Color(0xFF42A5F5), Color(0xFFE3F2FD)),
                BadgeData("Grammar King", "Complete all English chapters", "Today", R.drawable.ic_graduation_cap, Color(0xFF66BB6A), Color(0xFFE8F5E9)),
                BadgeData("History Buff", "Complete all Social Studies chapters", "Today", R.drawable.ic_globe, Color(0xFF8D6E63), Color(0xFFEFEBE9)),
                BadgeData("Top of Class", "Reach #1 on leaderboard", "Today", R.drawable.ic_medal, Color(0xFF9575CD), Color(0xFFEDE7F6)),
                BadgeData("Champion", "Win 3 daily challenges", "Today", R.drawable.ic_trophy, Color(0xFFFFB74D), Color(0xFFFFF3E0))
            )

            val (earnedBadges, lockedBadges) = allBadges.partition { unlockedAchievements.contains(it.title) }
            val subjectBadgeCount = earnedSubjectBadges.values.sumOf { it.size }
            val totalEarned = earnedBadges.size + subjectBadgeCount

            // Summary Card
            SummaryStatsCard(
                earnedCount = totalEarned,
                lockedCount = lockedBadges.size,
                completionPercent = if (totalEarned > 0 || lockedBadges.isNotEmpty()) 
                    ((totalEarned * 100) / (totalEarned + lockedBadges.size)) else 0
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Global Achievements Section
            if (earnedBadges.isNotEmpty()) {
                SectionTitle(iconRes = R.drawable.ic_star_outline, title = "Achievements")
                Spacer(modifier = Modifier.height(16.dp))
                
                earnedBadges.forEach { badge ->
                    BadgeItem(badge, isLocked = false)
                    Spacer(modifier = Modifier.height(12.dp))
                }
                
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Subject Badges Section
            if (subjectBadgeCount > 0) {
                SectionTitle(iconRes = R.drawable.ic_trophy, title = "Subject Badges")
                Spacer(modifier = Modifier.height(16.dp))
                
                earnedSubjectBadges.forEach { (subject, chapters) ->
                    chapters.forEach { (chapter, level) ->
                        val badgeColor = when (level.lowercase()) {
                            "gold" -> colorResource(id = R.color.leaderboard_gold_text)
                            "silver" -> colorResource(id = R.color.leaderboard_silver_text)
                            "bronze" -> colorResource(id = R.color.leaderboard_bronze_text)
                            else -> Color.Gray
                        }
                        val bgColor = when (level.lowercase()) {
                            "gold" -> colorResource(id = R.color.leaderboard_gold_bg)
                            "silver" -> colorResource(id = R.color.leaderboard_silver_bg)
                            "bronze" -> colorResource(id = R.color.leaderboard_bronze_bg)
                            else -> Color.LightGray.copy(alpha = 0.2f)
                        }
                        
                        BadgeItem(
                            BadgeData(
                                title = "$subject: $chapter",
                                description = "Mastered with $level efficiency",
                                timeAgo = "Recently",
                                iconRes = R.drawable.ic_trophy,
                                iconColor = badgeColor,
                                bgColor = bgColor
                            ),
                            isLocked = false
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
            }

            if (lockedBadges.isNotEmpty()) {
                SectionTitle(iconRes = R.drawable.ic_lock, title = "Badges to Unlock")
                Spacer(modifier = Modifier.height(16.dp))
                
                lockedBadges.forEach { badge ->
                    BadgeItem(badge, isLocked = true)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun SummaryStatsCard(earnedCount: Int, lockedCount: Int, completionPercent: Int) {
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
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SummaryItem(
                label = "Earned", 
                value = earnedCount.toString().padStart(2, '0'), 
                valueColor = Color(0xFFFFA000), // Gold
                showDivider = true
            )
            SummaryItem(
                label = "To Unlock", 
                value = lockedCount.toString().padStart(2, '0'), 
                valueColor = Color(0xFF7986CB), // Indigo
                showDivider = true
            )
            SummaryItem(
                label = "Complete", 
                value = "$completionPercent%", 
                valueColor = Color(0xFF43A047), // Green
                showDivider = false
            )
        }
    }
}

@Composable
fun SummaryItem(label: String, value: String, valueColor: Color, showDivider: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(valueColor.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = value,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = valueColor
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(id = R.color.text_grey).copy(alpha = 0.5f)
            )
        }
        if (showDivider) {
            Spacer(modifier = Modifier.width(16.dp))
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(30.dp)
                    .background(Color.LightGray.copy(alpha = 0.2f))
            )
            Spacer(modifier = Modifier.width(16.dp))
        }
    }
}

@Composable
fun SectionTitle(iconRes: Int, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun BadgeItem(badge: BadgeData, isLocked: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isLocked) {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isLocked) 0.dp else 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Badge Icon Circle
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        color = if (isLocked) {
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
                        } else {
                            badge.bgColor.copy(alpha = 0.8f)
                        }, 
                        shape = CircleShape
                    )
                    .border(
                        width = 1.5.dp,
                        color = if (isLocked) {
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
                        } else {
                            badge.iconColor.copy(alpha = 0.3f)
                        },
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = badge.iconRes),
                    contentDescription = null,
                    tint = if (isLocked) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f) else badge.iconColor,
                    modifier = Modifier.size(28.dp)
                )
                
                if (isLocked) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_lock),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                        modifier = Modifier
                            .size(14.dp)
                            .align(Alignment.BottomEnd)
                            .background(Color.White, CircleShape)
                            .padding(2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(20.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = badge.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isLocked) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f) else MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isLocked) "GOAL: ${badge.description}" else badge.description,
                    fontSize = 13.sp,
                    color = if (isLocked) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    fontWeight = if (isLocked) FontWeight.Bold else FontWeight.Normal
                )
            }

            if (!isLocked) {
                Surface(
                    color = badge.iconColor.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "EARNED",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = badge.iconColor
                    )
                }
            }
        }
    }
}

data class BadgeData(
    val title: String,
    val description: String,
    val timeAgo: String,
    val iconRes: Int,
    val iconColor: Color,
    val bgColor: Color
)

@Composable
fun AchievementsHeader(isOnline: Boolean, showOnlinePill: Boolean, streak: Int = 0, onBackClick: () -> Unit) {
    val primaryGreen = colorResource(id = R.color.green_primary)
    val headerGradient = Brush.horizontalGradient(
        colors = listOf(
            primaryGreen,
            Color(0xFF43A047) // A slightly different green for gradient
        )
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(headerGradient)
            .statusBarsPadding()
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
                text = "Achievements",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        
        if (showOnlinePill) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Streak Pill
                Row(
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_lightning),
                        contentDescription = "Streak",
                        tint = Color(0xFFFFD54F),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = streak.toString(),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
                
                Spacer(modifier = Modifier.width(8.dp))
                
                OnlineStatusPill(isOnline = isOnline)
            }
        }
    }
}

@Preview
@Composable
fun AchievementsPreview() {
    RewardsScreen()
}

