package com.example.ruralquest

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.activity.compose.BackHandler
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.api.DailyChallengeDto
import kotlinx.coroutines.launch
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.ConnectivityBanner
import com.example.ruralquest.ui.theme.RuralQuestTheme

@Composable
fun DashboardScreen(
    isOnline: Boolean = true,
    selectedGrade: String = "8",
    completedChapters: Map<String, Set<String>> = emptyMap(),
    lastAccessedSubject: String = "Mathematics",
    lastAccessedChapter: String = "Fractions",
    onLogoutClick: () -> Unit = {},
    onChallengeClick: (DailyChallengeDto) -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onContinueLearningClick: () -> Unit = {},
    showOnlinePill: Boolean = true,
    unlockedAchievements: List<String> = emptyList(),
    notifications: List<NotificationData> = emptyList(),
    onNotificationClick: () -> Unit = {},
    sessionManager: SessionManager? = null,
    badgeCount: Int = 0,
    classRank: Int = 0,
    averageAccuracy: Int = 0,
    totalXp: Int = 0,
    streakCount: Int = 0,
    onChatbotClick: () -> Unit = {},
    onBadgeClick: () -> Unit = {},
    onLeaderboardClick: () -> Unit = {}
) {
    val activity = (androidx.compose.ui.platform.LocalContext.current as? android.app.Activity)
    BackHandler(onBack = {
        activity?.finish()
    })

    val studentName = sessionManager?.getFullName() ?: "Student"
    val studentGrade = sessionManager?.getSavedGrade() ?: selectedGrade

    var activeChallenge by remember { mutableStateOf<DailyChallengeDto?>(null) }

    LaunchedEffect(studentGrade, isOnline) {
        if (isOnline) {
            try {
                val response = RetrofitClient.instance.getActiveChallenge(studentGrade)
                if (response.isSuccessful) {
                    activeChallenge = response.body()?.data
                }
            } catch (e: Exception) {
                android.util.Log.e("DashboardScreen", "Error fetching challenge: ${e.message}")
            }
        }
    }

    Scaffold(
        bottomBar = {
            DashboardBottomNavigation(
                currentScreen = "Home",
                onHomeClick = { /* Already here */ },
                onSubjectsClick = onSubjectsClick,
                onRewardsClick = onRewardsClick,
                onReportsClick = onReportsClick,
                onProfileClick = onProfileClick
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onChatbotClick,
                containerColor = colorResource(id = R.color.green_primary),
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_chat),
                    contentDescription = "Chatbot"
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.background,
                            colorResource(id = R.color.green_light_bg).copy(alpha = 0.5f)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(top = 8.dp, bottom = 16.dp, start = 24.dp, end = 24.dp)
            ) {
                // Top Bar
                TopBar(isOnline, showOnlinePill, notifications, onNotificationClick, onLogoutClick)

                ConnectivityBanner(isOnline)

                Spacer(modifier = Modifier.height(24.dp))

                // Profile Progress Card
                val studentId = sessionManager?.getUserId() ?: "VQ-2026001"
                ProfileProgressCard(
                    name = studentName, 
                    userId = studentId, 
                    selectedGrade = studentGrade, 
                    totalXpValue = totalXp, 
                    maxXp = 5000,
                    streakCount = streakCount
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Stats Row
                StatsRow(
                    badgeCount = badgeCount, 
                    classRank = classRank, 
                    accuracy = averageAccuracy,
                    onBadgeClick = onBadgeClick,
                    onLeaderboardClick = onLeaderboardClick
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Daily Challenge Card
                activeChallenge?.let { challenge ->
                    DailyChallengeCard(
                        challenge = challenge,
                        onClick = { onChallengeClick(challenge) }
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Continue Learning Section
                SectionHeader(title = "Continue Learning", actionText = "See All")
                Spacer(modifier = Modifier.height(16.dp))
                ContinueLearningCard(
                    selectedGrade = studentGrade,
                    completedChapters = completedChapters,
                    subject = lastAccessedSubject,
                    chapter = lastAccessedChapter,
                    onClick = onContinueLearningClick
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Recent Achievements Section
                SectionHeader(
                    title = "Recent Achievements", 
                    actionText = "View All", 
                    onActionClick = onRewardsClick
                )
                Spacer(modifier = Modifier.height(16.dp))
                RecentAchievementsRow(unlockedAchievements)
                
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun TopBar(
    isOnline: Boolean, 
    showOnlinePill: Boolean = true, 
    notifications: List<NotificationData> = emptyList(),
    onNotificationClick: () -> Unit = {},
    onLogoutClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "VidyaQuest",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f)
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            // Online Status Pill
            if (showOnlinePill) {
                OnlineStatusPill(isOnline = isOnline)
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Notification Bell
            Box(modifier = Modifier.clickable { onNotificationClick() }) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_notification),
                    contentDescription = "Notifications",
                    tint = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.size(24.dp)
                )
                
                val unreadCount = notifications.count { !it.isRead }
                    if (unreadCount > 0) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .background(Color.Red, CircleShape)
                                .align(Alignment.TopEnd)
                                .offset(x = 4.dp, y = (-4).dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (unreadCount > 9) "9+" else unreadCount.toString(),
                                color = Color.White,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                style = TextStyle(
                                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                                )
                            )
                        }
                    }
            }
        }
    }
}

@Composable
fun ProfileProgressCard(
    name: String, 
    userId: String, 
    selectedGrade: String, 
    totalXpValue: Int = 0, 
    maxXp: Int = 3000,
    streakCount: Int = 0
) {
    val initials = name.split(" ").filter { it.isNotEmpty() }.take(2).map { it.take(1) }.joinToString("")
    val progress = (totalXpValue.toFloat() / maxXp).coerceAtMost(1f)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp) // Subtle shadow
    ) {
        Box(modifier = Modifier.padding(16.dp)) { // Inner padding
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    // Avatar Area
                     Box(
                        contentAlignment = Alignment.BottomEnd
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(colorResource(id = R.color.blue_primary), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = initials, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        val greeting = remember {
                            val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
                            when (hour) {
                                in 0..11 -> "Good Morning!"
                                in 12..16 -> "Good Afternoon!"
                                else -> "Good Evening!"
                            }
                        }
                        Text(
                            text = greeting,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        Text(
                            text = name,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            color = colorResource(id = R.color.blue_primary).copy(alpha = 0.1f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "ID: ${userId.ifBlank { "VQ-2026001" }}",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(id = R.color.blue_primary)
                            )
                        }
                    }
                     
                      Spacer(modifier = Modifier.weight(1f))
                     
                      // Flame Icon with Streak Count
                      Row(
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(4.dp)
                      ) {
                          Text(
                              text = streakCount.toString(),
                              fontSize = 18.sp,
                              fontWeight = FontWeight.Bold,
                              color = colorResource(id = R.color.streak_fire)
                          )
                          Image(
                              painter = painterResource(id = R.drawable.ic_fire),
                              contentDescription = "Streak",
                              modifier = Modifier.size(24.dp)
                          )
                      }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Progress Bar Section
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Your Progress", 
                        fontSize = 12.sp, 
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "${String.format("%,d", totalXpValue)} / ${String.format("%,d", maxXp)} XP", 
                        fontSize = 12.sp, 
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Custom Progress Bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f), RoundedCornerShape(4.dp)) // Track
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress)
                            .height(8.dp)
                            .background(colorResource(id = R.color.green_primary), RoundedCornerShape(4.dp)) // Fill
                    )
                }
            }
        }
    }
}

