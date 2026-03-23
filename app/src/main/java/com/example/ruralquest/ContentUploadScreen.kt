package com.example.ruralquest

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.ui.theme.RuralQuestTheme
import com.example.ruralquest.api.*
import kotlinx.coroutines.launch
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContentUploadScreen(
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onStudentsClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onContentUploaded: (String, String, List<String>) -> Unit = { _, _, _ -> }
) {
    BackHandler(onBack = onBackClick)
    val coroutineScope = rememberCoroutineScope()
    val apiService = remember { RetrofitClient.instance }
    val context = androidx.compose.ui.platform.LocalContext.current
    
    var contentType by remember { mutableStateOf("Lesson") }
    var selectedSubjectId by remember { mutableIntStateOf(1) }
    var selectedGrade by remember { mutableStateOf("8") }
    var chapterNumber by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var lessonsCount by remember { mutableStateOf("1") }
    var selectedFileUri by remember { mutableStateOf<android.net.Uri?>(null) }
    var selectedFileName by remember { mutableStateOf("") }

    val quizQuestions = remember { mutableStateListOf<QuestionRequest>() }
    var showAddQuestionDialog by remember { mutableStateOf(false) }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: android.net.Uri? ->
        selectedFileUri = uri
        uri?.let {
            val cursor = context.contentResolver.query(it, null, null, null, null)
            cursor?.use { c ->
                val nameIndex = c.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                if (c.moveToFirst()) {
                    selectedFileName = c.getString(nameIndex)
                }
            }
        }
    }

    fun getFileFromUri(uri: android.net.Uri): File? {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val file = File(context.cacheDir, selectedFileName)
        val outputStream = FileOutputStream(file)
        inputStream.use { input -> outputStream.use { output -> input.copyTo(output) } }
        return file
    }

    Scaffold(
        topBar = { ContentUploadHeader(onBackClick) },
        bottomBar = {
            TeacherBottomNavigation(
                currentScreen = "Content",
                onHomeClick = onHomeClick,
                onStudentsClick = onStudentsClick,
                onAnalyticsClick = onAnalyticsClick,
                onContentClick = { },
                onProfileClick = onProfileClick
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
                            colorResource(id = R.color.green_primary).copy(alpha = 0.05f)
                        )
                    )
                )
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                ContentUploadCard(
                    contentType = contentType,
                    onContentTypeChange = { contentType = it },
                    chapterNumber = chapterNumber,
                    onChapterNumberChange = { chapterNumber = it },
                    lessonsCount = lessonsCount,
                    onLessonsCountChange = { lessonsCount = it },
                    selectedSubjectId = selectedSubjectId,
                    onSubjectIdChange = { selectedSubjectId = it },
                    selectedGrade = selectedGrade,
                    onGradeChange = { selectedGrade = it },
                    title = title,
                    onTitleChange = { title = it },
                    selectedFileName = selectedFileName,
                    onBrowseClick = { filePickerLauncher.launch("application/pdf") },
                    quizQuestions = quizQuestions,
                    onAddQuestionClick = { showAddQuestionDialog = true },
                    onFinalizeClick = {
                        if (title.isBlank() || chapterNumber.isBlank()) {
                            android.widget.Toast.makeText(context, "Please fill required fields", android.widget.Toast.LENGTH_SHORT).show()
                            return@ContentUploadCard
                        }
                        coroutineScope.launch {
                            try {
                                if (contentType == "Lesson") {
                                    selectedFileUri?.let { uri ->
                                        val file = getFileFromUri(uri)
                                        if (file != null) {
                                            val fileSizeBytes = file.length()
                                            val fileSizeMB = fileSizeBytes / (1024.0 * 1024.0)
                                            if (fileSizeMB > 5.0) {
                                                android.widget.Toast.makeText(context, "PDF limit is 5MB. Selected: ${String.format("%.1f", fileSizeMB)}MB", android.widget.Toast.LENGTH_LONG).show()
                                                return@launch
                                            }

                                            val mediaType = "application/pdf".toMediaTypeOrNull()
                                            val requestFile = file.asRequestBody(mediaType)
                                            val body = MultipartBody.Part.createFormData("file", file.name, requestFile)
                                            
                                            val textMediaType = "text/plain".toMediaTypeOrNull()
                                            val response = apiService.uploadLesson(
                                                subjectId = selectedSubjectId.toString().toRequestBody(textMediaType),
                                                grade = selectedGrade.toRequestBody(textMediaType),
                                                chapterNumber = chapterNumber.toRequestBody(textMediaType),
                                                title = title.toRequestBody(textMediaType),
                                                lessonsCount = lessonsCount.toRequestBody(textMediaType),
                                                file = body
                                            )
                                            if (response.isSuccessful) {
                                                android.widget.Toast.makeText(context, "Lesson Uploaded Successfully", android.widget.Toast.LENGTH_LONG).show()
                                                onBackClick()
                                            } else {
                                                android.widget.Toast.makeText(context, "Upload Failed", android.widget.Toast.LENGTH_SHORT).show()
                                            }
                                        }
                                    } ?: run {
                                        android.widget.Toast.makeText(context, "Select a PDF file", android.widget.Toast.LENGTH_SHORT).show()
                                    }
                                } else if (contentType == "Quiz") {
                                    if (quizQuestions.isEmpty()) {
                                        android.widget.Toast.makeText(context, "Add at least one question", android.widget.Toast.LENGTH_SHORT).show()
                                        return@launch
                                    }
                                    val quizReq = QuizRequest(
                                        subjectId = selectedSubjectId,
                                        grade = selectedGrade,
                                        chapterNumber = chapterNumber,
                                        title = title,
                                        questions = quizQuestions.toList()
                                    )
                                    val response = apiService.uploadQuiz(quizReq)
                                    if (response.isSuccessful) {
                                        android.widget.Toast.makeText(context, "Quiz Created Successfully", android.widget.Toast.LENGTH_LONG).show()
                                        onBackClick()
                                    } else {
                                        android.widget.Toast.makeText(context, "Quiz Creation Failed", android.widget.Toast.LENGTH_SHORT).show()
                                    }
                                }
                            } catch (e: Exception) {
                                android.widget.Toast.makeText(context, "Error: ${e.message}", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                )
            }
        }
    }

    if (showAddQuestionDialog) {
        AddQuestionDialog(
            onDismiss = { showAddQuestionDialog = false },
            onConfirm = { quizQuestions.add(it); showAddQuestionDialog = false }
        )
    }
}

