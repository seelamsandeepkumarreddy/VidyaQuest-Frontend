package com.example.ruralquest

import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.ui.theme.RuralQuestTheme
import com.example.ruralquest.api.AdminNotificationDto
import com.example.ruralquest.api.AdminStats
import com.example.ruralquest.api.ActivityItem


@Composable
fun AdminDashboardScreen(
    isOnline: Boolean = true,
    onProfileClick: () -> Unit = {},
    onUsersClick: () -> Unit = {},
    onAnnounceClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
    notifications: List<NotificationData> = emptyList(),
    onNotificationClick: () -> Unit = {},
    onChatbotClick: () -> Unit = {},
    adminStats: AdminStats = AdminStats(),
    adminName: String = "Admin",
    attendanceRate: Int = 0,
    adminNotifications: List<AdminNotificationDto> = emptyList()
) {
    val activity = (androidx.compose.ui.platform.LocalContext.current as? android.app.Activity)
    BackHandler(onBack = {
        activity?.finish()
    })

    Scaffold(
        topBar = {
            AdminDashboardHeader(
                isOnline = isOnline,
                onLogoutClick = onLogoutClick,
                notifications = notifications,
                onNotificationClick = onNotificationClick
            )
        },
        bottomBar = {
            AdminBottomNavigation(
                currentScreen = "Home",
                onHomeClick = { /* Already here */ },
                onUsersClick = onUsersClick,
                onAnnounceClick = onAnnounceClick,
                onAnalyticsClick = onAnalyticsClick,
                onSettingsClick = onSettingsClick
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
                            colorResource(id = R.color.purple_light_bg).copy(alpha = 0.5f)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Admin Profile Card
            AdminProfileCard(name = adminName)

            Spacer(modifier = Modifier.height(24.dp))

            // Statistics Grid (2x2)
            AdminStatsGrid(
                stats = adminStats,
                attendanceRate = attendanceRate,
                onUsersClick = onUsersClick,
                onAnalyticsClick = onAnalyticsClick
            )

            Spacer(modifier = Modifier.height(24.dp))

            // School Performance Card
            SchoolPerformanceCard(
                stats = adminStats,
                onAnalyticsClick = onAnalyticsClick
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Recent Activity Card (Now System Notifications)
            AdminSystemNotifications(notifications = adminNotifications)

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun AdminDashboardHeader(
    isOnline: Boolean = true,
    onLogoutClick: () -> Unit = {},
    notifications: List<NotificationData> = emptyList(),
    onNotificationClick: () -> Unit = {}
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Admin Dashboard",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f)
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Online Status Pill
                OnlineStatusPill(isOnline = isOnline)

                Spacer(modifier = Modifier.width(16.dp))

                // Notification Bell
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), CircleShape)
                        .clickable { onNotificationClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_notification),
                        contentDescription = "Notifications",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(20.dp)
                    )
                    
                    val unreadCount = notifications.count { !it.isRead } // Admin sees all notifications or system-wide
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
                                textAlign = TextAlign.Center,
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
}

@Composable
fun AdminProfileCard(name: String = "Admin") {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(32.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            colorResource(id = R.color.blue_primary),
                            Color(0xFF1565C0) // Slightly darker blue
                        )
                    )
                )
                .padding(24.dp)
        ) {
            // Background Decorative Circles for "Premium" look
            Canvas(modifier = Modifier.matchParentSize()) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.05f),
                    radius = size.width / 1.5f,
                    center = Offset(size.width, 0f)
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.03f),
                    radius = size.width / 2.5f,
                    center = Offset(0f, size.height)
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Avatar with premium glow
                Box(contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .background(Color.White.copy(alpha = 0.2f), CircleShape)
                            .padding(4.dp)
                    ) {
                        Surface(
                            modifier = Modifier.fillMaxSize(),
                            shape = CircleShape,
                            color = Color.White
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    name.split(" ").filter { it.isNotEmpty() }.take(2).map { it.take(1) }.joinToString("").uppercase(),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Black,
                                    color = colorResource(id = R.color.blue_primary)
                                )
                            }
                        }
                    }
                    // Status Badge
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .align(Alignment.BottomEnd)
                            .background(Color.White, CircleShape)
                            .padding(2.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(colorResource(id = R.color.online_green_text), CircleShape)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(20.dp))

                Column {
                    Text(
                        name,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        letterSpacing = (-0.5).sp
                    )
                    Text(
                        "School Administrator",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = Color.White.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "ID: ADM-2026-001",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AdminStatsGrid(
    stats: AdminStats,
    attendanceRate: Int = 0,
    onUsersClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {}
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AdminStatCard(
                modifier = Modifier.weight(1f),
                title = "Total Students",
                value = stats.studentCount.toString(),
                trend = if (stats.studentCount > 0) "+${(stats.studentCount * 0.05).toInt()}" else "0",
                isPositive = true,
                iconRes = R.drawable.ic_users_group,
                iconColor = colorResource(id = R.color.blue_primary),
                onClick = onUsersClick
            )
            AdminStatCard(
                modifier = Modifier.weight(1f),
                title = "Teachers",
                value = stats.teacherCount.toString(),
                trend = "Stable",
                isPositive = true,
                iconRes = R.drawable.ic_teacher_role,
                iconColor = colorResource(id = R.color.purple_accent),
                onClick = onUsersClick
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AdminStatCard(
                modifier = Modifier.weight(1f),
                title = "Attendance",
                value = "$attendanceRate%",
                trend = if (attendanceRate > 80) "Good" else "Low",
                isPositive = attendanceRate > 80,
                iconRes = R.drawable.ic_assignment,
                iconColor = colorResource(id = R.color.green_primary),
                onClick = {} 
            )
            AdminStatCard(
                modifier = Modifier.weight(1f),
                title = "Avg Accuracy",
                value = "${stats.avgAccuracy}%",
                trend = if (stats.avgAccuracy > 70) "+3%" else "0%",
                isPositive = true,
                iconRes = R.drawable.ic_growth,
                iconColor = Color(0xFFE65100),
                onClick = onAnalyticsClick
            )
        }
    }
}

@Composable
fun AdminStatCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    trend: String,
    isPositive: Boolean,
    iconRes: Int,
    iconColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(110.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(32.dp),
                    shape = RoundedCornerShape(10.dp),
                    color = iconColor.copy(alpha = 0.1f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            painter = painterResource(id = iconRes),
                            contentDescription = null,
                            tint = iconColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                
                Surface(
                    color = if (isPositive) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        trend,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isPositive) Color(0xFF2E7D32) else Color(0xFFC62828)
                    )
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Text(
                value,
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-1).sp
            )
            Text(
                title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                letterSpacing = 0.5.sp
            )
        }
    }
}