@Composable
fun StatsRow(
    badgeCount: Int = 0, 
    classRank: Int = 0, 
    accuracy: Int = 0, 
    onBadgeClick: () -> Unit = {},
    onLeaderboardClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        if (badgeCount > 0) {
            StatCard(
                iconRes = R.drawable.ic_trophy,
                value = "$badgeCount",
                label = "Badges",
                bgColor = colorResource(id = R.color.badge_gold_bg),
                iconColor = colorResource(id = R.color.badge_gold_icon),
                modifier = Modifier.weight(1f),
                onClick = onBadgeClick
            )
            Spacer(modifier = Modifier.width(12.dp))
        }
        StatCard(
            iconRes = R.drawable.ic_lightning,
            value = when {
                classRank > 0 -> "#$classRank"
                classRank == -1 -> "N/A"
                else -> "--"
            },
            label = "Class Rank",
            bgColor = colorResource(id = R.color.rank_purple_bg),
            iconColor = colorResource(id = R.color.rank_purple_icon),
            modifier = Modifier.weight(1f),
            onClick = onLeaderboardClick
        )
        Spacer(modifier = Modifier.width(12.dp))
        StatCard(
            iconRes = R.drawable.ic_target,
            value = if (accuracy > 0) "$accuracy%" else "--",
            label = "Accuracy",
            bgColor = colorResource(id = R.color.accuracy_blue_bg),
            iconColor = colorResource(id = R.color.accuracy_blue_icon),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun StatCard(
    iconRes: Int,
    value: String,
    label: String,
    bgColor: Color,
    iconColor: Color,
    modifier: Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier.height(110.dp).clickable { onClick() }, // Fixed height for uniformity
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(bgColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value, 
                fontWeight = FontWeight.Bold, 
                fontSize = 18.sp, 
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label, 
                fontSize = 12.sp, 
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun DailyChallengeCard(challenge: DailyChallengeDto, onClick: () -> Unit = {}) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }, // Make clickable
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, colorResource(id = R.color.daily_challenge_yellow_bg))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(colorResource(id = R.color.daily_challenge_yellow_bg), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_lightning),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Daily Challenge", color = colorResource(id = R.color.daily_challenge_orange), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text(
                    text = challenge.title, 
                    color = MaterialTheme.colorScheme.onSurface, 
                    fontSize = 16.sp, 
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = challenge.description ?: "Complete for 100 bonus XP!", 
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), 
                    fontSize = 12.sp
                )
            }
            
            Icon(
                painter = painterResource(id = R.drawable.ic_book_icon),
                contentDescription = "Play",
                tint = colorResource(id = R.color.daily_challenge_orange),
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Composable
fun SectionHeader(title: String, actionText: String, onActionClick: () -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title, 
            fontSize = 18.sp, 
            fontWeight = FontWeight.Bold, 
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = actionText, 
            fontSize = 14.sp, 
            color = colorResource(id = R.color.green_primary), 
            fontWeight = FontWeight.SemiBold, 
            modifier = Modifier.clickable { onActionClick() }
        )
    }
}