@Composable
fun ContentUploadHeader(onBackClick: () -> Unit) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(40.dp).background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f), CircleShape).clickable { onBackClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(painter = painterResource(id = R.drawable.ic_arrow_back), contentDescription = "Back", modifier = Modifier.size(24.dp), tint = MaterialTheme.colorScheme.onBackground)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = "Content Upload", fontSize = 26.sp, fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.onBackground)
            }
            OnlineStatusPill()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContentUploadCard(
    contentType: String,
    onContentTypeChange: (String) -> Unit,
    chapterNumber: String,
    onChapterNumberChange: (String) -> Unit,
    lessonsCount: String,
    onLessonsCountChange: (String) -> Unit,
    selectedSubjectId: Int,
    onSubjectIdChange: (Int) -> Unit,
    selectedGrade: String,
    onGradeChange: (String) -> Unit,
    title: String,
    onTitleChange: (String) -> Unit,
    selectedFileName: String,
    onBrowseClick: () -> Unit,
    quizQuestions: List<QuestionRequest>,
    onAddQuestionClick: () -> Unit,
    onFinalizeClick: () -> Unit
) {
    var isContentTypeExpanded by remember { mutableStateOf(false) }
    var isSubjectExpanded by remember { mutableStateOf(false) }
    var isGradeExpanded by remember { mutableStateOf(false) }
    
    val contentTypes = listOf("Lesson", "Quiz")
    val subjectsMap = mapOf(1 to "Mathematics", 2 to "Science", 3 to "English", 4 to "Social Studies", 5 to "Hindi", 6 to "Telugu")
    val grades = listOf("8", "9", "10")

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            // Content Type
            InputLabel("Content Type", true)
            ExposedDropdownMenuBox(expanded = isContentTypeExpanded, onExpandedChange = { isContentTypeExpanded = it }) {
                OutlinedTextField(
                    value = contentType, onValueChange = {}, readOnly = true, modifier = Modifier.fillMaxWidth().menuAnchor(),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isContentTypeExpanded) },
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(expanded = isContentTypeExpanded, onDismissRequest = { isContentTypeExpanded = false }) {
                    contentTypes.forEach { DropdownMenuItem(text = { Text(it) }, onClick = { onContentTypeChange(it); isContentTypeExpanded = false }) }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Subject
            InputLabel("Subject", true)
            ExposedDropdownMenuBox(expanded = isSubjectExpanded, onExpandedChange = { isSubjectExpanded = it }) {
                OutlinedTextField(
                    value = subjectsMap[selectedSubjectId] ?: "", onValueChange = {}, readOnly = true, modifier = Modifier.fillMaxWidth().menuAnchor(),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isSubjectExpanded) },
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(expanded = isSubjectExpanded, onDismissRequest = { isSubjectExpanded = false }) {
                    subjectsMap.forEach { (id, name) -> DropdownMenuItem(text = { Text(name) }, onClick = { onSubjectIdChange(id); isSubjectExpanded = false }) }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Grade
            InputLabel("Grade", true)
            ExposedDropdownMenuBox(expanded = isGradeExpanded, onExpandedChange = { isGradeExpanded = it }) {
                OutlinedTextField(
                    value = "Grade $selectedGrade", onValueChange = {}, readOnly = true, modifier = Modifier.fillMaxWidth().menuAnchor(),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isGradeExpanded) },
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(expanded = isGradeExpanded, onDismissRequest = { isGradeExpanded = false }) {
                    grades.forEach { g -> DropdownMenuItem(text = { Text("Grade $g") }, onClick = { onGradeChange(g); isGradeExpanded = false }) }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Chapter & Lessons Count
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    InputLabel("Chapter No.", true)
                    OutlinedTextField(value = chapterNumber, onValueChange = onChapterNumberChange, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
                }
                Column(modifier = Modifier.weight(1f)) {
                    InputLabel("Lessons Count", false)
                    OutlinedTextField(value = lessonsCount, onValueChange = onLessonsCountChange, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Title
            InputLabel("Title", true)
            OutlinedTextField(value = title, onValueChange = onTitleChange, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
            Spacer(modifier = Modifier.height(24.dp))

            if (contentType == "Quiz") {
                InputLabel("Quiz Questions (${quizQuestions.size})", true)
                quizQuestions.forEachIndexed { index, q ->
                    Text("${index + 1}. ${q.text}", fontSize = 14.sp, modifier = Modifier.padding(bottom = 4.dp))
                }
                Button(onClick = onAddQuestionClick, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)) {
                    Icon(Icons.Default.Add, null); Spacer(Modifier.width(8.dp)); Text("Add Question")
                }
            } else {
                val stroke = Stroke(width = 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f))
                Box(
                    modifier = Modifier.fillMaxWidth().height(100.dp).drawBehind { drawRoundRect(color = Color.LightGray, style = stroke, cornerRadius = CornerRadius(12.dp.toPx())) }
                        .clickable { onBrowseClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(if (selectedFileName.isEmpty()) "Click to upload PDF" else selectedFileName)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onFinalizeClick, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary))) {
                Text("Finalize & Upload", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun InputLabel(text: String, required: Boolean = false) {
    Row(modifier = Modifier.padding(bottom = 4.dp)) {
        Text(text = text, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        if (required) Text(" *", color = Color.Red, fontSize = 14.sp)
    }
}

@Composable
fun AddQuestionDialog(onDismiss: () -> Unit, onConfirm: (QuestionRequest) -> Unit) {
    var text by remember { mutableStateOf("") }
    val options = remember { mutableStateListOf("", "", "", "") }
    var correctIndex by remember { mutableIntStateOf(0) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Question") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = text, onValueChange = { text = it }, label = { Text("Question") }, modifier = Modifier.fillMaxWidth())
                options.forEachIndexed { index, opt ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = correctIndex == index, onClick = { correctIndex = index })
                        OutlinedTextField(value = opt, onValueChange = { options[index] = it }, label = { Text("Option ${index + 1}") }, modifier = Modifier.weight(1f))
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = { if (text.isNotBlank() && options.all { it.isNotBlank() }) onConfirm(QuestionRequest(text, options.toList(), correctIndex)) }) { Text("Add") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