@Composable
fun SchoolPerformanceCard(stats: AdminStats, onAnalyticsClick: () -> Unit = {}) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onAnalyticsClick() },
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(colorResource(id = R.color.online_green_bg), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_reports),
                            contentDescription = null,
                            tint = colorResource(id = R.color.online_green_text),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "School Performance",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onSurface,
                        letterSpacing = (-0.5).sp
                    )
                }
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_drop_down),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                )
            }
            
            Spacer(modifier = Modifier.height(28.dp))
            
            PerformanceMetricRow("Overall Progress", stats.schoolProgress, "${(stats.schoolProgress * 100).toInt()}%", colorResource(id = R.color.green_primary))
            Spacer(modifier = Modifier.height(20.dp))
            PerformanceMetricRow("Quiz Completion Rate", stats.quizCompletionRate, "${(stats.quizCompletionRate * 100).toInt()}%", colorResource(id = R.color.blue_primary))
            Spacer(modifier = Modifier.height(20.dp))
            PerformanceMetricRow("Daily Active Users", stats.dailyActiveUsers, "${(stats.dailyActiveUsers * 100).toInt()}%", colorResource(id = R.color.purple_accent))
        }
    }
}

@Composable
fun PerformanceMetricRow(label: String, progress: Float, progressText: String, color: Color) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Text(
                text = progressText,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = color,
            trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
        )
    }
}

