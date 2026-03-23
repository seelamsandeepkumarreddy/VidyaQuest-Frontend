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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.ConnectivityBanner
import com.example.ruralquest.ChapterData
import android.widget.Toast
import androidx.activity.compose.BackHandler

@Composable
fun SubjectChaptersScreen(
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    subjectName: String = "Mathematics",
    selectedGrade: String = "8",
    chapters: List<ChapterData> = emptyList(),
    completedCount: Int = 5,
    totalCount: Int = 8,
    onBackClick: () -> Unit = {},
    onChapterClick: (ChapterData) -> Unit = {},
    onQuizClick: (ChapterData) -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    var showOfflineOverlay by remember { mutableStateOf(false) }
    val context = LocalContext.current
    Scaffold(
        topBar = {
            ChapterHeader(subjectName, isOnline, showOnlinePill, onBackClick)
        },
        bottomBar = {
            DashboardBottomNavigation(
                currentScreen = "Subjects", // It belongs to the Subjects flow
                onHomeClick = onHomeClick,
                onSubjectsClick = onSubjectsClick,
                onRewardsClick = onRewardsClick,
                onReportsClick = onReportsClick,
                onProfileClick = onProfileClick
            )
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
                            colorResource(id = R.color.purple_light_bg).copy(alpha = 0.4f)
                        )
                    )
                )
        ) {
            ConnectivityBanner(isOnline = isOnline)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
            // Curriculum Summary Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Grade $selectedGrade Curriculum",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    LinearProgressIndicator(
                        progress = if (totalCount > 0) completedCount.toFloat() / totalCount.toFloat() else 0f,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "$completedCount of $totalCount chapters completed",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Chapters List
            chapters.forEach { data ->
                ChapterItem(
                    data = data,
                    onClick = {
                        if (isOnline || data.isOffline) {
                            onChapterClick(data)
                        } else {
                            showOfflineOverlay = true
                        }
                    },
                    onQuizClick = {
                        if (isOnline || data.isOffline) {
                            onQuizClick(data)
                        } else {
                            showOfflineOverlay = true
                        }
                    }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
            }
        }
    }

    // Overlay removed due to reference missing in main activity, handled elsewhere
}

@Composable
fun ChapterItem(data: ChapterData, onClick: () -> Unit = {}, onQuizClick: () -> Unit = {}) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Icon
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = when {
                                data.isCompleted -> colorResource(id = R.color.online_green_bg)
                                data.isInProgress -> colorResource(id = R.color.blue_primary).copy(alpha = 0.1f)
                                else -> MaterialTheme.colorScheme.surface
                            },
                            shape = RoundedCornerShape(12.dp)
                        )
                        .border(
                            1.dp,
                            Color.Transparent,
                            RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(
                            id = when {
                                data.isCompleted -> R.drawable.ic_check_circle
                                else -> R.drawable.ic_book_icon
                            }
                        ),
                        contentDescription = null,
                        tint = when {
                            data.isCompleted -> colorResource(id = R.color.green_primary)
                            data.isInProgress -> colorResource(id = R.color.blue_primary)
                            else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                        },
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Text Content
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Chapter ${data.number}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (data.badge != null) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                painter = painterResource(id = R.drawable.ic_trophy),
                                contentDescription = "Badge",
                                tint = when (data.badge) {
                                    "Gold" -> colorResource(id = R.color.leaderboard_gold_text)
                                    "Silver" -> colorResource(id = R.color.leaderboard_silver_text)
                                    "Bronze" -> colorResource(id = R.color.leaderboard_bronze_text)
                                    else -> colorResource(id = R.color.badge_gold_icon)
                                },
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        if (data.isOffline) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .background(colorResource(id = R.color.online_green_bg), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "Offline",
                                    fontSize = 10.sp,
                                    color = colorResource(id = R.color.green_primary),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                    Text(
                        text = data.title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                        modifier = Modifier.padding(top = 2.dp),
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                    Text(
                        text = data.lessons,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                    )
                }

                // Percentage and Quiz Button
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "${(data.progress * 100).toInt()} %",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = when {
                            data.isCompleted -> colorResource(id = R.color.green_primary)
                            data.isInProgress -> colorResource(id = R.color.blue_primary)
                            else -> Color.LightGray
                        }
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Take Quiz Button
                    Surface(
                        modifier = Modifier
                            .clickable { onQuizClick() }
                            .clip(RoundedCornerShape(8.dp)),
                        color = colorResource(id = R.color.green_primary).copy(alpha = 0.1f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, colorResource(id = R.color.green_primary))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_lightning),
                                contentDescription = null,
                                tint = colorResource(id = R.color.green_primary),
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Quiz",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(id = R.color.green_primary)
                            )
                        }
                    }
                }
            }

            if (data.isInProgress) {
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = data.progress,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp),
                    color = colorResource(id = R.color.blue_primary),
                    trackColor = colorResource(id = R.color.blue_primary).copy(alpha = 0.1f),
                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                )
            }
        }
    }
}

@Composable
fun ChapterHeader(subjectName: String, isOnline: Boolean = true, showOnlinePill: Boolean = true, onBackClick: () -> Unit) {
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
            text = subjectName,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
        )

        if (showOnlinePill) {
            OnlineStatusPill(isOnline = isOnline)
        }
    }
}

@Preview
@Composable
fun SubjectChaptersScreenPreview() {
    SubjectChaptersScreen()
}


