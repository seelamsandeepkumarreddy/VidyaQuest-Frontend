package com.example.ruralquest

import androidx.activity.compose.BackHandler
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
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.api.CreateChallengeRequest
import com.example.ruralquest.api.QuestionDto
import kotlinx.coroutines.launch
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

class DraftQuestion(
    val id: Int,
    text: String = "",
    options: List<String> = listOf("", "", "", ""),
    correctAnswerIndex: Int = 0
) {
    var text by mutableStateOf(text)
    val options = options.toMutableStateList()
    var correctAnswerIndex by mutableStateOf(correctAnswerIndex)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateAssignmentScreen(
    userId: String = "",
    selectedGrade: String = "8",
    initialType: String = "Task",
    isNotificationsEnabled: Boolean = true,
    onBackClick: () -> Unit = {},
    onAssignmentCreated: (String, String, String, String, String) -> Unit = { _, _, _, _, _ -> }
) {
    BackHandler(onBack = onBackClick)
    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()

    // State
    var selectedType by remember { mutableStateOf(initialType) } // "Task", or "Daily Challenge"
    var title by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
    var chapter by remember { mutableStateOf("") }
    var dueDate by remember { mutableStateOf("") }
    var taskDescription by remember { mutableStateOf("") }
    
    // Dynamic Questions State
    val questions = remember { mutableStateListOf(DraftQuestion(id = 1)) }
    
    val recentAssignments = remember { mutableStateListOf<AssignmentHistoryItem>() }
    var isHistoryLoading by remember { mutableStateOf(true) }

    LaunchedEffect(selectedGrade) {
        isHistoryLoading = true
        try {
            val response = RetrofitClient.instance.getAssignments(selectedGrade)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.status == "success") {
                    recentAssignments.clear()
                    body.data.forEach { item ->
                        recentAssignments.add(AssignmentHistoryItem(
                            title = item.title,
                            subject = item.subject,
                            date = item.created_at?.take(10) ?: "Recent"
                        ))
                    }
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("CreateAssignment", "Error fetching history", e)
        } finally {
            isHistoryLoading = false
        }
    }

    var subjectExpanded by remember { mutableStateOf(false) }
    var chapterExpanded by remember { mutableStateOf(false) }

    val subjects = listOf("Mathematics", "Science", "English", "Hindi", "Social Studies", "Telugu")
    val chapters = listOf(
        "Chapter 1", "Chapter 2", "Chapter 3", "Chapter 4",
        "Chapter 5", "Chapter 6", "Chapter 7", "Chapter 8"
    )

    Scaffold(
        topBar = { CreateAssignmentHeader(selectedGrade, selectedType, onBackClick) },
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
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {

            // ── Type Selector ─────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (initialType == "Task") {
                    AssignmentTypeCard(
                        modifier = Modifier.weight(1f),
                        iconRes = R.drawable.ic_book_icon,
                        label = "Task",
                        subLabel = "Written assignment",
                        isSelected = selectedType == "Task",
                        selectedColor = colorResource(id = R.color.blue_primary),
                        onClick = { selectedType = "Task" }
                    )
                }
                if (initialType == "Daily Challenge") {
                    AssignmentTypeCard(
                        modifier = Modifier.weight(1.1f),
                        iconRes = R.drawable.ic_lightning,
                        label = "Daily",
                        subLabel = "Special Reward",
                        isSelected = selectedType == "Daily Challenge",
                        selectedColor = colorResource(id = R.color.daily_challenge_orange),
                        onClick = { selectedType = "Daily Challenge" }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Quiz Details Card ───────────────────────────────────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        when (selectedType) {
                            "Quiz" -> "Quiz Details"
                            "Daily Challenge" -> "Daily Challenge Details"
                            else -> "Assignment Details"
                        },
                        fontSize = 18.sp, fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onSurface,
                        letterSpacing = (-0.5).sp
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    // Title
                    FormLabel(
                        when (selectedType) {
                            "Quiz" -> "Quiz Title"
                            "Daily Challenge" -> "Challenge Title"
                            else -> "Assignment Title"
                        }
                    )
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text(
                                when (selectedType) {
                                    "Quiz" -> "e.g. Weekly Math Quiz"
                                    "Daily Challenge" -> "e.g. Speed Math Hero"
                                    else -> "e.g. Chapter 1 Assignment"
                                },
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                                fontSize = 14.sp
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = assignmentFieldColors(),
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            // Subject Dropdown
                            FormLabel("Subject")
                            ExposedDropdownMenuBox(
                                expanded = subjectExpanded,
                                onExpandedChange = { subjectExpanded = it }
                            ) {
                                OutlinedTextField(
                                    value = subject,
                                    onValueChange = {},
                                    readOnly = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .menuAnchor(),
                                    placeholder = {
                                        Text(
                                            "Select",
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                            fontSize = 14.sp
                                        )
                                    },
                                    trailingIcon = {
                                        Icon(
                                            painter = painterResource(id = R.drawable.ic_arrow_drop_down),
                                            contentDescription = null,
                                            tint = colorResource(id = R.color.green_primary)
                                        )
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = assignmentFieldColors()
                                )
                                ExposedDropdownMenu(
                                    expanded = subjectExpanded,
                                    onDismissRequest = { subjectExpanded = false }
                                ) {
                                    subjects.forEach { s ->
                                        DropdownMenuItem(
                                            text = { Text(s, fontWeight = FontWeight.Medium) },
                                            onClick = {
                                                subject = s
                                                subjectExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            // Due Date
                            FormLabel("Due Date")
                            OutlinedTextField(
                                value = dueDate,
                                onValueChange = { dueDate = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = {
                                    Text(
                                        "DD/MM",
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                                        fontSize = 14.sp
                                    )
                                },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                colors = assignmentFieldColors()
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Chapter Dropdown
                    FormLabel("Resource Chapter")
                    ExposedDropdownMenuBox(
                        expanded = chapterExpanded,
                        onExpandedChange = { chapterExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = chapter,
                            onValueChange = {},
                            readOnly = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(),
                            placeholder = {
                                Text(
                                    "Select associated chapter",
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                    fontSize = 14.sp
                                )
                            },
                            trailingIcon = {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_arrow_drop_down),
                                    contentDescription = null,
                                    tint = colorResource(id = R.color.green_primary)
                                )
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = assignmentFieldColors()
                        )
                        ExposedDropdownMenu(
                            expanded = chapterExpanded,
                            onDismissRequest = { chapterExpanded = false }
                        ) {
                            chapters.forEach { c ->
                                DropdownMenuItem(
                                    text = { Text(c, fontWeight = FontWeight.Medium) },
                                    onClick = {
                                        chapter = c
                                        chapterExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Conditional Section ───────────────────────────────────────
            if (selectedType == "Quiz" || selectedType == "Daily Challenge") {
                // Questions Section Header
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Questions",
                        fontSize = 18.sp, fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    OutlinedButton(
                        onClick = { questions.add(DraftQuestion(id = questions.size + 1)) },
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, colorResource(id = R.color.green_primary)
                        )
                    ) {
                        Icon(painterResource(R.drawable.ic_add), null, Modifier.size(16.dp), tint = colorResource(R.color.green_primary))
                        Spacer(Modifier.width(4.dp))
                        Text("Add Question", color = colorResource(R.color.green_primary), fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Render all questions
                questions.forEachIndexed { qIndex, q ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    "Question ${qIndex + 1}",
                                    fontSize = 14.sp, fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                                if (questions.size > 1) {
                                    Spacer(Modifier.weight(1f))
                                    IconButton(onClick = { questions.removeAt(qIndex) }, modifier = Modifier.size(24.dp)) {
                                        Icon(painterResource(R.drawable.ic_cancel_circle), null, tint = Color.Red.copy(alpha = 0.5f))
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedTextField(
                                value = q.text,
                                onValueChange = { q.text = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Enter question text", fontSize = 14.sp) },
                                shape = RoundedCornerShape(12.dp),
                                colors = assignmentFieldColors()
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            Text("Options", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            listOf("A", "B", "C", "D").forEachIndexed { optIndex, label ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                                ) {
                                    RadioButton(
                                        selected = q.correctAnswerIndex == optIndex,
                                        onClick = { q.correctAnswerIndex = optIndex },
                                        colors = RadioButtonDefaults.colors(selectedColor = colorResource(id = R.color.blue_primary))
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    OutlinedTextField(
                                        value = q.options[optIndex],
                                        onValueChange = { q.options[optIndex] = it },
                                        modifier = Modifier.weight(1f),
                                        placeholder = { Text("Option $label", fontSize = 14.sp) },
                                        shape = RoundedCornerShape(10.dp),
                                        colors = assignmentFieldColors(),
                                        singleLine = true
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                // Task Description Section
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            "Task Description",
                            fontSize = 16.sp, fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        OutlinedTextField(
                            value = taskDescription,
                            onValueChange = { taskDescription = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp),
                            placeholder = {
                                Text(
                                    "Enter task instructions...",
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                                    fontSize = 14.sp
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = assignmentFieldColors()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Create Quiz Button ───────────────────────────────────
            Button(
                onClick = {
                    if (title.isBlank()) {
                        android.widget.Toast.makeText(context, "Please enter a title", android.widget.Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    if (selectedType == "Daily Challenge") {
                        val challengeQuestions = questions.map { q ->
                            QuestionDto(
                                id = 0,
                                text = q.text,
                                options = q.options.toList(),
                                correctOptionIndex = q.correctAnswerIndex,
                                reviewText = ""
                            )
                        }
                        
                        scope.launch {
                            try {
                                val response = RetrofitClient.instance.createDailyChallenge(
                                    CreateChallengeRequest(
                                        authorId = userId,
                                        grade = selectedGrade,
                                        title = title,
                                        description = "Today's Daily Challenge for Grade $selectedGrade",
                                        questions = challengeQuestions
                                    )
                                )
                                if (response.isSuccessful) {
                                    android.widget.Toast.makeText(context, "Daily Challenge Created!", android.widget.Toast.LENGTH_SHORT).show()
                                    onAssignmentCreated("Daily Challenge: $title", "A new challenge is live for Grade $selectedGrade!", "General", "Daily", "Today")
                                    onBackClick()
                                } else {
                                    android.widget.Toast.makeText(context, "Failed to create challenge: ${response.code()}", android.widget.Toast.LENGTH_SHORT).show()
                                }
                            } catch (e: Exception) {
                                android.widget.Toast.makeText(context, "Error: ${e.message}", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    } else {
                        if (isNotificationsEnabled && title.isNotBlank()) {
                            onAssignmentCreated(title, taskDescription, subject, chapter, dueDate)
                            val successMsg = if (selectedType == "Quiz") "Quiz Created Successfully" else "Assignment Created Successfully"
                            android.widget.Toast.makeText(context, successMsg, android.widget.Toast.LENGTH_SHORT).show()
                        }
                        onBackClick()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedType == "Daily Challenge") 
                        colorResource(id = R.color.daily_challenge_orange) 
                        else colorResource(id = R.color.green_primary)
                )
            ) {
                Text(
                    when (selectedType) {
                        "Quiz" -> "Create Quiz"
                        "Daily Challenge" -> "Live Challenge"
                        else -> "Create Assignment"
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
            
            // ── Recent Assignments History ──────────────────────────────────
            Text(
                "Recent for Grade $selectedGrade",
                fontSize = 18.sp, fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            if (isHistoryLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else if (recentAssignments.isEmpty()) {
                Text("No recent assignments found.", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
            } else {
                recentAssignments.forEach { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.title, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                                Text("${item.subject} • ${item.date}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                            }
                            Icon(
                                painter = painterResource(id = R.drawable.ic_check_circle),
                                contentDescription = null,
                                tint = colorResource(id = R.color.green_primary),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

data class AssignmentHistoryItem(
    val title: String,
    val subject: String,
    val date: String
)


// ── Header ────────────────────────────────────────────────────────────────────
@Composable
fun CreateAssignmentHeader(selectedGrade: String, selectedType: String, onBackClick: () -> Unit) {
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
                    "Grade $selectedGrade " + (if (selectedType == "Daily Challenge") "Challenge" else "Assignment"),
                    fontSize = 22.sp, fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onBackground,
                    letterSpacing = (-1).sp
                )
            }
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
        }
    }
}

// ── Type Card ─────────────────────────────────────────────────────────────────
@Composable
fun AssignmentTypeCard(
    modifier: Modifier = Modifier,
    iconRes: Int,
    label: String,
    subLabel: String,
    isSelected: Boolean,
    selectedColor: Color,
    onClick: () -> Unit
) {
    val bgColor = if (isSelected) selectedColor else MaterialTheme.colorScheme.surface
    val contentColor = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
    val subColor = if (isSelected) Color.White.copy(alpha = 0.75f) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)

    Card(
        modifier = modifier
            .height(110.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp),
        border = if (!isSelected) androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)) else null
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                modifier = Modifier.size(36.dp),
                shape = RoundedCornerShape(10.dp),
                color = if (isSelected) Color.White.copy(alpha = 0.2f) else colorResource(id = R.color.blue_light_bg)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = null,
                        tint = if (isSelected) Color.White else colorResource(id = R.color.blue_primary),
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(label, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = contentColor)
            Text(subLabel, fontSize = 11.sp, color = subColor, fontWeight = FontWeight.Medium)
        }
    }
}

// ── Form helpers ──────────────────────────────────────────────────────────────
@Composable
fun FormLabel(text: String) {
    Row(modifier = Modifier.padding(bottom = 6.dp)) {
        Text(text, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            letterSpacing = 0.5.sp)
        Text(" *", fontSize = 13.sp, color = Color(0xFFE53935), fontWeight = FontWeight.Bold)
    }
}

@Composable
fun assignmentFieldColors() = OutlinedTextFieldDefaults.colors(
    unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
    focusedBorderColor = colorResource(id = R.color.green_primary),
    focusedContainerColor = MaterialTheme.colorScheme.background,
    unfocusedContainerColor = MaterialTheme.colorScheme.background,
    cursorColor = colorResource(id = R.color.green_primary)
)

@Preview(showBackground = true)
@Composable
fun CreateQuizPreview() {
    RuralQuestTheme {
        CreateAssignmentScreen()
    }
}
