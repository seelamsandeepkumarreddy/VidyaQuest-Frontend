package com.example.ruralquest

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
import androidx.compose.runtime.*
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
import com.example.ruralquest.ui.theme.RuralQuestTheme
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.api.AttendanceRequest
import kotlinx.coroutines.launch
import java.util.Date
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun AttendanceScreen(
    selectedGrade: String = "8",
    teacherId: String = "",
    isNotificationsEnabled: Boolean = true,
    onBackClick: () -> Unit = {},
    onAttendanceSubmitted: (String, String, List<Pair<String, String>>) -> Unit = { _, _, _ -> }
) {
    BackHandler(onBack = onBackClick)
    val context = androidx.compose.ui.platform.LocalContext.current
    
    val coroutineScope = rememberCoroutineScope()
    var isLoadingStudents by remember { mutableStateOf(true) }
    var isSubmitting by remember { mutableStateOf(false) }
    val students = remember { mutableStateListOf<StudentAttendance>() }
    
    val attendanceHistory = remember { mutableStateListOf<AttendanceHistoryItem>() }
    var isHistoryLoading by remember { mutableStateOf(true) }

    LaunchedEffect(selectedGrade) {
        isLoadingStudents = true
        isHistoryLoading = true
        // Fetch Students
        try {
            val response = RetrofitClient.instance.getStudentsByGrade(selectedGrade)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.status == "success") {
                    val mappedStudents = body.data.mapIndexed { index, student ->
                        val colors = listOf(Color(0xFFEC407A), Color(0xFF42A5F5), Color(0xFF7E57C2), Color(0xFF26A69A), Color(0xFFFF7043))
                        val color = colors[student.id.hashCode().let { if (it < 0) -it else it } % colors.size]
                        val rollSuffix = if (index + 1 < 10) "0${index + 1}" else "${index + 1}"
                        val names = student.name.split(" ")
                        val initials = if (names.size >= 2) "${names[0][0].uppercase()}${names[1][0].uppercase()}" else "${names[0][0].uppercase()}"
                        
                        StudentAttendance(
                            id = student.id,
                            name = student.name,
                            rollNo = "Roll No. $rollSuffix",
                            initials = initials,
                            avatarColor = color
                        )
                    }
                    students.clear()
                    students.addAll(mappedStudents)
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("AttendanceScreen", "Error Fetching Students", e)
        } finally {
            isLoadingStudents = false
        }
        
        // Fetch History
        try {
            val hResponse = RetrofitClient.instance.getAttendanceHistory(selectedGrade)
            if (hResponse.isSuccessful) {
                val body = hResponse.body()
                if (body != null && body.status == "success") {
                    attendanceHistory.clear()
                    body.data.forEach { row ->
                        attendanceHistory.add(AttendanceHistoryItem(
                            date = row.dateStr,
                            total = row.total,
                            present = row.present
                        ))
                    }
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("AttendanceScreen", "Error Fetching History", e)
        } finally {
            isHistoryLoading = false
        }
    }

    val presentCount = students.count { it.status == AttendanceStatus.PRESENT }
    val absentCount  = students.count { it.status == AttendanceStatus.ABSENT }

    Scaffold(
        topBar = { AttendanceHeader(selectedGrade, onBackClick) },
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
                            colorResource(id = R.color.blue_light_bg).copy(alpha = 0.3f)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {

            // ── Today's Date Card ─────────────────────────────────────────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(colorResource(id = R.color.blue_light_bg), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_assignment),
                            contentDescription = null,
                            tint = colorResource(id = R.color.blue_primary),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            "Today's Date",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                        val today = remember {
                            val sdf = java.text.SimpleDateFormat("EEEE, d MMMM yyyy", java.util.Locale.getDefault())
                            sdf.format(java.util.Date())
                        }
                        Text(
                            today,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onSurface,
                            letterSpacing = (-0.5).sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ── Stats Row ─────────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                AttendanceStat("${students.size}", "Total", MaterialTheme.colorScheme.onBackground)
                VerticalDivider()
                AttendanceStat("$presentCount", "Present", colorResource(id = R.color.green_primary))
                VerticalDivider()
                AttendanceStat("$absentCount", "Absent", Color(0xFFFF4444))
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ── Mark All Present Button ───────────────────────────────────
            OutlinedButton(
                onClick = {
                    students.indices.forEach { i ->
                        students[i] = students[i].copy(status = AttendanceStatus.PRESENT)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.5.dp, colorResource(id = R.color.green_primary).copy(alpha = 0.3f)
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = colorResource(id = R.color.green_primary),
                    containerColor = colorResource(id = R.color.green_primary).copy(alpha = 0.05f)
                )
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_check_circle),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Mark All Present",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Student List ──────────────────────────────────────────────
            if (isLoadingStudents) {
                Text(text = "Loading students...", color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.fillMaxWidth().padding(top = 24.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            } else if (students.isEmpty()) {
                Text(text = "No students registered for Grade $selectedGrade yet.", color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.fillMaxWidth().padding(top = 24.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            } else {
                students.forEachIndexed { index, student ->
                    StudentAttendanceRow(
                        student = student,
                        onPresent = { students[index] = student.copy(status = AttendanceStatus.PRESENT) },
                        onAbsent  = { students[index] = student.copy(status = AttendanceStatus.ABSENT) }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Submit Button ─────────────────────────────────────────────
            Button(
                onClick = {
                    if (isSubmitting) return@Button
                    isSubmitting = true
                    val absentPairs = students.filter { it.status == AttendanceStatus.ABSENT }.map { it.name to it.id }
                    coroutineScope.launch {
                        try {
                            val response = RetrofitClient.instance.submitAttendance(
                                AttendanceRequest(
                                    teacher_id = teacherId,
                                    grade = selectedGrade,
                                    absent_students = absentPairs
                                )
                            )
                            if (response.isSuccessful) {
                                onAttendanceSubmitted("Attendance Marked", "Attendance for Grade $selectedGrade has been recorded.", absentPairs)
                                android.widget.Toast.makeText(context, "Attendance Saved Successfully", android.widget.Toast.LENGTH_SHORT).show()
                                onBackClick()
                            } else {
                                android.widget.Toast.makeText(context, "Failed to save attendance. Please try again.", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        } catch (e: Exception) {
                            android.util.Log.e("AttendanceScreen", "Error submitting attendance", e)
                            android.widget.Toast.makeText(context, "Network error. Please check connection.", android.widget.Toast.LENGTH_SHORT).show()
                        } finally {
                            isSubmitting = false
                        }
                    }
                },
                enabled = !isSubmitting,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.green_primary)
                )
            ) {
                if (isSubmitting) {
                    androidx.compose.material3.CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        "Submit Attendance",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

// ── Header ────────────────────────────────────────────────────────────────────
@Composable
fun AttendanceHeader(selectedGrade: String, onBackClick: () -> Unit) {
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
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                            CircleShape
                        )
                        .clickable { onBackClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_back),
                        contentDescription = "Back",
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    "Grade $selectedGrade Attendance",
                    fontSize = 24.sp, 
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onBackground,
                    letterSpacing = (-1.5).sp
                )
            }
            Box(
                modifier = Modifier
                    .background(
                        colorResource(id = R.color.online_green_bg),
                        RoundedCornerShape(20.dp)
                    )
                    .border(
                        1.dp, 
                        colorResource(id = R.color.online_green_text).copy(alpha = 0.1f), 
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
        }
    }
}

// ── Stat item ────────────────────────────────────────────────────────────────
@Composable
fun AttendanceStat(value: String, label: String, valueColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            value, 
            fontSize = 24.sp, 
            fontWeight = FontWeight.Black, 
            color = valueColor,
            letterSpacing = (-1).sp
        )
        Text(
            label, 
            fontSize = 12.sp, 
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
            letterSpacing = 0.5.sp
        )
    }
}

// ── Vertical divider ─────────────────────────────────────────────────────────
@Composable
fun VerticalDivider() {
    HorizontalDivider(
        modifier = Modifier
            .height(36.dp)
            .width(1.dp),
        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f)
    )
}

// ── Student row ───────────────────────────────────────────────────────────────
@Composable
fun StudentAttendanceRow(
    student: StudentAttendance,
    onPresent: () -> Unit,
    onAbsent: () -> Unit
) {
    val isPresent = student.status == AttendanceStatus.PRESENT
    val isAbsent  = student.status == AttendanceStatus.ABSENT

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                isPresent -> colorResource(id = R.color.green_primary).copy(alpha = 0.08f)
                isAbsent  -> Color(0xFFFF4444).copy(alpha = 0.08f)
                else      -> MaterialTheme.colorScheme.surface
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isPresent || isAbsent) 0.dp else 2.dp),
        border = if (isPresent || isAbsent) {
            androidx.compose.foundation.BorderStroke(
                1.dp, 
                if (isPresent) colorResource(id = R.color.green_primary).copy(alpha = 0.2f) 
                else Color(0xFFFF4444).copy(alpha = 0.2f)
            )
        } else null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar circle with inner gradient
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        androidx.compose.ui.graphics.Brush.radialGradient(
                            colors = listOf(student.avatarColor.copy(alpha = 0.9f), student.avatarColor)
                        ), 
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    student.initials,
                    fontSize = 16.sp, fontWeight = FontWeight.Black,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Name + roll
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    student.name,
                    fontSize = 16.sp, fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    letterSpacing = (-0.3).sp
                )
                Text(
                    student.rollNo,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }

            // Attendance Controls
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Present button
                IconButton(
                    onClick = { onPresent() },
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            if (isPresent) colorResource(id = R.color.green_primary) else Color.Transparent,
                            CircleShape
                        )
                        .border(
                            1.5.dp,
                            if (isPresent) colorResource(id = R.color.green_primary) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                            CircleShape
                        )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_check_circle),
                        contentDescription = "Present",
                        tint = if (isPresent) Color.White else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Absent button
                IconButton(
                    onClick = { onAbsent() },
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            if (isAbsent) Color(0xFFFF4444) else Color.Transparent,
                            CircleShape
                        )
                        .border(
                            1.5.dp,
                            if (isAbsent) Color(0xFFFF4444) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                            CircleShape
                        )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_cancel_circle),
                        contentDescription = "Absent",
                        tint = if (isAbsent) Color.White else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

data class AttendanceHistoryItem(
    val date: String,
    val total: Int,
    val present: Int
)

@Preview(showBackground = true)
@Composable
fun AttendancePreview() {
    RuralQuestTheme {
        AttendanceScreen()
    }
}
