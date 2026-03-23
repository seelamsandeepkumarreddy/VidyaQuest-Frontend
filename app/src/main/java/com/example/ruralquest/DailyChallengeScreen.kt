package com.example.ruralquest

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.theme.RuralQuestTheme
import com.example.ruralquest.api.DailyChallengeDto
import com.example.ruralquest.api.QuestionDto
import androidx.activity.compose.BackHandler

@Composable
fun DailyChallengeScreen(
    challenge: DailyChallengeDto?,
    isCompleted: Boolean = false,
    onBackClick: () -> Unit = {},
    onStartChallengeClick: (List<QuestionDto>) -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    Scaffold(
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(16.dp)
            ) {
                Button(
                    onClick = { challenge?.questions?.let { onStartChallengeClick(it) } },
                    enabled = challenge != null && !isCompleted,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCompleted) colorResource(id = R.color.online_green_text) else MaterialTheme.colorScheme.primary,
                        disabledContainerColor = if (isCompleted) colorResource(id = R.color.online_green_bg) else MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                    )
                ) {
                    Icon(
                        painter = painterResource(id = if (isCompleted) R.drawable.ic_check_circle else R.drawable.ic_lightning),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = if (isCompleted) colorResource(id = R.color.green_primary) else Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isCompleted) "Completed" else "Start Challenge",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isCompleted) colorResource(id = R.color.green_primary) else Color.White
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
                            colorResource(id = R.color.daily_challenge_yellow_bg).copy(alpha = 0.2f)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_back),
                        contentDescription = "Back",
                        modifier = Modifier
                            .clickable { onBackClick() }
                            .padding(end = 16.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Daily Challenge",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                
                // Online Status
                Box(
                    modifier = Modifier
                        .background(
                            color = colorResource(id = R.color.online_green_bg),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(colorResource(id = R.color.online_green_text), CircleShape)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Online",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = colorResource(id = R.color.online_green_text)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Hero Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    colorResource(id = R.color.daily_challenge_yellow_bg).copy(alpha = 0.1f),
                                    colorResource(id = R.color.daily_challenge_orange).copy(alpha = 0.05f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_lightning),
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            colorFilter = ColorFilter.tint(colorResource(id = R.color.daily_challenge_yellow_bg))
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                         Text(
                            text = challenge?.title ?: "Daily Challenge",
                            color = colorResource(id = R.color.daily_challenge_orange), 
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                         Row(verticalAlignment = Alignment.CenterVertically) {
                             var countdownText by remember { mutableStateOf("00:00:00") }
                             
                             LaunchedEffect(Unit) {
                                 while(true) {
                                     val now = java.util.Calendar.getInstance()
                                     val midnight = java.util.Calendar.getInstance().apply {
                                         add(java.util.Calendar.DAY_OF_YEAR, 1)
                                         set(java.util.Calendar.HOUR_OF_DAY, 0)
                                         set(java.util.Calendar.MINUTE, 0)
                                         set(java.util.Calendar.SECOND, 0)
                                     }
                                     val diff = midnight.timeInMillis - now.timeInMillis
                                     val h = diff / (1000 * 60 * 60)
                                     val m = (diff / (1000 * 60)) % 60
                                     val s = (diff / 1000) % 60
                                     countdownText = String.format("%02d:%02d:%02d", h, m, s)
                                     kotlinx.coroutines.delay(1000L)
                                 }
                             }

                             Icon(
                                 painter = painterResource(id = R.drawable.ic_clock), 
                                 contentDescription = null, 
                                 tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), 
                                 modifier = Modifier.size(16.dp)
                             )
                             Spacer(modifier = Modifier.width(4.dp))
                             Text(
                                 text = "Ends in: $countdownText", 
                                 color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), 
                                 fontSize = 13.sp,
                                 fontWeight = FontWeight.Medium
                             )
                         }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Challenge Details Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Challenge Details", 
                        fontWeight = FontWeight.Bold, 
                        fontSize = 16.sp, 
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    DetailRow(
                        iconRes = R.drawable.ic_book_icon, 
                        iconBg = colorResource(id = R.color.blue_light_bg).copy(alpha = 0.4f),
                        iconTint = colorResource(id = R.color.blue_primary),
                        title = "${challenge?.questions?.size ?: 0} Questions",
                        subtitle = "Teacher curated problems"
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    DetailRow(
                        iconRes = R.drawable.ic_clock,
                        iconBg = colorResource(id = R.color.online_green_bg).copy(alpha = 0.4f),
                        iconTint = colorResource(id = R.color.online_green_text), 
                        title = "5 Minutes",
                        subtitle = "Time limit for all questions"
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    DetailRow(
                        iconRes = R.drawable.ic_star_outline, 
                        iconBg = colorResource(id = R.color.badge_gold_bg).copy(alpha = 0.4f),
                        iconTint = colorResource(id = R.color.badge_gold_icon),
                        title = "100 Bonus XP",
                        subtitle = "Complete with 80%+ accuracy"
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Rewards Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                 colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                 elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                 border = androidx.compose.foundation.BorderStroke(1.dp, colorResource(id = R.color.purple_light_bg).copy(alpha = 0.5f)) 
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(painter = painterResource(id = R.drawable.ic_gift), contentDescription = null, tint = MaterialTheme.colorScheme.primary) 
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Potential Rewards", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        RewardItem(iconRes = R.drawable.ic_trophy, title = "Accuracy", value = "100 XP", color = colorResource(id = R.color.badge_gold_icon))
                        RewardItem(iconRes = R.drawable.ic_lightning, title = "Complete", value = "50 XP", color = colorResource(id = R.color.blue_primary))
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(80.dp)) // Space for Bottom Button
        }
    }
}

@Composable
fun DetailRow(iconRes: Int, iconBg: Color, iconTint: Color, title: String, subtitle: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(iconBg, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            // Icon handling
            Icon(painter = painterResource(id = iconRes), contentDescription = null, tint = iconTint, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = title, 
                fontWeight = FontWeight.Bold, 
                fontSize = 16.sp, 
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle, 
                fontSize = 12.sp, 
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun RewardItem(iconRes: Int, title: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(painter = painterResource(id = iconRes), contentDescription = null, tint = color, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title, 
            fontSize = 12.sp, 
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        )
        Text(
            text = value, 
            fontSize = 14.sp, 
            fontWeight = FontWeight.Bold, 
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun LeaderboardItem(rank: Int, name: String, score: String, bgColor: Color, rankColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bgColor, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(rankColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                 Text(text = rank.toString(), color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = name, 
                fontWeight = FontWeight.SemiBold, 
                fontSize = 16.sp, 
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        
        Text(
            text = score, 
            fontWeight = FontWeight.Bold, 
            fontSize = 16.sp, 
            color = MaterialTheme.colorScheme.onSurface
        ) 
    }
}