@Composable
fun AdminSystemNotifications(notifications: List<AdminNotificationDto>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "System Notifications",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurface,
                    letterSpacing = (-0.5).sp
                )
                Text(
                    "Clear",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = colorResource(id = R.color.blue_primary),
                    modifier = Modifier.clickable { }
                )
            }
            Spacer(modifier = Modifier.height(20.dp))

            if (notifications.isEmpty()) {
                Text(
                    "No new notifications",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            notifications.forEachIndexed { index, item ->
                AdminNotificationItem(item)
                if (index < notifications.size - 1) {
                    androidx.compose.material3.HorizontalDivider(
                        modifier = Modifier.padding(vertical = 16.dp),
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)
                    )
                }
            }
        }
    }
}

@Composable
fun AdminNotificationItem(item: AdminNotificationDto) {
    val iconColor = when(item.type) {
        "System" -> colorResource(id = R.color.blue_primary)
        "Bulletin" -> colorResource(id = R.color.purple_accent)
        "Alert" -> Color.Red
        else -> colorResource(id = R.color.green_primary)
    }
    
    val iconRes = when(item.type) {
        "System" -> R.drawable.ic_settings
        "Bulletin" -> R.drawable.ic_announcement
        "Alert" -> R.drawable.ic_lock
        else -> R.drawable.ic_notification
    }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.size(44.dp),
            shape = RoundedCornerShape(12.dp),
            color = iconColor.copy(alpha = 0.1f)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                item.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                item.message,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Text(
            item.time,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun AdminRecentActivity(activities: List<ActivityItem>) {
    // Keep internal legacy or remove if unused. Let's keep for backward compatibility just in case.
}

@Composable
fun ActivityRow(item: ActivityItem) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.size(44.dp),
            shape = RoundedCornerShape(12.dp),
            color = item.color.copy(alpha = 0.1f)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(id = item.icon),
                    contentDescription = null,
                    tint = item.color,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                item.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                item.desc,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Text(
            item.time,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
        )
    }
}

@Composable
fun AdminBottomNavigation(
    currentScreen: String,
    onHomeClick: () -> Unit,
    onUsersClick: () -> Unit,
    onAnnounceClick: () -> Unit,
    onAnalyticsClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = currentScreen == "Home",
            onClick = onHomeClick,
            icon = { Icon(painterResource(id = R.drawable.ic_dashboard), contentDescription = null) },
            label = { Text("Home", fontSize = 10.sp) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            selected = currentScreen == "Users",
            onClick = onUsersClick,
            icon = { Icon(painterResource(id = R.drawable.ic_users_group), contentDescription = null) },
            label = { Text("Users", fontSize = 10.sp) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            selected = currentScreen == "Announcements",
            onClick = onAnnounceClick,
            icon = { Icon(painterResource(id = R.drawable.ic_announcement), contentDescription = null) },
            label = { Text("Announce", fontSize = 10.sp) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            selected = currentScreen == "Analytics",
            onClick = onAnalyticsClick,
            icon = { Icon(painterResource(id = R.drawable.ic_reports), contentDescription = null) },
            label = { Text("Analytics", fontSize = 10.sp) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            selected = currentScreen == "Settings",
            onClick = onSettingsClick,
            icon = { Icon(painterResource(id = R.drawable.ic_settings), contentDescription = null) },
            label = { Text("Settings", fontSize = 10.sp) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                indicatorColor = Color.Transparent
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AdminDashboardPreview() {
    RuralQuestTheme {
        AdminDashboardScreen()
    }
}
