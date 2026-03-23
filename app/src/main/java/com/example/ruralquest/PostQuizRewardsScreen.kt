package com.example.ruralquest

import androidx.activity.compose.BackHandler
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill

@Composable
fun PostQuizRewardsScreen(
    isDarkMode: Boolean = false,
    onBackClick: () -> Unit = {},
    onContinueClick: () -> Unit = {},
    onLeaderboardClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    badgeName: String? = null,
    streakCount: Int = 0,
    totalXp: Int = 0,
    xpEarned: Int = 0,
    accuracy: Int = 0
) {
    BackHandler(onBack = onBackClick)
    val yellowGradient = if (isDarkMode) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF422100), // Very Dark Orange/Brown
                Color(0xFF211000)  // Near Black
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFFFFD54F), // Light Yellow
                Color(0xFFFB8C00)  // Orange
            )
        )
    }

    Scaffold(
        topBar = {
            RewardsHeader(onBackClick, streakCount)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(yellowGradient)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Trophy Illustration
            Spacer(modifier = Modifier.height(24.dp))
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .background(Color.White.copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                 Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_trophy),
                        contentDescription = null,
                        tint = Color(0xFFFB8C00),
                        modifier = Modifier.size(50.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = if (badgeName != null) "Congratulations! 🥳" else "Chapter Completed! 📚",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (badgeName != null) "You've earned a new badge!" else "Keep practicing to earn badges!",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Dynamic Badge Card
            if (badgeName != null) {
                val badgeColor = when (badgeName) {
                    "Gold" -> colorResource(id = R.color.leaderboard_gold_text)
                    "Silver" -> colorResource(id = R.color.leaderboard_silver_text)
                    "Bronze" -> colorResource(id = R.color.leaderboard_bronze_text)
                    else -> colorResource(id = R.color.badge_gold_icon)
                }
                val badgeBg = when (badgeName) {
                    "Gold" -> colorResource(id = R.color.leaderboard_gold_bg)
                    "Silver" -> colorResource(id = R.color.leaderboard_silver_bg)
                    "Bronze" -> colorResource(id = R.color.leaderboard_bronze_bg)
                    else -> colorResource(id = R.color.badge_gold_bg)
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .background(badgeBg, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_trophy),
                                contentDescription = null,
                                tint = badgeColor,
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "$badgeName Medalist",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = when(badgeName) {
                                "Gold" -> "Perfect Score! 100% accuracy"
                                "Silver" -> "Excellent work! 80%+ accuracy"
                                "Bronze" -> "Good start! 60%+ accuracy"
                                else -> ""
                            },
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                // No badge earned card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .background(colorResource(id = R.color.blue_light_bg), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_book_icon),
                                contentDescription = null,
                                tint = colorResource(id = R.color.blue_primary),
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Learning Journey",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Every quiz is a step forward. Aim for 60%+ for a badge!",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Rewards Earned Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Rewards Earned",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    RewardItem(
                        iconRes = R.drawable.ic_star_outline,
                        iconTint = colorResource(id = R.color.badge_gold_icon),
                        bgColor = colorResource(id = R.color.badge_gold_bg),
                        title = "Experience Points",
                        subtitle = "Quiz completion bonus",
                        value = "+$xpEarned XP",
                        valueColor = Color(0xFFE65100)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    if (badgeName != null) {
                        val badgeColor = when (badgeName) {
                            "Gold" -> colorResource(id = R.color.leaderboard_gold_text)
                            "Silver" -> colorResource(id = R.color.leaderboard_silver_text)
                            "Bronze" -> colorResource(id = R.color.leaderboard_bronze_text)
                            else -> Color(0xFF7E57C2)
                        }
                        val badgeBg = when (badgeName) {
                            "Gold" -> colorResource(id = R.color.leaderboard_gold_bg)
                            "Silver" -> colorResource(id = R.color.leaderboard_silver_bg)
                            "Bronze" -> colorResource(id = R.color.leaderboard_bronze_bg)
                            else -> Color(0xFFF3E5F5)
                        }
                        
                        RewardItem(
                            iconRes = R.drawable.ic_trophy,
                            iconTint = badgeColor,
                            bgColor = badgeBg,
                            title = "New Badge",
                            subtitle = "$badgeName Medalist",
                            value = "Unlocked!",
                            valueColor = badgeColor
                        )
                    } else {
                        RewardItem(
                            iconRes = R.drawable.ic_book_icon,
                            iconTint = colorResource(id = R.color.blue_primary),
                            bgColor = colorResource(id = R.color.blue_light_bg),
                            title = "Knowledge Gained",
                            subtitle = "Chapter completed",
                            value = "Well done!",
                            valueColor = colorResource(id = R.color.blue_primary)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    RewardItem(
                        iconRes = R.drawable.ic_lightning,
                        iconTint = Color(0xFF2196F3),
                        bgColor = Color(0xFFE3F2FD),
                        title = "Streak Bonus",
                        subtitle = "7 day learning streak",
                        value = "+50 XP",
                        valueColor = Color(0xFF1976D2)
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Total XP Earned",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        Text(
                            text = "+${xpEarned} XP",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(id = R.color.online_green_text)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Level Progress Card
            val level = 1 + (totalXp / 500)
            val nextLevelXp = (level) * 500
            val currentLevelXp = (level - 1) * 500
            val progress = if (nextLevelXp > currentLevelXp) {
                ((totalXp - currentLevelXp).toFloat() / (nextLevelXp - currentLevelXp).toFloat()).coerceIn(0f, 1f)
            } else 0f
            val xpToNext = (nextLevelXp - totalXp).coerceAtLeast(0)

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(colorResource(id = R.color.green_primary), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$level",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Level $level",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = "${String.format("%,d", totalXp)} / ${String.format("%,d", nextLevelXp)} XP to Level ${level + 1}",
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.online_green_text)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = progress,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp),
                            color = colorResource(id = R.color.green_primary),
                            trackColor = colorResource(id = R.color.green_light_bg).copy(alpha = 0.4f),
                            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(
                    onClick = onLeaderboardClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(2.dp, colorResource(id = R.color.green_primary))
                ) {
                    Text(
                        text = "Leaderboard",
                        color = colorResource(id = R.color.green_primary),
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
                Button(
                    onClick = onContinueClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary))
                ) {
                    Text(
                        text = "Continue",
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
@Composable
fun RewardItem(
    iconRes: Int,
    iconTint: Color,
    bgColor: Color,
    title: String,
    subtitle: String,
    value: String,
    valueColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bgColor, RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}

@Composable
fun RewardsHeader(onBackClick: () -> Unit, streak: Int = 0) {
    val headerGradient = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFFE65100), // Deep Orange
            Color(0xFFFFB300)  // Amber
        )
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(headerGradient)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Back",
                tint = Color.White
            )
        }
        
        Text(
            text = "Rewards",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
        )
        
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
        
        OnlineStatusPill(
            backgroundColor = Color.White.copy(alpha = 0.2f),
            contentColor = Color.White
        )
    }
}

@Preview
@Composable
fun PostQuizRewardsPreview() {
    PostQuizRewardsScreen()
}