@Composable
fun ContinueLearningCard(
    selectedGrade: String,
    completedChapters: Map<String, Set<String>>,
    subject: String,
    chapter: String,
    onClick: () -> Unit
) {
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
        ),
        "10" to mapOf(
            "Mathematics" to 14,
            "Science" to 13,
            "English" to 10,
            "Social Studies" to 12,
            "Hindi" to 10,
            "Telugu" to 10
        )
    )

    val gradeSyllabus = syllabusMap[selectedGrade] ?: syllabusMap["8"]!!
    val totalCount = gradeSyllabus[subject] ?: 10
    val completedCount = completedChapters["$selectedGrade-$subject"]?.size ?: 0
    val progress = if (totalCount > 0) (completedCount.toFloat() / totalCount).coerceAtMost(1f) else 0f
    
    val iconRes = when (subject) {
        "Science" -> R.drawable.ic_flask
        "Social Studies" -> R.drawable.ic_globe
        "Hindi", "Telugu" -> R.drawable.ic_language
        "English" -> R.drawable.ic_book_icon
        else -> R.drawable.ic_calculator
    }
    
    val tintColor = when (subject) {
        "Science" -> colorResource(id = R.color.green_primary)
        "English" -> colorResource(id = R.color.purple_accent)
        "Social Studies" -> colorResource(id = R.color.orange_accent)
        "Hindi" -> Color.Red
        "Telugu" -> colorResource(id = R.color.blue_primary)
        else -> colorResource(id = R.color.blue_primary)
    }
    
    val bgColor = when (subject) {
        "Science" -> Color(0xFFE8F5E9)
        "English" -> Color(0xFFF3E5F5)
        "Social Studies" -> Color(0xFFFFF3E0)
        "Hindi" -> Color(0xFFFFEBEE)
        "Telugu" -> Color(0xFFE1F5FE)
        else -> Color(0xFFE3F2FD)
    }

    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(bgColor, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    tint = tintColor,
                    modifier = Modifier.size(28.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = subject, 
                    fontWeight = FontWeight.Bold, 
                    fontSize = 16.sp, 
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Continuing: $chapter", 
                    fontSize = 12.sp, 
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Progress Bar
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                         modifier = Modifier
                             .weight(1f)
                             .height(6.dp)
                             .background(bgColor, RoundedCornerShape(3.dp))
                    ) {
                         Box(
                             modifier = Modifier
                                 .fillMaxWidth(progress)
                                 .height(6.dp)
                                 .background(tintColor, RoundedCornerShape(3.dp))
                         )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "${(progress * 100).toInt()}%", fontSize = 12.sp, color = tintColor, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun RecentAchievementsRow(unlockedAchievements: List<String>) {
    val achievementMapper = mapOf(
        "Quick Learner" to Triple(R.drawable.ic_star_outline, colorResource(id = R.color.achievement_bg_1), colorResource(id = R.color.badge_gold_icon)),
        "Quiz Master" to Triple(R.drawable.ic_trophy, colorResource(id = R.color.achievement_bg_1), colorResource(id = R.color.badge_gold_icon)),
        "Perfect Score" to Triple(R.drawable.ic_target, colorResource(id = R.color.achievement_bg_3), colorResource(id = R.color.online_green_text)),
        "Bookworm" to Triple(R.drawable.ic_book_icon, Color(0xFFE8F5E9), Color(0xFF81C784)),
        "7 Day Streak" to Triple(R.drawable.ic_fire, colorResource(id = R.color.achievement_bg_2), colorResource(id = R.color.streak_fire)),
        "Math Genius" to Triple(R.drawable.ic_brain, Color(0xFFFCE4EC), Color(0xFFEC407A)),
        "Science Explorer" to Triple(R.drawable.ic_flask, Color(0xFFE3F2FD), Color(0xFF42A5F5)),
        "Grammar King" to Triple(R.drawable.ic_graduation_cap, Color(0xFFE8F5E9), Color(0xFF66BB6A)),
        "History Buff" to Triple(R.drawable.ic_globe, Color(0xFFEFEBE9), Color(0xFF8D6E63)),
        "Top of Class" to Triple(R.drawable.ic_medal, Color(0xFFEDE7F6), Color(0xFF9575CD)),
        "Champion" to Triple(R.drawable.ic_trophy, Color(0xFFFFF3E0), Color(0xFFFFB74D))
    )

    val combinedAchievements = unlockedAchievements.distinct()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (combinedAchievements.isEmpty()) {
            // Show some locked placeholders or a message
            repeat(4) { index ->
                LockedAchievementPlaceholder(index)
            }
        } else {
            combinedAchievements.takeLast(10).forEach { achievement ->
                val info = achievementMapper[achievement] ?: Triple(R.drawable.ic_trophy, Color(0xFFE3F2FD), colorResource(id = R.color.blue_primary))
                AchievementItem(
                    iconRes = info.first,
                    label = if (achievement.contains(":")) {
                        val parts = achievement.split(": ")
                        if (parts.size > 1) "${parts[0]}\n${parts[1]}" else achievement
                    } else {
                        achievement.replace(" ", "\n")
                    },
                    color = info.second,
                    iconTint = info.third
                )
            }
        }
    }
}

@Composable
fun LockedAchievementPlaceholder(index: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.alpha(0.3f)) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(MaterialTheme.colorScheme.surface, CircleShape)
                .border(1.dp, Color.Gray, CircleShape),
             contentAlignment = Alignment.Center
        ) {
             Box(
                 modifier = Modifier.size(50.dp).background(Color.LightGray.copy(alpha = 0.2f), CircleShape),
                 contentAlignment = Alignment.Center
             ) {
                 Icon(painter = painterResource(id = R.drawable.ic_lock), contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
             }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Locked", 
            fontSize = 11.sp, 
            color = MaterialTheme.colorScheme.onSurface, 
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

@Composable
fun AchievementItem(iconRes: Int, label: String, color: Color, iconTint: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(MaterialTheme.colorScheme.surface, CircleShape)
                .border(1.dp, color, CircleShape), // Using bg color as border or fill? Design implies fill. Let's try fill with light alpha or just border.
             contentAlignment = Alignment.Center
        ) {
             // Actually looks like a filled circle with the BG color
             Box(
                 modifier = Modifier.size(50.dp).background(color, CircleShape), // Inner circle
                 contentAlignment = Alignment.Center
             ) {
                 Icon(painter = painterResource(id = iconRes), contentDescription = null, tint = iconTint, modifier = Modifier.size(24.dp))
             }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label, 
            fontSize = 12.sp, 
            color = MaterialTheme.colorScheme.onSurface, 
            textAlign = androidx.compose.ui.text.style.TextAlign.Center, 
            lineHeight = 16.sp
        )
    }
}


