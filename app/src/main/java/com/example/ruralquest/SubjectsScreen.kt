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
import androidx.compose.ui.text.style.TextAlign
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.ConnectivityBanner
import com.example.ruralquest.SubjectData
import com.example.ruralquest.ui.theme.RuralQuestTheme
import androidx.activity.compose.BackHandler

@Composable
fun SubjectsScreen(
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    subjects: List<SubjectData> = emptyList(),
    onSubjectClick: (String) -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    BackHandler(onBack = onHomeClick)
    Scaffold(
        topBar = {
            SubjectsHeader(isOnline, showOnlinePill)
        },
        bottomBar = {
            DashboardBottomNavigation(
                currentScreen = "Subjects",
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
                            colorResource(id = R.color.blue_light_bg).copy(alpha = 0.4f)
                        )
                    )
                )
        ) {
            ConnectivityBanner(isOnline = isOnline)
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
            Text(
                text = "Choose a subject to continue learning",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Grid Layout (Using Rows for simplicity in Scrollable Column)
            subjects.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    SubjectCard(
                        modifier = Modifier.weight(1f),
                        data = pair[0],
                        onClick = { onSubjectClick(pair[0].title) }
                    )
                    if (pair.size > 1) {
                        SubjectCard(
                            modifier = Modifier.weight(1f),
                            data = pair[1],
                            onClick = { onSubjectClick(pair[1].title) }
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
}

@Composable
fun SubjectCard(
    modifier: Modifier = Modifier,
    data: SubjectData,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(data.bgColor, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = data.iconRes),
                    contentDescription = null,
                    tint = data.color,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = data.title, 
                fontWeight = FontWeight.Bold, 
                fontSize = 16.sp, 
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = data.subtitle, 
                fontSize = 12.sp, 
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            LinearProgressIndicator(
                progress = data.progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = data.color,
                trackColor = data.color.copy(alpha = 0.1f),
                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = data.progressText, fontSize = 12.sp, color = data.color, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun SubjectsHeader(isOnline: Boolean = true, showOnlinePill: Boolean = true) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Subjects",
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
fun SubjectsScreenPreview() {
    SubjectsScreen()
}
