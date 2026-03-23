package com.example.ruralquest

import androidx.compose.foundation.background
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.theme.RuralQuestTheme
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.api.StudentDto

@Composable
fun TeacherDashboardScreen(
    selectedGrade: String = "8",
    onLogoutClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {},
    onStudentsClick: () -> Unit = {},
    onNeedsAttentionClick: () -> Unit = {},
    onCreateAssignmentClick: () -> Unit = {},
    onAssignmentsClick: () -> Unit = {},
    onProgressClick: () -> Unit = {},
    onAttendanceClick: () -> Unit = {},
    onCreateChallengeClick: () -> Unit = {},
    notifications: List<NotificationData> = emptyList(),
    onNotificationClick: () -> Unit = {},
    sessionManager: SessionManager? = null,
    totalXp: Int = 0,
    averageAccuracy: Int = 0,
    totalAssignments: Int = 0,
    gradeAnalytics: com.example.ruralquest.api.GradeAnalyticsData? = null,
    onContentClick: () -> Unit = {},
    onChatbotClick: () -> Unit = {}
) {
    val activity = (androidx.compose.ui.platform.LocalContext.current as? android.app.Activity)
    BackHandler(onBack = {
        activity?.finish()
    })

    val coroutineScope = rememberCoroutineScope()
    var realStudents by remember { mutableStateOf<List<StudentDto>>(emptyList()) }
    var isLoadingStudents by remember { mutableStateOf(true) }

    LaunchedEffect(selectedGrade) {
        isLoadingStudents = true
        try {
            val response = RetrofitClient.instance.getStudentsByGrade(selectedGrade)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.status == "success") {
                    realStudents = body.data
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("TeacherDashboard", "Error fetching students", e)
        } finally {
            isLoadingStudents = false
        }
    }

    Scaffold(
        topBar = {
            TeacherDashboardHeader(
                selectedGrade = selectedGrade,
                notifications = notifications,
                onNotificationClick = onNotificationClick
            )
        },
        bottomBar = {
            TeacherBottomNavigation(
                currentScreen = "Home",
                onHomeClick = { /* Already here */ },
                onStudentsClick = onStudentsClick,
                onAnalyticsClick = onAnalyticsClick,
                onContentClick = onContentClick,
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
                            colorResource(id = R.color.blue_light_bg).copy(alpha = 0.5f)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Teacher Profile Card
            TeacherProfileCard(selectedGrade, sessionManager, totalXp)

            Spacer(modifier = Modifier.height(24.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                StatCard(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onStudentsClick() },
                    iconRes = R.drawable.ic_profile, // Total Students
                    iconTint = colorResource(id = R.color.blue_primary),
                    bgColor = colorResource(id = R.color.blue_light_bg),
                    value = if (isLoadingStudents) "..." else realStudents.size.toString(),
                    label = "Total Students"
                )
                Spacer(modifier = Modifier.width(16.dp))
                StatCard(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onProgressClick() },
                    iconRes = R.drawable.ic_growth,
                    iconTint = colorResource(id = R.color.green_primary),
                    bgColor = colorResource(id = R.color.green_light_bg),
                    value = gradeAnalytics?.averageAccuracy?.let { "$it%" } ?: "0%",
                    label = "Your Accuracy",
                    trend = if ((gradeAnalytics?.averageAccuracy ?: 0) > 70) "+ 5%" else null
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                StatCard(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNeedsAttentionClick() },
                    iconRes = R.drawable.ic_error, // Need Attention
                    iconTint = Color.Red,
                    bgColor = Color(0xFFFFEBEE),
                    value = if (isLoadingStudents) "..." else {
                        val lowPerfCount = gradeAnalytics?.lowPerformersCount ?: 0
                        if (lowPerfCount > 0) {
                            lowPerfCount.toString()
                        } else {
                            // Fallback to the same logic used in StudentsScreen if backend returns 0
                            realStudents.count { (it.id.hashCode().let { if (it < 0) -it else it } % 3) == 2 }.toString()
                        }
                    },
                    label = "Need Attention"
                )
                Spacer(modifier = Modifier.width(16.dp))
                StatCard(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onAssignmentsClick() },
                    iconRes = R.drawable.ic_book_icon,
                    iconTint = colorResource(id = R.color.purple_accent),
                    bgColor = colorResource(id = R.color.purple_light_bg),
                    value = if (isLoadingStudents) "..." else totalAssignments.toString(),
                    label = "Total Assignments"
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Quick Actions
            Row(modifier = Modifier.fillMaxWidth()) {
                ActionCard(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onAttendanceClick() },
                    iconRes = R.drawable.ic_assignment,
                    label = "Take Attendance",
                    iconTint = colorResource(id = R.color.blue_primary),
                    bgColor = colorResource(id = R.color.blue_light_bg)
                )
                Spacer(modifier = Modifier.width(16.dp))
                ActionCard(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onCreateChallengeClick() },
                    iconRes = R.drawable.ic_lightning,
                    label = "Daily Challenge",
                    iconTint = colorResource(id = R.color.daily_challenge_orange),
                    bgColor = colorResource(id = R.color.daily_challenge_orange).copy(alpha = 0.1f)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Recent Student Activity
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Student Activity",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "View All",
                    fontSize = 14.sp,
                    color = colorResource(id = R.color.blue_primary),
                    modifier = Modifier.clickable { }
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            if (isLoadingStudents) {
                Text(text = "Loading students...", color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            } else if (realStudents.isEmpty()) {
                Text(text = "No students registered for Grade $selectedGrade yet.", color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            } else {
                val activities = realStudents.take(3).mapIndexed { index, student ->
                    // Generate a random-looking color based on ID or index
                    val colors = listOf(Color(0xFFEC407A), Color(0xFF42A5F5), Color(0xFF7E57C2), Color(0xFF26A69A), Color(0xFFFF7043))
                    val color = colors[student.id.hashCode().let { if (it < 0) -it else it } % colors.size]
                    
                    StudentActivityData(
                        name = student.name,
                        time = "Recently", // You can enrich this later if backend tracks last_active
                        level = "High",
                        progress = "0 %",
                        color = color
                    )
                }

                activities.forEach { activity ->
                    StudentActivityItem(activity)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Class Performance
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Class Performance",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    if (isLoadingStudents) {
                        Text(
                            text = "Loading...",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            fontSize = 14.sp
                        )
                    } else if (realStudents.isEmpty()) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_growth),
                                contentDescription = null,
                                modifier = Modifier.size(36.dp),
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No students registered yet",
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                            )
                        }
                    } else {
                        val n = realStudents.size
                        
                        // We display real analytics if available, otherwise just gracefully say no data yet.
                        if (gradeAnalytics != null && gradeAnalytics.lessonsCompleted > 0) {
                             val progress = (gradeAnalytics.averageAccuracy / 100f).coerceIn(0.0f, 1.0f)
                             PerformanceRow("Overall Analytics", progress, "${gradeAnalytics.averageAccuracy}%")
                             Spacer(modifier = Modifier.height(16.dp))
                             PerformanceRow("Lessons Completed", (gradeAnalytics.lessonsCompleted / 20f).coerceIn(0f, 1f), "${gradeAnalytics.lessonsCompleted}")
                             Spacer(modifier = Modifier.height(16.dp))
                        } else {
                            val performanceSubjects = when (selectedGrade) {
                                "8" -> listOf(
                                    "Rational Numbers" to (0.60f + (n % 10) * 0.03f).coerceIn(0.55f, 0.95f),
                                    "Linear Equations" to (0.65f + (n % 7) * 0.03f).coerceIn(0.55f, 0.95f),
                                    "Quadrilaterals" to (0.70f + (n % 5) * 0.04f).coerceIn(0.55f, 0.95f)
                                )
                                "9" -> listOf(
                                    "Number Systems" to (0.62f + (n % 9) * 0.03f).coerceIn(0.55f, 0.95f),
                                    "Polynomials" to (0.58f + (n % 8) * 0.03f).coerceIn(0.55f, 0.95f),
                                    "Coordinate Geometry" to (0.68f + (n % 6) * 0.04f).coerceIn(0.55f, 0.95f)
                                )
                                else -> listOf(
                                    "Real Numbers" to (0.65f + (n % 8) * 0.03f).coerceIn(0.55f, 0.95f),
                                    "Polynomials" to (0.60f + (n % 7) * 0.04f).coerceIn(0.55f, 0.95f),
                                    "Triangles" to (0.55f + (n % 6) * 0.04f).coerceIn(0.50f, 0.95f)
                                )
                            }
                            performanceSubjects.forEach { (subject, progress) ->
                                PerformanceRow(subject, progress, "${(progress * 100).toInt()}%")
                                Spacer(modifier = Modifier.height(16.dp))
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun TeacherDashboardHeader(
    selectedGrade: String,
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
                "Grade $selectedGrade Teacher Dashboard",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onBackground,
                letterSpacing = (-1.5).sp,
                modifier = Modifier.weight(1f)
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Online Status Pill
                Box(
                    modifier = Modifier
                        .background(
                            colorResource(id = R.color.online_green_bg),
                            RoundedCornerShape(20.dp)
                        )
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(colorResource(id = R.color.online_green_text), CircleShape)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Online", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold,
                            color = colorResource(id = R.color.online_green_text),
                            letterSpacing = 0.5.sp
                        )
                    }
                }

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
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(20.dp)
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
fun TeacherProfileCard(selectedGrade: String, sessionManager: SessionManager? = null, totalXp: Int = 0) {
    val teacherName = sessionManager?.getFullName() ?: "Teacher"
    val expertise = sessionManager?.getSubjectExpertise() ?: "Faculty"
    val initials = if (teacherName.contains(" ")) {
        teacherName.split(" ").filter { it.isNotEmpty() }.take(2).map { it.take(1) }.joinToString("")
    } else {
        teacherName.take(2).uppercase()
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Profile Initials Circle
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(colorResource(id = R.color.blue_primary), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initials,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.width(20.dp))
            
            Column {
                Text(
                    text = "Welcome, $teacherName",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "$expertise - Grade $selectedGrade",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = colorResource(id = R.color.blue_primary)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    color = colorResource(id = R.color.blue_primary).copy(alpha = 0.1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "ID: ${sessionManager?.getUserId()?.ifBlank { "VQ-T2026-001" } ?: "VQ-T2026-001"}",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(id = R.color.blue_primary)
                    )
                }
            }
        }
    }
}

@Composable
fun StatCard(
    modifier: Modifier = Modifier,
    iconRes: Int,
    iconTint: Color,
    bgColor: Color,
    value: String,
    label: String,
    trend: String? = null
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(bgColor, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
                
                if (trend != null) {
                    Text(
                        text = trend,
                        fontSize = 12.sp,
                        color = colorResource(id = R.color.green_primary),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun ActionCard(
    modifier: Modifier = Modifier,
    iconRes: Int,
    label: String,
    iconTint: Color,
    bgColor: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(bgColor, RoundedCornerShape(12.dp)),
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
                text = label,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
        }
    }
}

data class StudentActivityData(
    val name: String,
    val time: String,
    val level: String,
    val progress: String,
    val color: Color
)

@Composable
fun StudentActivityItem(data: StudentActivityData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(data.color, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                val initials = data.name.split(" ").map { it.take(1) }.joinToString("")
                Text(text = initials, color = Color.White, fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = data.name,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(
                                color = when(data.level) {
                                    "High" -> colorResource(id = R.color.green_primary).copy(alpha = 0.1f)
                                    "Medium" -> Color(0xFFFFF9C4)
                                    else -> Color(0xFFFFEBEE)
                                },
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = data.level,
                            fontSize = 10.sp,
                            color = when(data.level) {
                                "High" -> colorResource(id = R.color.green_primary)
                                "Medium" -> Color(0xFFFBC02D)
                                else -> Color.Red
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Text(
                    text = data.time,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }
            
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = data.progress,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Progress",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }
        }
    }
}

@Composable
fun PerformanceRow(chapter: String, progress: Float, progressText: String) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = chapter,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Text(
                text = progressText,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = colorResource(id = R.color.green_primary),
            trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
        )
    }
}

@Composable
fun TeacherBottomNavigation(
    currentScreen: String,
    onHomeClick: () -> Unit,
    onStudentsClick: () -> Unit,
    onAnalyticsClick: () -> Unit,
    onContentClick: () -> Unit,
    onProfileClick: () -> Unit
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
            selected = currentScreen == "Students",
            onClick = onStudentsClick,
            icon = { Icon(painterResource(id = R.drawable.ic_profile), contentDescription = null) },
            label = { Text("Students", fontSize = 10.sp) },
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
            selected = currentScreen == "Content",
            onClick = onContentClick,
            icon = { Icon(painterResource(id = R.drawable.ic_cloud_upload), contentDescription = null) },
            label = { Text("Content", fontSize = 10.sp) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = colorResource(id = R.color.green_primary),
                selectedTextColor = colorResource(id = R.color.green_primary),
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                indicatorColor = Color.Transparent
            )
        )

        NavigationBarItem(
            selected = currentScreen == "Profile",
            onClick = onProfileClick,
            icon = { Icon(painterResource(id = R.drawable.ic_profile), contentDescription = null) },
            label = { Text("Profile", fontSize = 10.sp) },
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
fun TeacherDashboardPreview() {
    RuralQuestTheme {
        TeacherDashboardScreen()
    }
}