@Composable
fun DashboardBottomNavigation(
    currentScreen: String = "Home",
    onHomeClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        // Home
        NavigationBarItem(
            selected = currentScreen == "Home",
            onClick = onHomeClick,
            icon = { Icon(painter = painterResource(id = R.drawable.ic_home), contentDescription = "Home") },
            label = { Text("Home") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        )
        // Subjects
        NavigationBarItem(
            selected = currentScreen == "Subjects",
            onClick = onSubjectsClick,
            icon = { Icon(painter = painterResource(id = R.drawable.ic_book_icon), contentDescription = "Subjects") },
            label = { Text("Subjects") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
            )
        )
         // Rewards
        NavigationBarItem(
            selected = currentScreen == "Rewards",
            onClick = onRewardsClick,
            icon = { Icon(painter = painterResource(id = R.drawable.ic_trophy), contentDescription = "Rewards") },
            label = { Text("Rewards") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
            )
        )
        NavigationBarItem(
            selected = currentScreen == "Reports",
            onClick = onReportsClick,
            icon = { Icon(painter = painterResource(id = R.drawable.ic_reports), contentDescription = "Reports") },
            label = { Text("Reports") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
            )
        )
         // Profile
        NavigationBarItem(
            selected = currentScreen == "Profile",
            onClick = onProfileClick,
            icon = { Icon(painter = painterResource(id = R.drawable.ic_profile), contentDescription = "Profile") },
            label = { Text("Profile") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NewDashboardPreview() {
    RuralQuestTheme {
        DashboardScreen()
    }
}
