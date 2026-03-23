package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.ui.theme.RuralQuestTheme
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.api.StudentDto

@Composable
fun StudentsScreen(
    onBackClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {},
    onContentClick: () -> Unit = {},

    onStudentClick: (StudentDto) -> Unit = {},
    selectedGrade: String = "8",
    initialFilter: String = "All Students"
) {
    BackHandler(onBack = onBackClick)
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(initialFilter) }
    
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
            android.util.Log.e("StudentsScreen", "Error fetching students", e)
        } finally {
            isLoadingStudents = false
        }
    }

    Scaffold(
        topBar = {
            StudentsHeader(selectedGrade, onBackClick)
        },
        bottomBar = {
            TeacherBottomNavigation(
                currentScreen = "Students",
                onHomeClick = onHomeClick,
                onStudentsClick = { },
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
                .background(Color(0xFFF8F9FE))
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp)),
                placeholder = { Text("Search students...", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)) },
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                ),
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_search), // Need to create search icon or use default
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                    )
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Filter Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                listOf("All Students", "High Performers", "Medium Performers", "Low Performers").forEach { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = filter
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Map real backend students to StudentDetailData format
            val allStudents = realStudents.map { student ->
                val colors = listOf(Color(0xFFEC407A), Color(0xFF42A5F5), Color(0xFF7E57C2), Color(0xFF26A69A), Color(0xFFFF7043))
                val color = colors[student.id.hashCode().let { if (it < 0) -it else it } % colors.size]
                
                val level = when {
                    student.avgAccuracy >= 80 -> "High"
                    student.avgAccuracy >= 50 -> "Medium"
                    else -> "Low"
                }
                val progress = student.progress
                
                StudentDetailData(
                    id = student.id,
                    name = student.name,
                    lastActive = "Recently active",
                    level = level,
                    progress = progress,
                    avatarColor = color
                )
            }
            
            val highCount = allStudents.count { it.level == "High" }
            val mediumCount = allStudents.count { it.level == "Medium" }
            val lowCount = allStudents.count { it.level == "Low" }

            // Summary Stats Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DetailStatCard(
                    modifier = Modifier.weight(1f),
                    count = highCount.toString(),
                    label = "High",
                    color = colorResource(id = R.color.green_primary),
                    bgColor = colorResource(id = R.color.green_light_bg),
                    onClick = { selectedFilter = "High Performers" }
                )
                DetailStatCard(
                    modifier = Modifier.weight(1f),
                    count = mediumCount.toString(),
                    label = "Medium",
                    color = Color(0xFFFBC02D),
                    bgColor = Color(0xFFFFF9C4),
                    onClick = { selectedFilter = "Medium Performers" }
                )
                DetailStatCard(
                    modifier = Modifier.weight(1f),
                    count = lowCount.toString(),
                    label = "Low",
                    color = Color.Red,
                    bgColor = Color(0xFFFFEBEE),
                    onClick = { selectedFilter = "Low Performers" }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Students List
            val filteredStudents = allStudents.filter { student ->
                val matchesFilter = when (selectedFilter) {
                    "High Performers" -> student.level == "High"
                    "Medium Performers" -> student.level == "Medium"
                    "Low Performers" -> student.level == "Low"
                    else -> true
                }
                val matchesSearch = student.name.contains(searchQuery, ignoreCase = true)
                matchesFilter && matchesSearch
            }

            if (isLoadingStudents) {
                Text(text = "Loading students...", color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.fillMaxWidth().padding(top = 24.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            } else if (filteredStudents.isEmpty()) {
                Text(text = "No students found.", color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.fillMaxWidth().padding(top = 24.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            } else {
                filteredStudents.forEach { student ->
                    StudentDetailItem(
                        data = student,
                        selectedGrade = selectedGrade,
                        onClick = { 
                            val studentDto = realStudents.find { it.name == student.name }
                            if (studentDto != null) {
                                onStudentClick(studentDto)
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun StudentsHeader(selectedGrade: String, onBackClick: () -> Unit) {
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
            text = "Grade $selectedGrade Students",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
        )

        OnlineStatusPill()
    }
}

@Composable
fun FilterChip(selected: Boolean, onClick: () -> Unit, label: String) {
    Surface(
        color = if (selected) colorResource(id = R.color.blue_primary) else colorResource(id = R.color.blue_light_bg).copy(alpha = 0.5f),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.clickable { onClick() },
        tonalElevation = if (selected) 0.dp else 1.dp
    ) {
        Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
            val textToDisplay = if (label.length > 15) label.substring(0, 15) + "..." else label
            Text(
                text = textToDisplay,
                color = if (selected) Color.White else colorResource(id = R.color.blue_primary),
                fontSize = 14.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

@Composable
fun DetailStatCard(modifier: Modifier = Modifier, count: String, label: String, color: Color, bgColor: Color, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .height(115.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (MaterialTheme.colorScheme.surface == Color.White) bgColor else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = if (MaterialTheme.colorScheme.surface != Color.White) 
            androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.2f)) else null
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = count, 
                fontSize = 32.sp, 
                fontWeight = FontWeight.Black, 
                color = color,
                letterSpacing = (-1).sp
            )
            Text(
                text = label, 
                fontSize = 13.sp, 
                color = color.copy(alpha = 0.7f), 
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun StudentDetailItem(data: StudentDetailData, selectedGrade: String, onClick: () -> Unit) {
    val isDark = MaterialTheme.colorScheme.surface != Color.White
    val cardBg = if (isDark) MaterialTheme.colorScheme.surface else Color.White
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = if (isDark) androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)) else null
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Top Section: Avatar, Name, Level
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Large Elegant Avatar
                Surface(
                    modifier = Modifier.size(52.dp),
                    shape = CircleShape,
                    color = data.avatarColor.copy(alpha = 0.8f),
                    tonalElevation = 4.dp,
                    shadowElevation = 2.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        val initials = data.name.trim().split("\\s+".toRegex())
                            .filter { it.isNotEmpty() }
                            .take(2)
                            .map { it.take(1).uppercase() }
                            .joinToString("")
                        Text(
                            text = initials, 
                            color = Color.White, 
                            fontWeight = FontWeight.Black,
                            fontSize = 18.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = data.name,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 18.sp,
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                    Text(
                        text = "ID: ${data.id} • Grade $selectedGrade",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        fontWeight = FontWeight.Bold
                    )
                }

                // Level Badge
                Surface(
                    color = when (data.level) {
                        "High" -> colorResource(id = R.color.green_primary).copy(alpha = 0.1f)
                        "Medium" -> Color(0xFFFFF9C4)
                        else -> Color(0xFFFFEBEE)
                    },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = data.level,
                        fontSize = 11.sp,
                        color = when (data.level) {
                            "High" -> colorResource(id = R.color.green_primary)
                            "Medium" -> Color(0xFFFBC02D)
                            else -> Color.Red
                        },
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Bottom Section: Progress and Go Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Learning Completion",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${(data.progress * 100).toInt()}%",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { data.progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = when (data.level) {
                            "High" -> colorResource(id = R.color.green_primary)
                            "Medium" -> Color(0xFFFBC02D)
                            else -> Color.Red
                        },
                        trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                }
                
                Spacer(modifier = Modifier.width(20.dp))
                
                Surface(
                    modifier = Modifier.size(36.dp),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    onClick = onClick,
                    tonalElevation = 2.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_arrow_back),
                            contentDescription = "View",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(16.dp).graphicsLayer(rotationZ = 180f)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentsScreenPreview() {
    RuralQuestTheme {
        StudentsScreen()
    }
}

