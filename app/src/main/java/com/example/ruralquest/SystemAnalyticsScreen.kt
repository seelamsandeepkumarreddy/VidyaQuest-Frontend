package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.activity.compose.BackHandler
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.theme.RuralQuestTheme
import com.example.ruralquest.api.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SystemAnalyticsScreen(
    analyticsData: DetailedAnalyticsData? = null,
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onUsersClick: () -> Unit = {},
    onAnnounceClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    Scaffold(
        topBar = {
            SystemAnalyticsHeader(onBackClick)
        },
        bottomBar = {
            AdminBottomNavigation(
                currentScreen = "Analytics",
                onHomeClick = onHomeClick,
                onUsersClick = onUsersClick,
                onAnnounceClick = onAnnounceClick,
                onAnalyticsClick = { },
                onSettingsClick = onSettingsClick
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.background,
                            Color(0xFFF5F5F5).copy(alpha = 0.8f) // Light Grey
                        )
                    )
                )
                .padding(horizontal = 24.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Stats Grid
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    AnalyticsStatCard(
                        modifier = Modifier.weight(1f),
                        iconRes = R.drawable.ic_users_group,
                        value = (analyticsData?.totalUsers ?: 0).toString(),
                        label = "Total Users",
                        trend = "",
                        iconBg = colorResource(id = R.color.blue_light_bg),
                        iconTint = colorResource(id = R.color.blue_primary)
                    )
                    AnalyticsStatCard(
                        modifier = Modifier.weight(1f),
                        iconRes = R.drawable.ic_wifi_tethering,
                        value = (analyticsData?.activeToday ?: 0).toString(),
                        label = "Active Today",
                        trend = "",
                        iconBg = colorResource(id = R.color.online_green_bg),
                        iconTint = colorResource(id = R.color.online_green_text)
                    )
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    AnalyticsStatCard(
                        modifier = Modifier.weight(1f),
                        iconRes = R.drawable.ic_assignment,
                        value = if ((analyticsData?.lessonsTaken ?: 0) >= 1000) String.format("%.1fk", (analyticsData?.lessonsTaken ?: 0) / 1000f) else (analyticsData?.lessonsTaken ?: 0).toString(),
                        label = "Lessons Taken",
                        trend = "",
                        iconBg = colorResource(id = R.color.purple_light_bg),
                        iconTint = colorResource(id = R.color.purple_accent)
                    )
                    AnalyticsStatCard(
                        modifier = Modifier.weight(1f),
                        iconRes = R.drawable.ic_clock,
                        value = "${analyticsData?.avgSession ?: 0}m",
                        label = "Avg. Session",
                        trend = "",
                        iconBg = Color(0xFFFFF3E0),
                        iconTint = Color(0xFFFF9800)
                    )
                }
            }

            // User Growth Chart
            item {
                UserGrowthCard(analyticsData?.growth ?: emptyList())
            }

            // Engagement Metrics
            item {
                EngagementMetricsCard(
                    retention = (analyticsData?.engagement?.retention ?: 78) / 100f,
                    completion = (analyticsData?.engagement?.quizCompletion ?: 65) / 100f,
                    offline = (analyticsData?.engagement?.offlineUsage ?: 42) / 100f
                )
            }

            // System Health
            item {
                SystemHealthCard(
                    serverStatus = analyticsData?.systemHealth?.serverStatus ?: "Checking...",
                    dbStatus = analyticsData?.systemHealth?.dbStatus ?: "Checking...",
                    storagePct = analyticsData?.systemHealth?.storagePct ?: 0,
                    totalRecords = analyticsData?.systemHealth?.totalRecords ?: 0
                )
            }
        }
    }
}

@Composable
fun SystemAnalyticsHeader(onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 20.dp),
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
            text = "System Analytics",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f).padding(start = 8.dp)
        )

        // Online Status Pill
        Box(
            modifier = Modifier
                .background(
                    color = colorResource(id = R.color.online_green_bg),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_wifi_tethering),
                    contentDescription = null,
                    tint = colorResource(id = R.color.online_green_text),
                    modifier = Modifier.size(14.dp)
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
}

@Composable
fun AnalyticsStatCard(
    modifier: Modifier = Modifier,
    iconRes: Int,
    value: String,
    label: String,
    trend: String,
    iconBg: Color,
    iconTint: Color
) {
    Card(
        modifier = modifier.height(160.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(iconBg, RoundedCornerShape(12.dp)),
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
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun UserGrowthCard(growthData: List<MonthlyGrowthDto>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "User Growth",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 32.dp)
            )
            
            // Bar Chart with labels
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                val maxCount = (growthData.maxOfOrNull { it.count }?.coerceAtLeast(10) ?: 10).toFloat()
                
                growthData.forEach { dto ->
                    val weight = (dto.count / maxCount).coerceAtLeast(0.05f)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = dto.count.toString(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Gray,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .fillMaxHeight(weight * 0.7f) // Scale for header clearance
                                .background(
                                    color = colorResource(id = R.color.blue_primary),
                                    shape = RoundedCornerShape(12.dp)
                                )
                        )
                        Text(
                            text = dto.month,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Gray.copy(alpha = 0.8f),
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EngagementMetricsCard(retention: Float, completion: Float, offline: Float) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "Engagement Metrics",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            
            MetricProgress("Daily Retention", retention, colorResource(id = R.color.online_green_text))
            Spacer(modifier = Modifier.height(20.dp))
            MetricProgress("Quiz Completion Rate", completion, colorResource(id = R.color.blue_primary))
            Spacer(modifier = Modifier.height(20.dp))
            MetricProgress("Offline Usage", offline, Color(0xFFFFA000))
        }
    }
}

@Composable
fun MetricProgress(label: String, progress: Float, color: Color) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Text(text = "${(progress * 100).toInt()}%", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = color)
        }
        Spacer(modifier = Modifier.height(10.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(CircleShape),
            color = color,
            trackColor = Color.LightGray.copy(alpha = 0.2f),
            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
        )
    }
}

@Composable
fun SystemHealthCard(
    serverStatus: String = "Checking...",
    dbStatus: String = "Checking...",
    storagePct: Int = 0,
    totalRecords: Int = 0
) {
    val serverColor = if (serverStatus == "Operational") colorResource(id = R.color.online_green_text) else Color(0xFFFFA000)
    val dbColor = if (dbStatus == "Healthy") colorResource(id = R.color.online_green_text) else Color(0xFFFFA000)
    val storageColor = when {
        storagePct < 50 -> colorResource(id = R.color.online_green_text)
        storagePct < 80 -> Color(0xFFFFA000)
        else -> Color.Red
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "System Health",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            
            HealthItem("Server Status", serverStatus, serverColor)
            Spacer(modifier = Modifier.height(12.dp))
            HealthItem("Database", "$dbStatus ($totalRecords records)", dbColor)
            Spacer(modifier = Modifier.height(12.dp))
            HealthItem("Storage", "$storagePct% Used", storageColor)
        }
    }
}

@Composable
fun HealthItem(label: String, status: String, statusColor: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF1F8E9).copy(alpha = 0.8f), RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(8.dp).background(statusColor, CircleShape))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = label, 
                    fontSize = 14.sp, 
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
            }
            Text(text = status, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = statusColor)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SystemAnalyticsPreview() {
    RuralQuestTheme {
        SystemAnalyticsScreen()
    }
}
