package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.activity.compose.BackHandler
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.api.GradeAnalyticsData
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.api.StudentDto
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.ui.theme.RuralQuestTheme

@Composable
fun ClassAnalyticsScreen(
    onBackClick: () -> Unit = {},
    selectedGrade: String = "8",
    onHomeClick: () -> Unit = {},
    onStudentsClick: () -> Unit = {},
    onContentClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    val coroutineScope = rememberCoroutineScope()
    var realStudents by remember { mutableStateOf<List<StudentDto>>(emptyList()) }
    var analyticData by remember { mutableStateOf<GradeAnalyticsData?>(null) }
    var attendanceHistory by remember { mutableStateOf<List<com.example.ruralquest.api.AttendanceHistoryDto>>(emptyList()) }
    var isLoadingStudents by remember { mutableStateOf(true) }
    var isLoadingAnalytics by remember { mutableStateOf(true) }
    var isLoadingAttendance by remember { mutableStateOf(true) }

    LaunchedEffect(selectedGrade) {
        isLoadingStudents = true
        isLoadingAnalytics = true
        
        // Fetch Students
        try {
            val response = RetrofitClient.instance.getStudentsByGrade(selectedGrade)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.status == "success") {
                    realStudents = body.data
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("ClassAnalyticsScreen", "Error fetching students", e)
        } finally {
            isLoadingStudents = false
        }

        // Fetch Grade Analytics
        try {
            val response = RetrofitClient.instance.getGradeAnalytics(selectedGrade)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.status == "success") {
                    analyticData = body.data
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("ClassAnalyticsScreen", "Error fetching analytics", e)
        } finally {
            isLoadingAnalytics = false
        }

        // Fetch Attendance History
        try {
            isLoadingAttendance = true
            val response = RetrofitClient.instance.getAttendanceHistory(selectedGrade)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.status == "success") {
                    attendanceHistory = body.data
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("ClassAnalyticsScreen", "Error fetching attendance", e)
        } finally {
            isLoadingAttendance = false
        }
    }

    Scaffold(
        topBar = {
            AnalyticsHeader(selectedGrade, onBackClick)
        },
        bottomBar = {
            TeacherBottomNavigation(
                currentScreen = "Analytics",
                onHomeClick = onHomeClick,
                onStudentsClick = onStudentsClick,
                onAnalyticsClick = { },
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
                            Color(0xFFF3E5F5).copy(alpha = 0.5f) // Light Purple
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            // 2x2 Stats Grid
            val studentCount = analyticData?.studentCount ?: realStudents.size
            val avgAccuracy = analyticData?.averageAccuracy ?: 0
            val lessonsCompleted = analyticData?.lessonsCompleted ?: 0
            val totalStudyTimeMinutes = analyticData?.totalStudyTime ?: 0
            val avgStudyTimeH = if (studentCount > 0) String.format("%.1f", (totalStudyTimeMinutes.toFloat() / 60f)) else "0"

            Row(modifier = Modifier.fillMaxWidth()) {
                AnalyticsStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_profile,
                    iconTint = colorResource(id = R.color.blue_primary),
                    value = if (isLoadingStudents) "..." else studentCount.toString(),
                    label = "Total Students",
                    onClick = null
                )
                Spacer(modifier = Modifier.width(16.dp))
                AnalyticsStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_target,
                    iconTint = colorResource(id = R.color.green_primary),
                    value = if (isLoadingAnalytics) "..." else "$avgAccuracy%",
                    label = "Avg. Accuracy",
                    onClick = null
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                AnalyticsStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_book_icon,
                    iconTint = colorResource(id = R.color.purple_accent),
                    value = if (isLoadingAnalytics) "..." else lessonsCompleted.toString(),
                    label = "Lessons Completed"
                )
                Spacer(modifier = Modifier.width(16.dp))
                AnalyticsStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_clock,
                    iconTint = colorResource(id = R.color.orange_accent),
                    value = if (isLoadingAnalytics) "..." else "${avgStudyTimeH}h",
                    label = "Avg. Study Time"
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Subject Performance Card
            SubjectPerformanceCard(selectedGrade, studentCount, isLoadingStudents, analyticData)

            Spacer(modifier = Modifier.height(32.dp))

            // Weekly Engagement Card
            WeeklyEngagementCard(
                studentCount = studentCount, 
                isLoading = isLoadingAttendance,
                history = attendanceHistory
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Performance Distribution Card
            PerformanceDistributionCard(selectedGrade, realStudents, isLoadingStudents, analyticData)

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun AnalyticsHeader(selectedGrade: String, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 20.dp),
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
                tint = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Grade $selectedGrade Analytics",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onBackground,
                letterSpacing = (-1).sp
            )
        }

        Box(
            modifier = Modifier
                .background(
                    color = colorResource(id = R.color.online_green_bg).copy(alpha = 0.8f),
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
                    fontWeight = FontWeight.Bold,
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
    iconTint: Color,
    value: String,
    label: String,
    trend: String? = null,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = modifier
            .height(140.dp)
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                modifier = Modifier.size(44.dp),
                shape = RoundedCornerShape(12.dp),
                color = iconTint.copy(alpha = 0.12f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = value,
                fontSize = 26.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-0.5).sp
            )
            Text(
                text = label,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                lineHeight = 14.sp
            )
            if (trend != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_growth),
                        contentDescription = null,
                        tint = colorResource(id = R.color.green_primary),
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = trend,
                        fontSize = 10.sp,
                        color = colorResource(id = R.color.green_primary),
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
    }
}

@Composable
fun SubjectPerformanceCard(
    selectedGrade: String,
    studentCount: Int = 0,
    isLoading: Boolean = false,
    analyticData: GradeAnalyticsData? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Text(
                text = "Subject Performance",
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-0.5).sp
            )
            Spacer(modifier = Modifier.height(28.dp))

            if (isLoading) {
                Text("Loading...", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f), fontSize = 14.sp)
            } else if (studentCount == 0) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_book_icon),
                        contentDescription = null,
                        modifier = Modifier.size(36.dp),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No student data available",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f)
                    )
                }
            } else {
                val n = studentCount
                val subjects = analyticData?.subjectPerformance?.toList()?.sortedByDescending { it.second } ?: emptyList()

                subjects.forEachIndexed { index, (name, progress) ->
                    val adjustedProgress = (progress / 100f).coerceIn(0f, 1f)
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                            Text(
                                text = "${(adjustedProgress * 100).toInt()}%",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Black,
                                color = if (index == 0) colorResource(id = R.color.orange_accent) else colorResource(id = R.color.green_primary)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = adjustedProgress,
                            modifier = Modifier.fillMaxWidth().height(10.dp),
                            color = if (index == 0) colorResource(id = R.color.orange_accent) else colorResource(id = R.color.green_primary),
                            trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                        )
                    }
                    if (index < subjects.size - 1) Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
fun WeeklyEngagementCard(
    studentCount: Int = 0, 
    isLoading: Boolean = false,
    history: List<com.example.ruralquest.api.AttendanceHistoryDto> = emptyList()
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Text(
                text = "Weekly Engagement",
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-0.5).sp
            )
            Spacer(modifier = Modifier.height(28.dp))

            if (isLoading) {
                Box(modifier = Modifier.fillMaxWidth().height(140.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(modifier = Modifier.size(32.dp), strokeWidth = 3.dp)
                }
            } else if (studentCount == 0 && history.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_clock),
                        contentDescription = null,
                        modifier = Modifier.size(36.dp),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No engagement data yet",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f)
                    )
                }
            } else {
                // Map history to Mon-Fri
                val daysOfWeek = listOf("Monday" to "Mon", "Tuesday" to "Tue", "Wednesday" to "Wed", "Thursday" to "Thu", "Friday" to "Fri")
                val chartData = daysOfWeek.map { (fullName, shortName) ->
                    val entry = history.find { it.dayName == fullName }
                    val presentCount = entry?.present ?: 0
                    shortName to presentCount
                }

                Row(
                    modifier = Modifier.fillMaxWidth().height(160.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    chartData.forEach { (day, value) ->
                        // Calculate height: scale relative to studentCount (max 100dp)
                        val maxStudents = studentCount.coerceAtLeast(1)
                        val barHeight = ((value.toFloat() / maxStudents.toFloat()) * 100).coerceAtLeast(4f).toInt().dp
                        
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = value.toString(),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(barHeight)
                                    .background(
                                        color = colorResource(id = R.color.blue_primary).copy(alpha = 0.9f),
                                        shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 2.dp, bottomEnd = 2.dp)
                                    )
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = day, 
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), 
                                fontSize = 11.sp, 
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PerformanceDistributionCard(selectedGrade: String, realStudents: List<StudentDto>, isLoading: Boolean, analyticData: GradeAnalyticsData?) {
    val highCountVal = analyticData?.performanceDistribution?.get("High") ?: 0
    val medCountVal = analyticData?.performanceDistribution?.get("Medium") ?: 0
    val lowCountVal = analyticData?.performanceDistribution?.get("Low") ?: 0

    val highCount = highCountVal.toFloat()
    val medCount = medCountVal.toFloat()
    val lowCount = lowCountVal.toFloat()
    val total = if (highCount + medCount + lowCount == 0f) 1f else (highCount + medCount + lowCount)

    val highPercent = highCount / total
    val medPercent = medCount / total
    val lowPercent = lowCount / total

    val highColor = Color(0xFF00C853)   // Green
    val mediumColor = Color(0xFFFF9800) // Orange
    val lowColor = Color(0xFFFF1744)    // Red

    val highSweep = 360f * highPercent
    val mediumSweep = 360f * medPercent
    val lowSweep   = 360f * lowPercent

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(32.dp)) {
            Text(
                text = "Performance Distribution",
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = (-0.5).sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Colored Donut Chart using Canvas
                Box(
                    modifier = Modifier.size(120.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.size(120.dp)) {
                        val strokeWidth = 28f
                        val inset = strokeWidth / 2f
                        val arcRect = androidx.compose.ui.geometry.Rect(
                            left = inset,
                            top = inset,
                            right = this.size.width - inset,
                            bottom = this.size.height - inset
                        )
                        // Gap between arcs (in degrees)
                        val gap = 4f

                        // High Performers - Green (starts at top, -90°)
                        drawArc(
                            color = highColor,
                            startAngle = -90f,
                            sweepAngle = highSweep - gap,
                            useCenter = false,
                            topLeft = arcRect.topLeft,
                            size = arcRect.size,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                        // Medium Performers - Orange
                        drawArc(
                            color = mediumColor,
                            startAngle = -90f + highSweep,
                            sweepAngle = mediumSweep - gap,
                            useCenter = false,
                            topLeft = arcRect.topLeft,
                            size = arcRect.size,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                        // Need Attention - Red
                        drawArc(
                            color = lowColor,
                            startAngle = -90f + highSweep + mediumSweep,
                            sweepAngle = lowSweep - gap,
                            useCenter = false,
                            topLeft = arcRect.topLeft,
                            size = arcRect.size,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }
                    // Center label
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (isLoading) {
                           CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.primary, strokeWidth = 2.dp)
                        } else {
                            Text(
                                 text = if (highCount + medCount + lowCount == 0f) "0" else (highCount + medCount + lowCount).toInt().toString(),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = "Total",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(32.dp))

                Column(modifier = Modifier.weight(1f)) {
                    DistributionItem(color = highColor,   label = "High Performers",   count = highCountVal.toString(), percent = "(${(highPercent * 100).toInt()}%)")
                    Spacer(modifier = Modifier.height(16.dp))
                    DistributionItem(color = mediumColor, label = "Medium Performers", count = medCountVal.toString(), percent = "(${(medPercent * 100).toInt()}%)")
                    Spacer(modifier = Modifier.height(16.dp))
                    DistributionItem(color = lowColor,    label = "Need Attention",    count = lowCountVal.toString(),  percent = "(${(lowPercent * 100).toInt()}%)")
                }
            }
        }
    }
}

@Composable
fun DistributionItem(color: Color, label: String, count: String, percent: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Box(modifier = Modifier.size(10.dp).background(color, CircleShape))
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = label,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = count,
                fontSize = 15.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = percent,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClassAnalyticsPreview() {
    RuralQuestTheme {
        ClassAnalyticsScreen()
    }
}
