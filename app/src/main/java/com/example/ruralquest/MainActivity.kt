package com.example.ruralquest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.foundation.clickable
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.ruralquest.api.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.theme.RuralQuestTheme
import com.example.ruralquest.SubjectData
import com.example.ruralquest.ChapterData
import com.example.ruralquest.ConnectivityBanner
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import android.util.Log
import android.graphics.pdf.PdfRenderer
import android.graphics.Bitmap
import android.graphics.Color as AndroidColor
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.*
import android.Manifest
import android.os.Build
import androidx.activity.result.contract.ActivityResultContracts
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Create the NotificationChannel
        NotificationHelper.createNotificationChannel(this)
        
        // Ask for Notification Permission (Android 13+)
        val requestPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (!isGranted) {
                Log.e("MainActivity", "Notification permission denied")
            }
        }
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val sessionManager = remember { SessionManager(context) }
            var isDarkMode by remember { mutableStateOf(sessionManager.isDarkMode()) }
            
            RuralQuestTheme(darkTheme = isDarkMode) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        isDarkMode = isDarkMode,
                        onDarkModeChange = { 
                            isDarkMode = it
                            sessionManager.setDarkMode(it)
                        },
                        innerPadding = innerPadding
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    innerPadding: PaddingValues
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val view = androidx.compose.ui.platform.LocalView.current
    val scope = rememberCoroutineScope()

    // ── Session Manager ──────────────────────────────────────────────────────
    val sessionManager = remember { SessionManager(context) }

    var isSoundEnabled by remember { mutableStateOf(sessionManager.isSoundEnabled()) }
    var isNotificationsEnabled by remember { mutableStateOf(sessionManager.isNotificationsEnabled()) }

    var streakCount by remember { mutableStateOf(sessionManager.getStreakCount()) }

    // Record login on app launch and when returning from background
    DisposableEffect(Unit) {
        val activity = context as? androidx.activity.ComponentActivity
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                if (sessionManager.isLoggedIn()) {
                    sessionManager.recordLogin()
                    streakCount = sessionManager.getStreakCount()
                }
            }
        }
        activity?.lifecycle?.addObserver(observer)
        onDispose {
            activity?.lifecycle?.removeObserver(observer)
        }
    }

    LaunchedEffect(isSoundEnabled) {
        view.isSoundEffectsEnabled = isSoundEnabled
        sessionManager.setSoundEnabled(isSoundEnabled)
    }

    LaunchedEffect(isNotificationsEnabled) {
        sessionManager.setNotificationsEnabled(isNotificationsEnabled)
    }

    var isOnline by remember { mutableStateOf(true) }
    val connectivityManager = context.getSystemService(android.content.Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    DisposableEffect(Unit) {
        val networkCallback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) { isOnline = true }
            override fun onLost(network: Network) { isOnline = false }
        }
        val request = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()
        connectivityManager.registerNetworkCallback(request, networkCallback)
        val activeNetwork = connectivityManager.activeNetwork
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        isOnline = capabilities?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true
        onDispose { connectivityManager.unregisterNetworkCallback(networkCallback) }
    }

    // ── Determine starting screen ───────────────────────────────────────────
    val initialScreen = "Splash"
    val initialRole = remember {
        if (sessionManager.isLoggedIn()) sessionManager.getSavedRole() else ""
    }

    var currentScreen by remember { mutableStateOf(initialScreen) }
    var selectedRole   by remember { mutableStateOf(initialRole) }
    var selectedGrade  by remember { mutableStateOf(sessionManager.getSavedGrade()) }
    var selectedSubject by remember { mutableStateOf("Mathematics") }
    var selectedChapter by remember { mutableStateOf("Rational Numbers") }
    var currentFormulas by remember { mutableStateOf<List<String>>(emptyList()) }
    var lessonPageIndex by remember { mutableStateOf(0) }
    var currentPdfFile  by remember { mutableStateOf<File?>(null) }
    var createAssignmentInitialType by remember { mutableStateOf("Task") }

    // Reactive user ID state — drives progress loading via LaunchedEffect
    var currentUserId by remember { mutableStateOf(sessionManager.getUserId()) }

    // Daily Challenge States
    var selectedChallenge by remember { mutableStateOf<DailyChallengeDto?>(null) }
    var dailyChallengeQuestions by remember { mutableStateOf<List<QuestionDto>?>(null) }

    // Track completed chapters per subject and grade
    val completedChaptersState = remember {
        mutableStateMapOf<String, Set<String>>()
    }

    // Track downloaded chapters per subject and grade
    val downloadedChaptersState = remember {
        mutableStateMapOf<String, Set<String>>().apply {
            listOf("8", "9", "10").forEach { grade ->
                // Mathematics - 5 chapters for each grade offline
                val mathChapters = when (grade) {
                    "8" -> listOf("Rational Numbers", "Linear Equations in One Variable", "Understanding Quadrilaterals", "Practical Geometry", "Data Handling")
                    "9" -> listOf("Number Systems", "Polynomials", "Coordinate Geometry", "Linear Equations in Two Variables", "Introduction to Euclid's Geometry")
                    "10" -> listOf("Real Numbers", "Polynomials", "Pair of Linear Equations in Two Variables", "Quadratic Equations", "Arithmetic Progressions")
                    else -> emptyList()
                }
                put("$grade-Mathematics", mathChapters.toSet())

                // Science - 5 chapters for each grade offline
                val scienceChapters = when (grade) {
                    "8" -> listOf("Crop Production & Management", "Microorganisms", "Synthetic Fibres & Plastics", "Metals & Non-Metals", "Coal & Petroleum")
                    "9" -> listOf("Matter in Our Surroundings", "Is Matter Around Us Pure?", "Atoms and Molecules", "Structure of the Atom", "The Fundamental Unit of Life")
                    "10" -> listOf("Chemical Reactions and Equations", "Acids, Bases and Salts", "Metals and Non-metals", "Carbon and its Compounds", "Periodic Classification of Elements")
                    else -> emptyList()
                }
                put("$grade-Science", scienceChapters.toSet())

                // English - 5 chapters for each grade offline
                val englishChapters = when (grade) {
                    "8" -> listOf("The Best Christmas Present in the World", "The Tsunami", "Glimpses of the Past", "Bepin Choudhury's Lapse of Memory", "The Summit Within")
                    "9" -> listOf("The Fun They Had", "The Sound of Music", "The Little Girl", "A Truly Beautiful Mind", "The Snake and the Mirror")
                    "10" -> listOf("A Letter to God", "Nelson Mandela: Long Walk to Freedom", "Two Stories about Flying", "From the Diary of Anne Frank", "The Hundred Dresses – I")
                    else -> emptyList()
                }
                put("$grade-English", englishChapters.toSet())

                // Social Studies - 5 chapters for each grade offline
                val ssChapters = when (grade) {
                    "8" -> listOf("How, When and Where", "From Trade to Territory", "Ruling the Countryside", "Tribal, Diku and the Vision of a Golden Age", "When People Rebel")
                    "9" -> listOf("The French Revolution", "Socialism in Europe", "Nazism and the Rise of Hitler", "Forest Society and Colonialism", "Pastoralists in the Modern World")
                    "10" -> listOf("The Rise of Nationalism in Europe", "Nationalism in India", "The Making of a Global World", "Print Culture and the Modern World", "Resources and Development")
                    else -> emptyList()
                }
                put("$grade-Social Studies", ssChapters.toSet())

                // Hindi - 5 chapters for each grade offline
                val hindiChapters = when (grade) {
                    "8" -> listOf("ध्वनि", "लाख की चूड़ियां", "बस की यात्रा", "दीवानों की हस्ती", "चिट्ठियों की अनूठी दुनिया")
                    "9" -> listOf("दो बैलों की कथा", "ल्हासा की ओर", "उपभोक्तावाद की संस्कृति", "साँवले सपनों की याद", "प्रेमचंद के फटे जूते")
                    "10" -> listOf("पद", "राम-लक्ष्मण-परशुराम संवाद", "सवैय्या और कवित्त", "आत्मकथ्य", "उत्साह और अट नहीं रही है")
                    else -> emptyList()
                }
                put("$grade-Hindi", hindiChapters.toSet())

                // Telugu - 5 chapters for each grade offline
                val teluguChapters = when (grade) {
                    "8" -> listOf("శతక సుధ", "చైతన్యము", "మాతృభూమి", "పల్లెటూరి పిల్లగాడు", "లోభి")
                    "9" -> listOf("శివతాండవం", "చైతన్యదీప్తి", "ఉద్యమస్ఫూర్తి", "కవిత్వ పరిమళం", "జానపద కళలు")
                    "10" -> listOf("మాతృభావన", "అమరావతి", "జానపదుని జాబు", "ధన్యజీవి", "శతక మధురిమ")
                    else -> emptySet()
                }
                put("$grade-Telugu", teluguChapters.toSet())
            }
        }
    }

    var selectedStudent by remember { mutableStateOf<StudentDto?>(null) }
    var selectedDetailTitle by remember { mutableStateOf("") }

    // Track earned badges per subject and chapter
    val earnedBadgesState = remember { mutableStateMapOf<String, Map<String, String>>() }
    var lastEarnedBadge by remember { mutableStateOf<String?>(null) }
    var lastXpEarned by remember { mutableStateOf(0) }
    var lastQuizAccuracy by remember { mutableStateOf(0) }

    // Dynamic Course Content States
    val dynamicSubjectsList = remember { mutableStateListOf<SubjectDto>() }
    val dynamicChaptersList = remember { mutableStateListOf<ChapterDto>() }
    var selectedSubjectId by remember { mutableStateOf(-1) }
    var selectedChapterId by remember { mutableStateOf(-1) }
    val subjectNameToIdMap = remember { mutableStateMapOf<String, Int>() }

    // Global Achievement States
    var lessonsCompletedCount by remember { mutableStateOf(0) }
    var highAccuracyQuizzesCount by remember { mutableStateOf(0) } // 80%+
    var perfectQuizzesCount by remember { mutableStateOf(0) }    // 100%
    var dailyChallengesWonCount by remember { mutableStateOf(0) }
    var dashboardVisitsCount by remember { mutableStateOf(0) }
    val unlockedAchievements = remember<SnapshotStateList<String>> { mutableStateListOf<String>() }
    var newlyUnlockedAchievement by remember { mutableStateOf<String?>(null) }

    // Dynamic stats from backend
    var totalXp by remember { mutableStateOf(0) }
    var averageAccuracy by remember { mutableStateOf(0) }
    var totalAssignments by remember { mutableStateOf(0) }
    var quizAttemptCount by remember { mutableStateOf(0) }
    var totalAccuracySum by remember { mutableStateOf(0) }
    var weeklyXp by remember { mutableStateOf(0) }
    var totalStudyTime by remember { mutableStateOf(0) } // in minutes
    var weeklyXpDays by remember { mutableStateOf<List<Int>?>(null) }
    var lessonStartTime by remember { mutableStateOf<Long?>(null) }

    // Main App State
    val notifications = remember { mutableStateListOf<NotificationData>() }
    var teacherGradeAnalytics by remember { mutableStateOf<com.example.ruralquest.api.GradeAnalyticsData?>(null) }
    var selectedStudentProgress by remember { mutableStateOf<ProgressData?>(null) }
    // Admin Dashboard State
    var adminStats by remember { mutableStateOf(AdminStats()) }
    val adminName = remember { sessionManager.getFullName() }
    val adminUsers = remember { mutableStateListOf<UserData>() }
    var selectedUserDetail by remember { mutableStateOf<com.example.ruralquest.api.UserDetailDto?>(null) }
    var showUserDetailDialog by remember { mutableStateOf(false) }
    
    // Auth State
    val adminRecentContent = remember { mutableStateListOf<RecentUpload>() }
    var adminDetailedAnalytics by remember { mutableStateOf<DetailedAnalyticsData?>(null) }
    var adminAttendanceRate by remember { mutableStateOf(0) }
    val adminSystemNotifications = remember { mutableStateListOf<AdminNotificationDto>() }

    // Leaderboard State
    val leaderboardEntries = remember { mutableStateListOf<LeaderboardEntry>() }

    fun addNotification(title: String, message: String, type: NotificationType, targetGrade: String, targetUserId: String? = null, targetRole: String? = null) {
        val newId = if (notifications.isEmpty()) 1 else (notifications.maxOfOrNull { n: NotificationData -> n.id } ?: 0) + 1
        notifications.add(0, NotificationData(
            id = newId,
            title = title,
            message = message,
            type = type,
            timestamp = System.currentTimeMillis(),
            targetGrade = targetGrade,
            targetUserId = targetUserId,
            targetRole = targetRole
        ))
        
        // Show real-time system notification
        NotificationHelper.showNotification(
            context = context,
            title = title,
            message = message,
            notificationId = newId
        )
    }

    // ── Fetch notifications from Backend ────────────────────────────────────
    LaunchedEffect(selectedGrade, isOnline, currentScreen) {
        if (sessionManager.isLoggedIn() && isOnline) {
            try {
                val grade = selectedGrade
                if (grade == null || grade == "null") return@LaunchedEffect
                
                val role = sessionManager.getSavedRole()
                val response = RetrofitClient.instance.getNotifications(grade, role, currentUserId)
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null && body.status == "success") {
                        // Skip if notification ID already exists to avoid duplicates
                        body.data.forEach { dto ->
                            val exists = notifications.any { it.id == dto.id }
                            if (!exists) {
                                notifications.add(0, NotificationData(
                                    id = dto.id,
                                    title = dto.title,
                                    message = dto.message,
                                    type = when (dto.type) {
                                        "Quiz" -> NotificationType.Quiz
                                        "Attendance" -> NotificationType.Attendance
                                        "Assignment" -> NotificationType.Assignment
                                        "Content" -> NotificationType.Content
                                        else -> NotificationType.Announcement
                                    },
                                    timestamp = if (dto.timestamp > 0) dto.timestamp else System.currentTimeMillis(),
                                    targetGrade = dto.targetGrade,
                                    targetUserId = dto.targetUserId,
                                    targetRole = dto.targetRole
                                ))
                                
                                // Also trigger system notification for NEW ones
                                NotificationHelper.showNotification(
                                    context = context,
                                    title = dto.title,
                                    message = dto.message,
                                    notificationId = dto.id
                                )
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e("MainActivity", "Failed to load notifications", e)
            }
        }
    }

    fun clearUserData() {
        completedChaptersState.clear()
        earnedBadgesState.clear()
        unlockedAchievements.clear()
        notifications.clear()
        
        lessonsCompletedCount = 0
        highAccuracyQuizzesCount = 0
        perfectQuizzesCount = 0
        dailyChallengesWonCount = 0
        dashboardVisitsCount = 0
        totalXp = 0
        averageAccuracy = 0
        quizAttemptCount = 0
        totalAccuracySum = 0
        weeklyXp = 0
        totalStudyTime = 0
        
        newlyUnlockedAchievement = null
        lastEarnedBadge = null
        
        // Admin specific resets
        adminUsers.clear()
        adminRecentContent.clear()
        adminSystemNotifications.clear()
        adminStats = AdminStats()
        adminDetailedAnalytics = null
        adminAttendanceRate = 0
        leaderboardEntries.clear()
        streakCount = 0
    }

    val subjects = listOf("Mathematics", "Science", "English", "Social Studies", "Hindi", "Telugu")
    val syllabusMap = mapOf(
        "8" to mapOf(
            "Mathematics" to 15,
            "Science" to 18,
            "English" to 10,
            "Social Studies" to 10,
            "Hindi" to 18,
            "Telugu" to 8
        ),
        "9" to mapOf(
            "Mathematics" to 12,
            "Science" to 15,
            "English" to 9,
            "Social Studies" to 17,
            "Hindi" to 8,
            "Telugu" to 8
        ),
        "10" to mapOf(
            "Mathematics" to 14,
            "Science" to 16,
            "English" to 13,
            "Social Studies" to 12,
            "Hindi" to 10,
            "Telugu" to 10
        )
    )

    fun checkAndAwardAchievements() {
        val oldUnlockedCount = unlockedAchievements.size
        
        if (lessonsCompletedCount >= 10 && !unlockedAchievements.contains("Quick Learner")) {
            unlockedAchievements.add("Quick Learner")
        }
        if (dashboardVisitsCount >= 5 && !unlockedAchievements.contains("Bookworm")) {
            unlockedAchievements.add("Bookworm")
        }
        // ... rest of logic remains but we track the last added ...
        // (I will replace the whole function to ensure it's clean)
        
        if (highAccuracyQuizzesCount >= 5 && !unlockedAchievements.contains("Quiz Master")) {
            unlockedAchievements.add("Quiz Master")
        }
        if (perfectQuizzesCount >= 1 && !unlockedAchievements.contains("Perfect Score")) {
            unlockedAchievements.add("Perfect Score")
        }
        
        // Subject mastery
        subjects.forEach { subject ->
            val currentGrade = selectedGrade ?: "8"
            val gradeSyllabus = syllabusMap[currentGrade] ?: emptyMap<String, Int>()
            val totalInSubject = gradeSyllabus[subject] ?: 0
            val completedInSubject = completedChaptersState["$currentGrade-$subject"]?.size ?: 0
            if (totalInSubject > 0 && completedInSubject == totalInSubject) {
                val badgeName = when(subject) {
                    "Mathematics" -> "Math Genius"
                    "Science" -> "Science Explorer"
                    "English" -> "Grammar King"
                    "Social Studies" -> "History Buff"
                    else -> "${subject} Pro"
                }
                if (!unlockedAchievements.contains(badgeName)) {
                    unlockedAchievements.add(badgeName)
                }
            }
        }
        
        // Detect new unlock
        if (unlockedAchievements.size > oldUnlockedCount) {
            newlyUnlockedAchievement = unlockedAchievements.last()
        }
    }

    // ── Load progress from backend on startup or user change ────────────────
    LaunchedEffect(currentUserId, currentScreen) {
        val userId = currentUserId
        // Refresh progress if user is logged in AND (user ID changed OR we are on a screen that needs fresh data)
        if (userId.isNotEmpty() && userId != "-1") {
            val role = sessionManager.getSavedRole()
            val grade = sessionManager.getSavedGrade() ?: "8"

            // Only fetch if online
            if (isOnline) {
                try {
                    // 1. Load personal progress
                    val response = RetrofitClient.instance.getProgress(userId)
                    if (response.isSuccessful) {
                        val progressData = response.body()?.data
                        if (progressData != null) {
                            // Restore completed chapters
                            progressData.completedChapters.forEach { (key, chapters) ->
                                completedChaptersState[key] = chapters.toSet()
                            }
                            // Restore earned badges
                            progressData.earnedBadges.forEach { (subject, chapterBadges) ->
                                earnedBadgesState[subject] = chapterBadges
                            }
                            // Restore counters
                            perfectQuizzesCount = progressData.perfectQuizzes
                            highAccuracyQuizzesCount = progressData.highAccuracyQuizzes
                            lessonsCompletedCount = completedChaptersState.values.sumOf { it.size }
                            
                            // Restore dynamic stats
                            totalXp = progressData.totalXp
                            weeklyXp = progressData.weeklyXp
                            weeklyXpDays = progressData.weeklyXpDays
                            
                            // Sync local session manager with backend weekly data if available
                            progressData.weeklyXpDays?.let { days ->
                                scope.launch {
                                    val cal = java.util.Calendar.getInstance()
                                    val dayOfWeek = cal.get(java.util.Calendar.DAY_OF_WEEK)
                                    val daysFromMonday = if (dayOfWeek == java.util.Calendar.SUNDAY) 6 else dayOfWeek - java.util.Calendar.MONDAY
                                    
                                    // Set calendar to Monday of this week
                                    val tempCal = cal.clone() as java.util.Calendar
                                    tempCal.add(java.util.Calendar.DAY_OF_YEAR, -daysFromMonday)
                                    
                                    for (i in 0 until 7) {
                                        val dailyXp = days[i]
                                        if (dailyXp > 0) {
                                            // We can't easily reach into SharedPreferences with a specific date key 
                                            // from here without adding a method to SessionManager,
                                            // but at least we have the data in weeklyXpDays state for the Reports chart.
                                        }
                                    }
                                }
                            }
                            // Only set averageAccuracy from personal progress if Student
                            if (!(role.equals("Teacher", true) || role.equals("Faculty", true))) {
                                averageAccuracy = progressData.averageAccuracy
                            }
                            quizAttemptCount = progressData.quizCount
                            totalAccuracySum = progressData.averageAccuracy * progressData.quizCount
                            weeklyXp = progressData.weeklyXp
                            totalStudyTime = progressData.totalStudyTime
                            // Re-check achievements based on loaded data
                            checkAndAwardAchievements()
                        }
                    }

                    // 2. If Teacher/Faculty, load Grade Analytics
                    if (role.equals("Teacher", true) || role.equals("Faculty", true)) {
                        val analyticsResponse = RetrofitClient.instance.getGradeAnalytics(grade)
                        if (analyticsResponse.isSuccessful) {
                            val analyticsData = analyticsResponse.body()?.data
                            if (analyticsData != null) {
                                averageAccuracy = analyticsData.averageAccuracy
                            }
                        }
                        
                        try {
                            val assignmentsResponse = RetrofitClient.instance.getAssignments(grade)
                            if (assignmentsResponse.isSuccessful) {
                                val assignments = assignmentsResponse.body()?.data
                                if (assignments != null) {
                                    totalAssignments = assignments.size
                                }
                            }
                        } catch (e: Exception) {
                            Log.e("MainScreen", "Failed to fetch assignments: ${e.message}")
                        }
                    }
                } catch (e: Exception) {
                    Log.e("MainScreen", "Failed to load progress: ${e.message}")
                }
            }
        }
    }

    // ── Fetch Dynamic Subjects ───────────────────────────────────────────────
    LaunchedEffect(currentScreen, selectedGrade) {
        if (currentScreen == "Subjects" && isOnline) {
            try {
                val grade = selectedGrade
                if (grade == null || grade == "null") return@LaunchedEffect
                
                val response = RetrofitClient.instance.getSubjects(grade)
                if (response.isSuccessful) {
                    val data = response.body()?.data ?: emptyList()
                    dynamicSubjectsList.clear()
                    dynamicSubjectsList.addAll(data)
                    // Update mapping for chapter fetching
                    data.forEach { subject ->
                        subjectNameToIdMap[subject.title] = subject.id
                    }
                }
            } catch (e: Exception) {
                Log.e("MainScreen", "Failed to fetch subjects: ${e.message}")
            }
        }
        // Fetch leaderboard data when navigating to Leaderboard or PostQuizRewards
        if ((currentScreen == "Leaderboard" || currentScreen == "PostQuizRewards" || currentScreen == "Dashboard") && isOnline) {
            try {
                val grade = selectedGrade
                if (grade == null || grade == "null") return@LaunchedEffect
                
                val response = RetrofitClient.instance.getLeaderboard(grade)
                if (response.isSuccessful) {
                    val data = response.body()?.data ?: emptyList()
                    leaderboardEntries.clear()
                    leaderboardEntries.addAll(data)
                }
            } catch (e: Exception) {
                Log.e("MainScreen", "Failed to fetch leaderboard: ${e.message}")
            }
        }
    }

    // ── Fetch Dynamic Chapters ───────────────────────────────────────────────
    LaunchedEffect(currentScreen, selectedSubject) {
        if (currentScreen == "SubjectChapters" && isOnline) {
            val subjectId = subjectNameToIdMap[selectedSubject] ?: -1
            if (subjectId != -1) {
                selectedSubjectId = subjectId
                try {
                    val response = RetrofitClient.instance.getChapters(subjectId)
                    if (response.isSuccessful) {
                        dynamicChaptersList.clear()
                        dynamicChaptersList.addAll(response.body()?.data ?: emptyList())
                    }
                } catch (e: Exception) {
                    Log.e("MainScreen", "Failed to fetch chapters: ${e.message}")
                }
            }
        }
    }

    Box(modifier = if (currentScreen == "Splash" || currentScreen == "Onboarding") Modifier.fillMaxSize() else Modifier.padding(innerPadding)) {
        when (currentScreen) {
            "Splash" -> {
                SplashScreen(onTimeout = {
                    currentScreen = "Onboarding"
                })
            }
            "Onboarding" -> {
                OnboardingScreen(
                    onOnboardingComplete = {
                        currentScreen = "Login"
                    },
                    onBackClick = {
                        (context as? android.app.Activity)?.finish()
                    }
                )
            }
            "RegistrationChoice" -> {
                RegistrationChoiceScreen(
                    onChoiceSelected = { role ->
                        selectedRole = role
                        currentScreen = "Registration"
                    },
                    onBackClick = {
                        currentScreen = "Login"
                    }
                )
            }
            "RoleSelection" -> {
                 RoleSelectionScreen(
                    onRoleSelected = { role ->
                        selectedRole = role
                        currentScreen = "Login"
                    },
                    onBackClick = {
                        (context as? android.app.Activity)?.finish()
                    }
                )
            }
            "Login" -> {
                LoginScreen(
                    onBackClick = {
                        currentScreen = "RoleSelection"
                    },
                    selectedGrade = selectedGrade,
                    sessionManager = sessionManager,
                    onLoginSuccess = { role, mustChangePassword ->
                        // Update reactive user ID to trigger progress reload
                        currentUserId = sessionManager.getUserId()
                        // Ensure selectedGrade is properly set to what was just saved in the session
                        selectedGrade = sessionManager.getSavedGrade()
                        selectedRole = role
                        
                        // Record activity immediately on login
                        sessionManager.recordLogin()
                        streakCount = sessionManager.getStreakCount()
                        
                        if (mustChangePassword) {
                            currentScreen = "ForceChangePassword"
                        } else {
                            when (role.lowercase()) {
                                "administrator", "admin" -> currentScreen = "AdminDashboard"
                                "teacher", "faculty" -> currentScreen = "TeacherDashboard"
                                else -> {
                                    currentScreen = "Dashboard"
                                }
                            }
                        }
                    },
                    onSignUpClick = { 
                        currentScreen = "RegistrationChoice" 
                    },
                    onForgotPasswordClick = { currentScreen = "ForgotPassword" }
                )
            }
            "ForgotPassword" -> {
                ForgotPasswordScreen(
                    onBackToLogin = {
                        currentScreen = "Login"
                    },
                    onBackClick = {
                        currentScreen = "Login"
                    }
                )
            }
            "ForceChangePassword" -> {
                ForceChangePasswordScreen(
                    userEmail = sessionManager.getEmail(),
                    onPasswordChanged = {
                        // After successful change, route to their respective dashboard
                        when (selectedRole.lowercase()) {
                            "administrator", "admin" -> currentScreen = "AdminDashboard"
                            "teacher", "faculty" -> currentScreen = "TeacherDashboard"
                            else -> currentScreen = "Dashboard"
                        }
                    },
                    onCancel = {
                        // If they cancel, they must log out
                        clearUserData()
                        sessionManager.logout()
                        currentUserId = ""
                        currentScreen = "Login"
                    }
                )
            }
            "GradeSelection" -> {
                GradeSelectionScreen(
                    selectedRole = selectedRole,
                    onGradeSelected = { grade ->
                        selectedGrade = grade
                        sessionManager.saveGrade(grade)
                        if (selectedRole.lowercase() in listOf("teacher", "faculty")) {
                            currentScreen = "TeacherDashboard"
                        } else {
                            currentScreen = "Dashboard"
                        }
                    },
                    onBackClick = {
                        currentScreen = "Login"
                    }
                )
            }
            "Registration" -> {
                Box {
                    RegistrationScreen(
                        isOnline = isOnline,
                        role = selectedRole,
                        onBackClick = { currentScreen = "Login" },
                        onSignInClick = {
                            currentScreen = "Login"
                        },
                        onRegisterSuccess = { registeredGrade ->
                            // Show success message and redirect to login
                            android.widget.Toast.makeText(context, "Registration Successful! Please Login.", android.widget.Toast.LENGTH_LONG).show()
                            selectedGrade = registeredGrade
                            currentScreen = "Login"
                        }
                    )
                }
            }
            "Dashboard" -> {
                Box {
                    LaunchedEffect(Unit) {
                        sessionManager.recordLogin()
                        streakCount = sessionManager.getStreakCount()
                    }
                    val currentGrade = selectedGrade ?: "8"
                    DashboardScreen(
                        isOnline = isOnline,
                        showOnlinePill = true,
                        selectedGrade = currentGrade,
                        completedChapters = completedChaptersState,
                        lastAccessedSubject = selectedSubject,
                        lastAccessedChapter = selectedChapter,
                        onChallengeClick = { challenge ->
                            selectedChallenge = challenge
                            currentScreen = "DailyChallenge"
                        },
                        onContinueLearningClick = {
                            lessonPageIndex = 0
                            currentScreen = "Lesson"
                        },
                        onLogoutClick = {
                            clearUserData()
                            sessionManager.logout()
                            currentUserId = ""
                            currentScreen = "Login"
                        },
                        onSubjectsClick = {
                            currentScreen = "Subjects"
                        },
                        onRewardsClick = {
                            currentScreen = "Rewards"
                        },
                        onReportsClick = {
                            currentScreen = "Reports"
                        },
                        onProfileClick = {
                            currentScreen = "Profile"
                        },
                        unlockedAchievements = unlockedAchievements.toList() + earnedBadgesState.flatMap { entry -> 
                            entry.value.keys.map { "${entry.key}: $it" } 
                        },

                        notifications = notifications.filter { 
                            it.targetGrade == currentGrade && 
                            (it.targetUserId == null || it.targetUserId == currentUserId) && 
                            (it.targetRole == null || it.targetRole.equals("student", true))
                        },
                        onBadgeClick = {
                            currentScreen = "Rewards"
                        },
                        onNotificationClick = {
                            // Mark all notifications for this student as read
                            val grade = selectedGrade ?: "8"
                            val userId = currentUserId
                            notifications.indices.forEach { i ->
                                val it = notifications[i]
                                val matchesGrade = it.targetGrade == grade
                                val matchesUser = it.targetUserId == null || it.targetUserId == userId
                                val matchesRole = it.targetRole == null || it.targetRole.equals("student", true)
                                
                                if (matchesGrade && matchesUser && matchesRole && !it.isRead) {
                                    notifications[i] = it.copy(isRead = true)
                                }
                            }
                            currentScreen = "Notifications"
                        },
                        sessionManager = sessionManager,
                        badgeCount = unlockedAchievements.size + earnedBadgesState.values.sumOf { it.size },
                        classRank = run {
                            // Compute rank from real leaderboard data
                            val userId = sessionManager.getUserId()
                            val idx = leaderboardEntries.indexOfFirst { it.id == userId }
                            if (quizAttemptCount == 0 && totalXp == 0) -1 // Brand new user
                            else if (idx >= 0) idx + 1 
                            else {
                                val classSize = leaderboardEntries.size.coerceAtLeast(1)
                                ((classSize * (1.0 - (totalXp.coerceAtMost(5000).toDouble() / 5000.0))) + 1).toInt().coerceIn(1, classSize)
                            }
                        },
                        averageAccuracy = averageAccuracy,
                        totalXp = totalXp,
                        streakCount = streakCount,
                        onChatbotClick = { currentScreen = "Chatbot" },
                        onLeaderboardClick = { currentScreen = "Leaderboard" }
                    )
                }
            }
            "Chatbot" -> {
                ChatbotScreen(
                    onBackClick = {
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    }
                )
            }
            "Notifications" -> {
                val userRole = sessionManager.getSavedRole() ?: "Student"
                val grade = selectedGrade ?: "8"
                val userId = currentUserId

                val filteredNotifications = notifications.filter { 
                    val matchesGrade = it.targetGrade == grade
                    val matchesUser = it.targetUserId == null || it.targetUserId == userId
                    val matchesRole = when {
                        userRole.equals("Teacher", true) || userRole.equals("Faculty", true) -> {
                            it.targetRole != null && (it.targetRole.equals("teacher", true) || it.targetRole.equals("faculty", true))
                        }
                        userRole.equals("Admin", true) || userRole.equals("Administrator", true) -> {
                            (it.targetRole != null && (it.targetRole.equals("admin", true) || it.targetRole.equals("administrator", true))) || it.targetRole == null
                        }
                        else -> { // Student
                            it.targetRole == null || it.targetRole.equals("student", true)
                        }
                    }
                    matchesGrade && matchesUser && matchesRole
                }

                NotificationsScreen(
                    selectedGrade = grade,
                    currentUserId = userId,
                    currentUserRole = userRole,
                    notifications = filteredNotifications,
                    onBackClick = { 
                        currentScreen = when {
                            userRole.equals("Teacher", ignoreCase = true) || userRole.equals("Faculty", ignoreCase = true) -> "TeacherDashboard"
                            userRole.equals("Administrator", ignoreCase = true) || userRole.equals("Admin", ignoreCase = true) -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onNotificationClick = { notification ->
                        // 1. Mark as read
                        val index = notifications.indexOfFirst { it.id == notification.id }
                        if (index != -1) {
                            notifications[index] = notifications[index].copy(isRead = true)
                        }

                        // 2. Navigate based on role and notification type
                        when {
                            userRole.contains("Teacher", true) || userRole.contains("Faculty", true) -> {
                                currentScreen = when (notification.type) {
                                    NotificationType.Attendance -> "Attendance"
                                    NotificationType.Assignment -> "CreateAssignment"
                                    NotificationType.Quiz -> "CreateAssignment" // For teachers, Quiz notifications usually about submissions or setup
                                    NotificationType.Announcement -> "Announcements"
                                    NotificationType.Content -> "TeacherContent"
                                    else -> "TeacherDashboard"
                                }
                            }
                            userRole.contains("Admin", true) || userRole.contains("Administrator", true) -> {
                                currentScreen = when (notification.type) {
                                    NotificationType.Announcement -> "Announcements"
                                    else -> "AdminDashboard"
                                }
                            }
                            else -> { // Student
                                currentScreen = when (notification.type) {
                                    NotificationType.Quiz -> {
                                        if (notification.title.contains("Daily", ignoreCase = true)) {
                                            "DailyChallenge"
                                        } else {
                                            "Dashboard"
                                        }
                                    }
                                    NotificationType.Assignment -> "Assignments"
                                    else -> "Dashboard"
                                }
                            }
                        }
                    }
                )
            }
            "TeacherDashboard" -> {
                Box {
                    LaunchedEffect(selectedGrade) {
                        try {
                            val grade = selectedGrade ?: "8"
                            val analyticsResponse = RetrofitClient.instance.getGradeAnalytics(grade)
                            if (analyticsResponse.isSuccessful) {
                                teacherGradeAnalytics = analyticsResponse.body()?.data
                            }
                            
                            val assignmentsResponse = RetrofitClient.instance.getAssignments(grade)
                            if (assignmentsResponse.isSuccessful) {
                                totalAssignments = assignmentsResponse.body()?.data?.size ?: 0
                            }
                        } catch (e: Exception) {
                            android.util.Log.e("MainScreen", "Failed to fetch teacher data: ${e.message}")
                        }
                    }
                    TeacherDashboardScreen(
                        selectedGrade = selectedGrade ?: "8",
                        sessionManager = sessionManager,
                        notifications = notifications.filter { 
                            val grade = selectedGrade ?: "8"
                            it.targetGrade == grade && 
                            (it.targetUserId == null || it.targetUserId == currentUserId) && 
                            (it.targetRole != null && (it.targetRole.equals("teacher", true) || it.targetRole.equals("faculty", true)))
                        },
                        totalXp = totalXp,
                        averageAccuracy = averageAccuracy,
                        totalAssignments = totalAssignments,
                        gradeAnalytics = teacherGradeAnalytics,
                    onLogoutClick = {
                        sessionManager.logout()
                        clearUserData()
                        currentUserId = ""
                        currentScreen = "RoleSelection"
                    },
                    onProfileClick = { currentScreen = "Profile" },
                    onAnalyticsClick = { currentScreen = "TeacherAnalytics" },
                    onStudentsClick = { currentScreen = "StudentList" },
                    onNeedsAttentionClick = { currentScreen = "StudentListLowPerformers" },
                    onCreateAssignmentClick = { 
                        createAssignmentInitialType = "Task"
                        currentScreen = "CreateAssignment" 
                    },
                    onAssignmentsClick = { 
                        createAssignmentInitialType = "Task"
                        currentScreen = "CreateAssignment" 
                    },
                    onCreateChallengeClick = {
                        createAssignmentInitialType = "Daily Challenge"
                        currentScreen = "CreateAssignment"
                    },
                    onProgressClick = { currentScreen = "ClassProgressDetail" },
                    onAttendanceClick = { currentScreen = "Attendance" },
                    onNotificationClick = { 
                        // Mark all notifications for this teacher as read
                        val grade = selectedGrade ?: "8"
                        val userId = currentUserId
                        notifications.indices.forEach { i ->
                            val it = notifications[i]
                            val matchesGrade = it.targetGrade == grade
                            val matchesUser = it.targetUserId == null || it.targetUserId == userId
                            val matchesRole = it.targetRole != null && (it.targetRole.equals("teacher", true) || it.targetRole.equals("faculty", true))
                            
                            if (matchesGrade && matchesUser && matchesRole && !it.isRead) {
                                notifications[i] = it.copy(isRead = true)
                            }
                        }
                        currentScreen = "Notifications" 
                    },
                    onContentClick = { currentScreen = "TeacherContent" }
                )
            }
        }
            "StudentList" -> {
                StudentsScreen(
                    selectedGrade = selectedGrade ?: "8",
                    onBackClick = { currentScreen = "TeacherDashboard" },
                    onHomeClick = { currentScreen = "TeacherDashboard" },
                    onAnalyticsClick = { currentScreen = "TeacherAnalytics" },
                    onProfileClick = { currentScreen = "Profile" },
                    onStudentClick = { studentDto ->
                        selectedStudent = studentDto
                        currentScreen = "StudentReport"
                    }
                )
            }
            "StudentListLowPerformers" -> {
                StudentsScreen(
                    selectedGrade = selectedGrade ?: "8",
                    initialFilter = "Low Performers",
                    onBackClick = { currentScreen = "TeacherDashboard" },
                    onHomeClick = { currentScreen = "TeacherDashboard" },
                    onAnalyticsClick = { currentScreen = "TeacherAnalytics" },
                    onProfileClick = { currentScreen = "Profile" },
                    onContentClick = { currentScreen = "TeacherContent" },
                    onStudentClick = { studentDto -> 
                        selectedStudent = studentDto
                        currentScreen = "StudentReport"
                    }
                )
            }
            "ClassProgressDetail", "TeacherAnalytics" -> {
                ClassAnalyticsScreen(
                    selectedGrade = selectedGrade ?: "8",
                    onBackClick = { currentScreen = "TeacherDashboard" },
                    onHomeClick = { currentScreen = "TeacherDashboard" },
                    onStudentsClick = { currentScreen = "TeacherStudents" },
                    onContentClick = { currentScreen = "TeacherContent" },
                    onProfileClick = { currentScreen = "Profile" }
                )
            }
            "Announcements" -> {
                AnnouncementsScreen(
                    selectedGrade = selectedGrade ?: "8",
                    onBackClick = { 
                        val role = selectedRole.lowercase()
                        if (role == "administrator" || role == "admin") {
                            currentScreen = "AdminDashboard"
                        } else {
                            currentScreen = "TeacherDashboard" 
                        }
                    },
                    onHomeClick = {
                        val role = selectedRole.lowercase()
                        if (role == "administrator" || role == "admin") {
                            currentScreen = "AdminDashboard"
                        } else {
                            currentScreen = "TeacherDashboard" 
                        }
                    },
                    onUsersClick = { currentScreen = "ManageUsers" },
                    onAnalyticsClick = { 
                        val role = selectedRole.lowercase()
                        if (role == "administrator" || role == "admin") {
                            currentScreen = "SystemAnalytics"
                        } else {
                            currentScreen = "TeacherAnalytics" 
                        }
                    },
                    onSettingsClick = { currentScreen = "Settings" },
                    onAnnouncementSent = { title, message ->
                        addNotification(title, message, NotificationType.Announcement, selectedGrade ?: "8")
                        scope.launch {
                            try {
                                RetrofitClient.instance.createAnnouncement(
                                    AnnouncementRequest(
                                        author_id = currentUserId,
                                        target_grade = selectedGrade ?: "8",
                                        content = "$title: $message"
                                    )
                                )
                            } catch (e: Exception) {
                                Log.e("MainActivity", "Failed to persist announcement", e)
                            }
                        }
                    }
                )
            }
            "Attendance" -> {
                AttendanceScreen(
                    selectedGrade = selectedGrade ?: "8",
                    teacherId = currentUserId,
                    onBackClick = { currentScreen = "TeacherDashboard" },
                    isNotificationsEnabled = isNotificationsEnabled,
                    onAttendanceSubmitted = { title, message, absentStudents ->
                        addNotification(
                            title = title,
                            message = message,
                            type = NotificationType.Attendance,
                            targetGrade = selectedGrade ?: "8",
                            targetRole = "teacher"
                        )
                        absentStudents.forEach { (studentName, studentId) ->
                            addNotification(
                                title = "Attendance Alert: $studentName",
                                message = "You were marked Absent today in Grade ${selectedGrade ?: "8"}.",
                                type = NotificationType.Announcement,
                                targetGrade = selectedGrade ?: "8",
                                targetUserId = studentId
                            )
                        }
                    }
                )
            }
            "AdminDashboard" -> {
                Box {
                    LaunchedEffect(Unit) {
                        try {
                            // 1. Fetch General Stats
                            val statsResponse = RetrofitClient.instance.getAdminStats()
                            if (statsResponse.isSuccessful) {
                                val data = statsResponse.body()?.data
                                if (data != null) {
                                    adminStats = AdminStats(
                                        studentCount = data.studentCount,
                                        teacherCount = data.teacherCount,
                                        avgAccuracy = data.avgAccuracy,
                                        schoolProgress = data.schoolProgress,
                                        quizCompletionRate = data.quizCompletionRate,
                                        dailyActiveUsers = data.dailyActiveUsers,
                                        recentActivities = data.recentActivities.map { dto ->
                                            ActivityItem(title = dto.title, desc = dto.desc, time = dto.time)
                                        }
                                    )
                                }
                            }

                            // 2. Fetch All Users
                            val usersResponse = RetrofitClient.instance.getAdminUsers()
                            if (usersResponse.isSuccessful) {
                                usersResponse.body()?.data?.let { users ->
                                    adminUsers.clear()
                                    adminUsers.addAll(users.map { dto ->
                                        UserData(
                                            id = dto.id,
                                            name = dto.name,
                                            role = dto.role,
                                            details = dto.details,
                                            status = dto.status,
                                            color = if (dto.role == "Teacher") Color(0xFF7E57C2) else Color(0xFF00C853)
                                        )
                                    })
                                }
                            }

                            // 3. Fetch Recent Content
                            val contentResponse = RetrofitClient.instance.getRecentContent()
                            if (contentResponse.isSuccessful) {
                                contentResponse.body()?.data?.let { uploads ->
                                    adminRecentContent.clear()
                                    adminRecentContent.addAll(uploads.map { dto ->
                                        RecentUpload(
                                            title = dto.title,
                                            subject = dto.subject,
                                            type = dto.type,
                                            time = dto.time,
                                            iconRes = R.drawable.ic_assignment,
                                            iconColor = if (dto.type == "Quiz") Color(0xFFAB47BC) else Color(0xFF42A5F5),
                                            bgColor = if (dto.type == "Quiz") Color(0xFFF3E5F5) else Color(0xFFE3F2FD)
                                        )
                                    })
                                }
                            }

                            // 4. Fetch Detailed Analytics
                            val analyticsResponse = RetrofitClient.instance.getDetailedAnalytics()
                            if (analyticsResponse.isSuccessful) {
                                adminDetailedAnalytics = analyticsResponse.body()?.data
                            }

                            // 5. Fetch Attendance Summary
                            val attendanceResponse = RetrofitClient.instance.getAdminAttendanceSummary()
                            if (attendanceResponse.isSuccessful) {
                                adminAttendanceRate = attendanceResponse.body()?.data?.overallRate ?: 0
                            }

                            // 6. Fetch System Notifications
                            val adminNotifResponse = RetrofitClient.instance.getAdminNotifications()
                            if (adminNotifResponse.isSuccessful) {
                                adminNotifResponse.body()?.data?.let { notifs ->
                                    adminSystemNotifications.clear()
                                    adminSystemNotifications.addAll(notifs)
                                }
                            }

                        } catch (e: Exception) {
                            Log.e("MainScreen", "Failed to fetch admin data: ${e.message}")
                        }
                    }
                    AdminDashboardScreen(
                        isOnline = isOnline,
                        notifications = notifications.filter { 
                            val grade = selectedGrade ?: "8"
                            val matchesGrade = it.targetGrade == grade
                            val matchesUser = it.targetUserId == null || it.targetUserId == currentUserId
                            val matchesRole = (it.targetRole != null && (it.targetRole.equals("admin", true) || it.targetRole.equals("administrator", true))) || it.targetRole == null
                            matchesGrade && matchesUser && matchesRole
                        },
                        onNotificationClick = {
                            val grade = selectedGrade ?: "8"
                            val userId = currentUserId
                            notifications.indices.forEach { i ->
                                val it = notifications[i]
                                val matchesGrade = it.targetGrade == grade
                                val matchesUser = it.targetUserId == null || it.targetUserId == userId
                                val matchesRole = (it.targetRole != null && (it.targetRole.equals("admin", true) || it.targetRole.equals("administrator", true))) || it.targetRole == null
                                
                                if (matchesGrade && matchesUser && matchesRole && !it.isRead) {
                                    notifications[i] = it.copy(isRead = true)
                                }
                            }
                            currentScreen = "Notifications"
                        },
                        onProfileClick = {
                            currentScreen = "Profile"
                        },
                        onUsersClick = {
                            currentScreen = "ManageUsers"
                        },
                        onAnnounceClick = {
                            currentScreen = "Announcements"
                        },
                        onAnalyticsClick = {
                            currentScreen = "SystemAnalytics"
                        },
                        onSettingsClick = {
                            currentScreen = "Settings"
                        },
                        onLogoutClick = {
                            clearUserData()
                            sessionManager.logout()
                            currentUserId = ""
                            currentScreen = "Login"
                        },
                        onBackClick = {
                            clearUserData()
                            sessionManager.logout()
                            currentUserId = ""
                            currentScreen = "Login"
                        },
                        adminStats = adminStats,
                        adminName = adminName ?: "Administrator",
                        attendanceRate = adminAttendanceRate,
                        adminNotifications = adminSystemNotifications
                    )
                }
            }
            "ManageUsers" -> {
                ManageUsersScreen(
                    users = adminUsers,
                    onBackClick = { currentScreen = "AdminDashboard" },
                    onHomeClick = { currentScreen = "AdminDashboard" },
                    onAnnounceClick = { currentScreen = "Announcements" },
                    onAnalyticsClick = { currentScreen = "SystemAnalytics" },
                    onSettingsClick = { currentScreen = "Settings" },
                    onAddUserClick = {
                        if (isNotificationsEnabled) {
                            android.widget.Toast.makeText(context, "Opening Add User form...", android.widget.Toast.LENGTH_SHORT).show()
                        }
                    },
                    onCreateUser = { name, email, password, role, details, teacherGrade ->
                        scope.launch {
                            try {
                                val request = AdminCreateUserRequest(
                                    full_name = name.trim(),
                                    email = email.trim(),
                                    password = password.trim(),
                                    role = role.lowercase().trim(),
                                    grade = if (role.equals("Student", true)) details.trim() else teacherGrade.trim(),
                                    subject_expertise = if (role.equals("Teacher", true)) details.trim() else null
                                )
                                val response = RetrofitClient.instance.adminCreateUser(request)
                                if (response.isSuccessful) {
                                    android.widget.Toast.makeText(context, "User created successfully", android.widget.Toast.LENGTH_SHORT).show()
                                    // Refresh user list
                                    val usersResponse = RetrofitClient.instance.getAdminUsers()
                                    if (usersResponse.isSuccessful) {
                                        usersResponse.body()?.data?.let { users ->
                                            adminUsers.clear()
                                            adminUsers.addAll(users.map { dto ->
                                                UserData(
                                                    id = dto.id,
                                                    name = dto.name,
                                                    role = dto.role,
                                                    details = dto.details,
                                                    status = dto.status,
                                                    color = if (dto.role == "Teacher") Color(0xFF7E57C2) else Color(0xFF00C853)
                                                )
                                            })
                                        }
                                    }
                                } else {
                                    val errorMsg = response.errorBody()?.string() ?: "Unknown error"
                                    android.widget.Toast.makeText(context, "Creation failed: $errorMsg", android.widget.Toast.LENGTH_LONG).show()
                                }
                            } catch (e: Exception) {
                                android.util.Log.e("MainActivity", "Error creating user", e)
                                android.widget.Toast.makeText(context, "Network error", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    onApproveUser = { userId ->
                        scope.launch {
                            try {
                                val response = RetrofitClient.instance.approveUser(userId)
                                if (response.isSuccessful) {
                                    val index = adminUsers.indexOfFirst { it.id == userId }
                                    if (index != -1) {
                                        adminUsers[index] = adminUsers[index].copy(status = "active")
                                    }
                                    val approvedRole = adminUsers.find { it.id == userId }?.role?.replaceFirstChar { it.uppercase() } ?: "User"
                                    android.widget.Toast.makeText(context, "$approvedRole approved successfully", android.widget.Toast.LENGTH_SHORT).show()
                                } else {
                                    android.widget.Toast.makeText(context, "Failed to approve: ${response.body()?.message ?: "Error"}", android.widget.Toast.LENGTH_SHORT).show()
                                }
                            } catch (e: Exception) {
                                android.util.Log.e("MainActivity", "Error approving user", e)
                                android.widget.Toast.makeText(context, "Network error", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    onEditUser = { user ->
                        scope.launch {
                            try {
                                val response = RetrofitClient.instance.updateUser(
                                    user.id, 
                                    UpdateUserRequest(
                                        fullName = user.name,
                                        email = user.details.split(" • ").firstOrNull() ?: "", // Fallback
                                        role = user.role,
                                        details = user.details.split(" • ").lastOrNull() ?: ""
                                    )
                                )
                                if (response.isSuccessful) {
                                    android.widget.Toast.makeText(context, "User updated successfully", android.widget.Toast.LENGTH_SHORT).show()
                                } else {
                                    android.widget.Toast.makeText(context, "Update failed: ${response.message()}", android.widget.Toast.LENGTH_SHORT).show()
                                }
                            } catch (e: Exception) {
                                android.widget.Toast.makeText(context, "Network error", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    onDeleteUser = { user ->
                        scope.launch {
                            try {
                                val response = RetrofitClient.instance.deleteUser(user.id)
                                if (response.isSuccessful) {
                                    adminUsers.removeIf { it.id == user.id }
                                    android.widget.Toast.makeText(context, "User deleted successfully", android.widget.Toast.LENGTH_SHORT).show()
                                } else {
                                    android.widget.Toast.makeText(context, "Delete failed: ${response.message()}", android.widget.Toast.LENGTH_SHORT).show()
                                }
                            } catch (e: Exception) {
                                android.widget.Toast.makeText(context, "Network error", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    onUserClick = { user ->
                        scope.launch {
                            try {
                                val response = RetrofitClient.instance.getAdminUserDetail(user.id)
                                if (response.isSuccessful) {
                                    selectedUserDetail = response.body()?.data
                                    showUserDetailDialog = true
                                } else {
                                    android.widget.Toast.makeText(context, "Failed to load details", android.widget.Toast.LENGTH_SHORT).show()
                                }
                            } catch (e: Exception) {
                                android.util.Log.e("MainActivity", "Error fetching user details", e)
                                android.widget.Toast.makeText(context, "Error: ${e.message}", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    showDetailDialog = showUserDetailDialog,
                    selectedUserDetail = selectedUserDetail,
                    onDismissDetail = {
                        showUserDetailDialog = false
                        selectedUserDetail = null
                    }
                )
            }
            "ContentUpload" -> {
                // Keep for Teacher if needed, but remove Admin-specific parameters
                ContentUploadScreen(
                    onBackClick = { 
                        val role = selectedRole.lowercase()
                        if (role == "admin" || role == "administrator") currentScreen = "AdminDashboard"
                        else currentScreen = "TeacherDashboard"
                    },
                    onHomeClick = {
                        val role = selectedRole.lowercase()
                        if (role == "admin" || role == "administrator") currentScreen = "AdminDashboard"
                        else currentScreen = "TeacherDashboard"
                    },
                    onContentUploaded = { title, message, targetGrades ->
                        targetGrades.forEach { grade ->
                            addNotification(title, message, NotificationType.Content, grade)
                        }
                    }
                )
            }
            "SystemAnalytics" -> {
                SystemAnalyticsScreen(
                    analyticsData = adminDetailedAnalytics,
                    onBackClick = { currentScreen = "AdminDashboard" },
                    onHomeClick = { currentScreen = "AdminDashboard" },
                    onUsersClick = { currentScreen = "ManageUsers" },
                    onAnnounceClick = { currentScreen = "Announcements" },
                    onSettingsClick = { currentScreen = "Settings" }
                )
            }
            "Settings" -> {
                SettingsScreen(
                    isOnline = isOnline,
                    showOnlinePill = true,
                    isDarkMode = isDarkMode,
                    onDarkModeChange = onDarkModeChange,
                    isSoundEnabled = isSoundEnabled,
                    onSoundEnabledChange = { isSoundEnabled = it },
                    isNotificationsEnabled = isNotificationsEnabled,
                    onNotificationsEnabledChange = { 
                        isNotificationsEnabled = it
                        sessionManager.setNotificationsEnabled(it)
                    },
                    onBackClick = { 
                        val role = selectedRole.lowercase()
                        if (role == "admin" || role == "administrator") currentScreen = "AdminDashboard"
                        else currentScreen = "Profile"
                    },
                    onHomeClick = { currentScreen = "AdminDashboard" },
                    onUsersClick = { currentScreen = "ManageUsers" },
                    onAnnounceClick = { currentScreen = "Announcements" },
                    onAnalyticsClick = { currentScreen = "SystemAnalytics" },
                    onLogoutClick = {
                        clearUserData()
                        sessionManager.logout()
                        currentUserId = ""
                        currentScreen = "Login"
                    },
                    onPrivacySecurityClick = {
                        currentScreen = "PrivacySecurity"
                    }
                )
            }
            "PrivacySecurity" -> {
                PrivacySecurityScreen(
                    isOnline = isOnline,
                    showOnlinePill = true,
                    onBackClick = {
                        val role = selectedRole.lowercase()
                        if (role == "administrator" || role == "admin") {
                            currentScreen = "AdminDashboard"
                        } else {
                            currentScreen = if (selectedRole.lowercase() in listOf("teacher", "faculty")) "TeacherDashboard" else "Dashboard"
                        }
                    },
                    onDeleteAccountClick = {
                        clearUserData()
                        sessionManager.logout()
                        currentUserId = ""
                        currentScreen = "Login"
                    },
                    sessionManager = sessionManager,
                    role = if (selectedRole == "Administrator") "Admin" else "Student"
                )
            }
            "TeacherStudents" -> {
                StudentsScreen(
                    onBackClick = {
                        currentScreen = "TeacherDashboard"
                    },
                    onHomeClick = {
                        currentScreen = "TeacherDashboard"
                    },
                    onAnalyticsClick = {
                        currentScreen = "ClassAnalytics"
                    },
                    onProfileClick = {
                        currentScreen = "Profile"
                    },
                    onStudentClick = { studentDto ->
                        selectedStudent = studentDto
                        currentScreen = "StudentReport"
                    },
                    selectedGrade = selectedGrade ?: "8",
                    onContentClick = { currentScreen = "TeacherContent" }
                )
            }
            "TeacherContent" -> {
                ContentUploadScreen(
                    onBackClick = { currentScreen = "TeacherDashboard" },
                    onHomeClick = { currentScreen = "TeacherDashboard" },
                    onStudentsClick = { currentScreen = "TeacherStudents" },
                    onAnalyticsClick = { currentScreen = "TeacherAnalytics" },
                    onProfileClick = { currentScreen = "Profile" }
                )
            }
            "StudentReport" -> {
                LaunchedEffect(selectedStudent) {
                    selectedStudent?.id?.let { id ->
                        try {
                            val response = RetrofitClient.instance.getProgress(id)
                            if (response.isSuccessful) {
                                selectedStudentProgress = response.body()?.data
                            }
                        } catch (e: Exception) {
                            Log.e("MainActivity", "Error fetching student progress", e)
                        }
                    }
                }
                StudentReportScreen(
                    studentName = selectedStudent?.name ?: "Student",
                    selectedGrade = selectedGrade ?: "8",
                    progressData = selectedStudentProgress,
                    onBackClick = {
                        currentScreen = "StudentList"
                    }
                )
            }
            "CreateAssignment" -> {
                    CreateAssignmentScreen(
                        userId = currentUserId,
                        selectedGrade = selectedGrade ?: "8",
                        initialType = createAssignmentInitialType,
                        isNotificationsEnabled = isNotificationsEnabled,
                        onBackClick = { currentScreen = "TeacherDashboard" },
                        onAssignmentCreated = { title, desc, subj, chap, due ->
                            addNotification(title, "New assignment: $title", NotificationType.Assignment, selectedGrade ?: "8")
                            totalAssignments += 1
                            scope.launch {
                                try {
                                    RetrofitClient.instance.createAssignment(
                                        AssignmentRequest(
                                            author_id = currentUserId,
                                            grade = selectedGrade ?: "8",
                                            subject = subj,
                                            chapter = chap,
                                            title = title,
                                            description = desc,
                                            due_date = due
                                        )
                                    )
                                } catch (e: Exception) {
                                    Log.e("MainActivity", "Failed to persist assignment", e)
                                }
                            }
                        }
                )
            }
            "ClassAnalytics" -> {
                ClassAnalyticsScreen(
                    onBackClick = {
                        currentScreen = "TeacherDashboard"
                    },
                    selectedGrade = selectedGrade ?: "8",
                    onHomeClick = { currentScreen = "TeacherDashboard" },
                    onStudentsClick = { currentScreen = "TeacherStudents" },
                    onContentClick = { currentScreen = "TeacherContent" },
                    onProfileClick = { currentScreen = "Profile" }
                )
            }
            "Subjects" -> {
                val gradeKey = selectedGrade ?: "8"
                
                // Fetch colors
                val bluePrimary = colorResource(id = R.color.blue_primary)
                val greenPrimary = colorResource(id = R.color.green_primary)
                val purpleAccent = colorResource(id = R.color.purple_accent)
                val orangeAccent = colorResource(id = R.color.orange_accent)

                val subjectsList = if (isOnline && dynamicSubjectsList.isNotEmpty()) {
                    dynamicSubjectsList.map { dto ->
                        val iconRes = when (dto.iconRes) {
                            "ic_calculator" -> R.drawable.ic_calculator
                            "ic_flask" -> R.drawable.ic_flask
                            "ic_book_icon" -> R.drawable.ic_book_icon
                            "ic_globe" -> R.drawable.ic_globe
                            "ic_language" -> R.drawable.ic_language
                            else -> R.drawable.ic_book_icon
                        }
                        
                        val tintColor = try { Color(android.graphics.Color.parseColor(dto.tintColor)) } catch(e: Exception) { Color.Gray }
                        val bgColor = try { Color(android.graphics.Color.parseColor(dto.bgColor)) } catch(e: Exception) { Color.LightGray.copy(alpha = 0.2f) }
                        
                        val completed = completedChaptersState["$gradeKey-${dto.title}"]?.size ?: 0
                        // For dynamic subjects, we might not know total chapters unless we fetch them all or store in DTO
                        // For now use a default or subtitle info if parsed
                        val total = dto.subtitle.filter { it.isDigit() }.toIntOrNull() ?: 1
                        val progress = completed / total.toFloat()
                        
                        SubjectData(
                            dto.title,
                            dto.subtitle,
                            progress,
                            "${(progress * 100).toInt()}% Complete",
                            iconRes,
                            tintColor,
                            bgColor
                        )
                    }
                } else {
                    val gradeSyllabus: Map<String, Int> = (syllabusMap[gradeKey] ?: emptyMap<String, Int>())
                    gradeSyllabus.keys.map { subject ->
                        val completed = completedChaptersState["$gradeKey-$subject"]?.size ?: 0
                        val total = gradeSyllabus[subject] ?: 1
                        val progress = completed / total.toFloat()
                        
                        val iconRes = when (subject) {
                            "Mathematics" -> R.drawable.ic_calculator
                            "Science" -> R.drawable.ic_flask
                            "English" -> R.drawable.ic_book_icon
                            "Social Studies" -> R.drawable.ic_globe
                            "Hindi", "Telugu" -> R.drawable.ic_language
                            else -> R.drawable.ic_book_icon
                        }
                        
                        val tintColor = when (subject) {
                            "Mathematics"  -> bluePrimary
                            "Science"      -> greenPrimary
                            "English"      -> purpleAccent
                            "Social Studies" -> orangeAccent
                            "Hindi"        -> Color.Red
                            "Telugu"       -> bluePrimary
                            else           -> Color.Gray
                        }
                        
                        val bgColor = when (subject) {
                            "Mathematics"  -> Color(0xFFE3F2FD)
                            "Science"      -> Color(0xFFE8F5E9)
                            "English"      -> Color(0xFFF3E5F5)
                            "Social Studies" -> Color(0xFFFFF3E0)
                            "Hindi"        -> Color(0xFFFFEBEE)
                            "Telugu"       -> Color(0xFFE1F5FE)
                            else           -> Color.LightGray.copy(alpha = 0.2f)
                        }

                        SubjectData(
                            subject,
                            "$completed/$total Chapters",
                            progress,
                            "${(progress * 100).toInt()}% Complete",
                            iconRes,
                            tintColor,
                            bgColor
                        )
                    }
                }

                val hasOfflineChapters = downloadedChaptersState["$gradeKey-$selectedSubject"]?.isNotEmpty() ?: false

                SubjectsScreen(
                    isOnline = isOnline,
                    showOnlinePill = !hasOfflineChapters,
                    subjects = subjectsList,
                    onSubjectClick = { subject ->
                        selectedSubject = subject
                        currentScreen = "SubjectChapters"
                    },
                    onHomeClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onSubjectsClick = { },
                    onRewardsClick = { currentScreen = "Rewards" },
                    onReportsClick = { currentScreen = "Reports" },
                    onProfileClick = { currentScreen = "Profile" }
                )
            }
            "SubjectChapters" -> {
                val gradeKey = selectedGrade ?: "8"
                val gradePrefixedSubject = "$gradeKey-$selectedSubject"
                
                val subjectChapters = if (isOnline && dynamicChaptersList.isNotEmpty()) {
                    dynamicChaptersList.map { dto ->
                        val isComp = completedChaptersState[gradePrefixedSubject]?.contains(dto.title) ?: false
                        val isOff = downloadedChaptersState[gradePrefixedSubject]?.contains(dto.title) ?: false
                        ChapterData(
                            id = dto.id,
                            number = dto.number,
                            title = dto.title,
                            lessons = dto.lessons,
                            progress = if (isComp) 1f else 0f,
                            isCompleted = isComp,
                            isOffline = isOff,
                            badge = earnedBadgesState[selectedSubject]?.get(dto.title)
                        )
                    }
                } else {
                    val chapterNames = when (gradeKey) {
                        "8" -> when (selectedSubject) {
                            "Mathematics" -> listOf("Rational Numbers", "Linear Equations in One Variable", "Understanding Quadrilaterals", "Practical Geometry", "Data Handling", "Squares & Square Roots", "Cubes & Cube Roots", "Comparing Quantities", "Algebraic Expressions & Identities", "Visualising Solid Shapes", "Mensuration", "Exponents & Powers", "Direct & Inverse Proportions", "Factorisation", "Introduction to Graphs")
                            "Science" -> listOf("Crop Production & Management", "Microorganisms", "Synthetic Fibres & Plastics", "Metals & Non-Metals", "Coal & Petroleum", "Combustion & Flame", "Conservation of Plants & Animals", "Cell Structure & Functions", "Reproduction in Animals", "Reaching the Age of Adolescence", "Force & Pressure", "Friction", "Sound", "Chemical Effects of Electric Current", "Some Natural Phenomena", "Light", "Stars & the Solar System", "Pollution of Air & Water")
                            "English" -> listOf("The Best Christmas Present in the World", "The Tsunami", "Glimpses of the Past", "Bepin Choudhury's Lapse of Memory", "The Summit Within", "This is Jody's Fawn", "A Visit to Cambridge", "The Short Monsoon Diary", "The Great Stone Face - I", "The Great Stone Face - II")
                            "Social Studies" -> listOf("How, When and Where", "From Trade to Territory", "Ruling the Countryside", "Tribal, Diku and the Vision of a Golden Age", "When People Rebel", "Geography: Resources", "Land, Soil, Water", "Agriculture", "Industries", "Human Resources", "The Indian Constitution", "Understanding Secularism", "Why do we need a Parliament?", "Understanding Laws", "Judiciary", "Understanding Our Criminal Justice System", "Understanding Marginalisation", "Public Facilities")
                            "Hindi" -> listOf("ध्वनि", "लाख की चूड़ियां", "बस की यात्रा", "दीवानों की हस्ती", "चिट्ठियों की अनूठी दुनिया", "भगवान के डाकिए", "क्या निराश हुआ जाए", "यह सबसे कठिन समय नहीं", "कबीर की साखियां", "कामचोर", "जब सिनेमा ने बोलना सीखा", "सुदामा चरित", "अकबरी लोटा", "सूरदास के पद", "पानी की कहानी", "जहां पहिया है", "बाज और साँप", "टोपी")
                            "Telugu" -> listOf("శతక సుధ", "చైతన్యము", "మాతృభూమి", "పల్లెటూరి పిల్లగాడు", "లోభి", "నాగభైరవ")
                            else -> emptyList()
                        }
                        "9" -> when (selectedSubject) {
                            "Mathematics" -> listOf("Number Systems", "Polynomials", "Coordinate Geometry", "Linear Equations in Two Variables", "Introduction to Euclid's Geometry", "Lines and Angles", "Triangles", "Quadrilaterals", "Circles", "Heron's Formula", "Surface Areas and Volumes", "Statistics")
                            "Science" -> listOf("Matter in Our Surroundings", "Is Matter Around Us Pure?", "Atoms and Molecules", "Structure of the Atom", "The Fundamental Unit of Life", "Tissues", "Diversity in Living Organisms", "Motion", "Force and Laws of Motion", "Gravitation", "Work and Energy", "Sound", "Why Do We Fall Ill", "Natural Resources", "Improvement in Food Resources")
                            "English" -> listOf("The Fun They Had", "The Sound of Music", "The Little Girl", "A Truly Beautiful Mind", "The Snake and the Mirror", "My Childhood", "Reach for the Top", "Kathmandu", "If I Were You")
                            "Social Studies" -> listOf("The French Revolution", "Socialism in Europe", "Nazism and the Rise of Hitler", "Forest Society and Colonialism", "Pastoralists in the Modern World", "Size and Location of India", "Physical Features of India", "Drainage", "Climate", "Natural Vegetation and Wildlife", "Population", "What is Democracy? Why Democracy?", "Constitutional Design", "Electoral Politics", "The Story of Village Palampur", "People as Resource", "Poverty as a Challenge")
                            "Hindi" -> listOf("दो बैलों की कथा", "ल्हासा की ओर", "उपभोक्तावाद की संस्कृति", "साँवले सपनों की याद", "प्रेमचंद के फटे जूते", "मेरे बचपन के दिन", "एक कुत्ता और एक मैना", "बच्चे काम पर जा रहे हैं")
                            "Telugu" -> listOf("శివతాండవం", "చైతన్యదీప్తి", "ఉద్యమస్ఫూర్తి", "కవిత్వ పరిమళం", "జానపద కళలు", "జీవన సమరం", "మన పర్యావరణం", "గ్రామీణ వికాసం")
                            else -> emptyList()
                        }
                        "10" -> when (selectedSubject) {
                            "Mathematics" -> listOf("Real Numbers", "Polynomials", "Pair of Linear Equations in Two Variables", "Quadratic Equations", "Arithmetic Progressions", "Triangles", "Coordinate Geometry", "Introduction to Trigonometry", "Some Applications of Trigonometry", "Circles", "Statistics", "Probability", "Areas Related to Circles", "Surface Areas and Volumes")
                            "Science" -> listOf("Chemical Reactions and Equations", "Acids, Bases and Salts", "Metals and Non-metals", "Carbon and its Compounds", "Periodic Classification of Elements", "Life Processes", "Control and Coordination", "How do Organisms Reproduce", "Heredity and Evolution", "Light – Reflection and Refraction", "Human Eye and the Colourful World", "Electricity", "Magnetic Effects of Electric Current", "Sources of Energy", "Our Environment", "Management of Natural Resources")
                            "English" -> listOf("A Letter to God", "Nelson Mandela: Long Walk to Freedom", "Two Stories about Flying", "From the Diary of Anne Frank", "The Hundred Dresses – I", "The Hundred Dresses – II", "Glimpses of India", "Mijbil the Otter", "Madam Rides the Bus", "The Sermon at Benares", "The Proposal", "A Triumph of Surgery", "The Thief's Story")
                            "Social Studies" -> listOf("The Rise of Nationalism in Europe", "Nationalism in India", "The Making of a Global World", "Print Culture and the Modern World", "Resources and Development", "Forest and Wildlife Resources", "Agriculture", "Power Sharing", "Federalism", "Development", "Sectors of the Indian Economy", "Money and Credit")
                            "Hindi" -> listOf("पद", "राम-लक्ष्मण-परशुराम संवाद", "सवैय्या और कवित्त", "आत्मकथ्य", "उत्साह और अट नहीं रही है", "यह दंतुरित मुस्कान और फसल", "छाया मत छूना", "कन्यादान", "संगतकार", "नेताजी का चश्मा")
                            "Telugu" -> listOf("మాతృభావన", "అమరావతి", "జానపదుని జాబు", "ధన్యజీవి", "శతక మధురిమ", "సముద్ర లంఘనం", "మాణిక్య వీణ", "గోరంత దీపాలు", "భిక్ష", "చిత్రగ్రీవం")
                            else -> emptyList()
                        }
                        else -> emptyList()
                    }
                    chapterNames.mapIndexed { index, name ->
                        val isComp = completedChaptersState[gradePrefixedSubject]?.contains(name) ?: false
                        val isOff = downloadedChaptersState[gradePrefixedSubject]?.contains(name) ?: false
                        ChapterData(
                            number = index + 1,
                            title = name,
                            lessons = "2 lessons",
                            progress = if (isComp) 1f else 0f,
                            isCompleted = isComp,
                            isOffline = isOff,
                            badge = earnedBadgesState[selectedSubject]?.get(name)
                        )
                    }
                }

                val completedCount = subjectChapters.count { it.isCompleted }
                val totalCount = subjectChapters.size
                val hasDownloadedChapters = downloadedChaptersState["$gradeKey-$selectedSubject"]?.isNotEmpty() ?: false

                SubjectChaptersScreen(
                    isOnline = isOnline,
                    showOnlinePill = !hasDownloadedChapters,
                    subjectName = selectedSubject,
                    selectedGrade = gradeKey,
                    chapters = subjectChapters,
                    completedCount = completedCount,
                    totalCount = totalCount,
                    onBackClick = { currentScreen = "Subjects" },
                    onChapterClick = { chapter ->
                        if (isOnline || chapter.isOffline) {
                            selectedChapter = chapter.title
                            selectedChapterId = chapter.id
                            lessonPageIndex = 0
                            lessonStartTime = System.currentTimeMillis()
                            currentScreen = "Lesson"
                        }
                    },
                    onHomeClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onSubjectsClick = { currentScreen = "Subjects" },
                    onRewardsClick = { currentScreen = "Rewards" },
                    onReportsClick = { currentScreen = "Reports" },
                    onProfileClick = { currentScreen = "Profile" },
                    onQuizClick = { chapter ->
                        if (isOnline || chapter.isOffline) {
                            selectedChapter = chapter.title
                            selectedChapterId = chapter.id
                            val gradeKey = selectedGrade ?: "8"
                            val pages = getLessonPages(gradeKey, selectedSubject, chapter.title)
                            currentFormulas = pages.firstOrNull()?.formulas ?: emptyList()
                            dailyChallengeQuestions = null
                            currentScreen = "Quiz"
                        }
                    }
                )
            }
            "Lesson" -> {
                val gradeKey = selectedGrade ?: "8"
                var pages = getLessonPages(gradeKey, selectedSubject, selectedChapter)
                currentFormulas = pages.firstOrNull()?.formulas ?: emptyList()
                
                // Match with dynamic chapters to get PDF URLs
                // Use title matching for hardcoded chapters (id == -1)
                val dynamicChapter = dynamicChaptersList.find { 
                    (it.id != -1 && it.id == selectedChapterId) || 
                    (it.id != -1 && it.title.equals(selectedChapter, ignoreCase = true))
                }
                
                if (dynamicChapter != null && !dynamicChapter.pdfUrl.isNullOrEmpty()) {
                    // Always set PDF URL if available
                    val baseUrl = RetrofitClient.BASE_URL.trimEnd('/')
                    val pdfPath = dynamicChapter.pdfUrl.let { if (it.startsWith("/")) it else "/$it" }
                    
                    // Robust encoding for filenames with spaces/special characters
                    val segments = pdfPath.split("/").filter { it.isNotEmpty() }
                    val encodedPath = "/" + segments.joinToString("/") { android.net.Uri.encode(it) }
                    val fullPdfUrl = "$baseUrl$encodedPath"
                    
                    pages = pages.map { page ->
                        page.copy(pdfUrl = fullPdfUrl)
                    }
                }
                
                // Safety check
                val content = if (lessonPageIndex < pages.size) pages[lessonPageIndex] else pages.first()
                
                val isChapterOffline = downloadedChaptersState["$gradeKey-$selectedSubject"]?.contains(selectedChapter) ?: false
                val contentWithOffline = content.copy(isOffline = isChapterOffline)
                val isChapterCompleted = completedChaptersState["$gradeKey-$selectedSubject"]?.contains(selectedChapter) ?: false
                
                LessonScreen(
                    isOnline = isOnline,
                    showOnlinePill = !isChapterOffline,
                    content = contentWithOffline,
                    isCompleted = isChapterCompleted,
                    onBackClick = {
                        // Save study time on exit
                        lessonStartTime?.let { start ->
                            val elapsedMinutes = ((System.currentTimeMillis() - start) / 60000).toInt().coerceAtLeast(1)
                            totalStudyTime += elapsedMinutes
                            scope.launch {
                                val userId = sessionManager.getUserId()
                                if (userId.isNotEmpty() && userId != "-1") {
                                    try { RetrofitClient.instance.saveStudyTime(SaveStudyTimeRequest(userId, elapsedMinutes)) }
                                    catch (e: Exception) { Log.e("MainScreen", "Failed to save study time: ${e.message}") }
                                }
                            }
                        }
                        lessonStartTime = null
                        currentScreen = "SubjectChapters"
                    },
                    onNextClick = {
                        if (lessonPageIndex < pages.size - 1) {
                            lessonPageIndex++
                        }
                    },
                    onPreviousClick = {
                        if (lessonPageIndex > 0) {
                            lessonPageIndex--
                        } else {
                            // Save study time on exit
                            lessonStartTime?.let { start ->
                                val elapsedMinutes = ((System.currentTimeMillis() - start) / 60000).toInt().coerceAtLeast(1)
                                totalStudyTime += elapsedMinutes
                                scope.launch {
                                    val userId = sessionManager.getUserId()
                                    if (userId.isNotEmpty() && userId != "-1") {
                                        try { RetrofitClient.instance.saveStudyTime(SaveStudyTimeRequest(userId, elapsedMinutes)) }
                                        catch (e: Exception) { Log.e("MainScreen", "Failed to save study time: ${e.message}") }
                                    }
                                }
                            }
                            lessonStartTime = null
                            currentScreen = "SubjectChapters"
                        }
                    },
                    onStartActivityClick = {
                        // Save study time on quiz start
                        lessonStartTime?.let { start ->
                            val elapsedMinutes = ((System.currentTimeMillis() - start) / 60000).toInt().coerceAtLeast(1)
                            totalStudyTime += elapsedMinutes
                            scope.launch {
                                val userId = sessionManager.getUserId()
                                if (userId.isNotEmpty() && userId != "-1") {
                                    try { RetrofitClient.instance.saveStudyTime(SaveStudyTimeRequest(userId, elapsedMinutes)) }
                                    catch (e: Exception) { Log.e("MainScreen", "Failed to save study time: ${e.message}") }
                                }
                            }
                        }
                        lessonStartTime = null
                        lessonsCompletedCount++ // Ensure completion counts towards achievements
                        checkAndAwardAchievements()
                        
                        dailyChallengeQuestions = null
                        currentScreen = "Quiz"
                    },
                    onLessonComplete = {
                        // Save study time on complete
                        lessonStartTime?.let { start ->
                            val elapsedMinutes = ((System.currentTimeMillis() - start) / 60000).toInt().coerceAtLeast(1)
                            totalStudyTime += elapsedMinutes
                            scope.launch {
                                val userId = sessionManager.getUserId()
                                if (userId.isNotEmpty() && userId != "-1") {
                                    try { RetrofitClient.instance.saveStudyTime(SaveStudyTimeRequest(userId, elapsedMinutes)) }
                                    catch (e: Exception) { Log.e("MainScreen", "Failed to save study time: ${e.message}") }
                                }
                            }
                        }
                        lessonStartTime = null
                        lessonsCompletedCount++
                        checkAndAwardAchievements()
                        currentScreen = "SubjectChapters"
                    },
                    onPdfClick = { url ->
                        scope.launch {
                            try {
                                if (url.startsWith("asset:")) {
                                    val assetName = url.removePrefix("asset:")
                                    android.widget.Toast.makeText(context, "Opening notes...", android.widget.Toast.LENGTH_SHORT).show()
                                    val file = copyAssetToCache(context, assetName)
                                    if (file != null && file.exists()) {
                                        currentPdfFile = file
                                        currentScreen = "PdfViewer"
                                    } else {
                                        android.widget.Toast.makeText(context, "Could not load offline notes", android.widget.Toast.LENGTH_SHORT).show()
                                    }
                                } else {
                                    // Original Internet logic (keep as fallback)
                                    android.widget.Toast.makeText(context, "Opening PDF...", android.widget.Toast.LENGTH_SHORT).show()
                                    val file = downloadPdf(context, url)
                                    if (file != null && file.exists()) {
                                        currentPdfFile = file
                                        currentScreen = "PdfViewer"
                                    } else {
                                        android.widget.Toast.makeText(context, "Failed to load PDF. Check internet.", android.widget.Toast.LENGTH_LONG).show()
                                    }
                                }
                            } catch (e: Exception) {
                                Log.e("RuralQuestPDF", "Click Error: ${e.message}", e)
                                android.widget.Toast.makeText(context, "Error: ${e.message}", android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                )
            }
            "PdfViewer" -> {
                currentPdfFile?.let { file ->
                    PdfViewerScreen(
                        file = file,
                        onBack = {
                            currentScreen = "Lesson"
                        }
                    )
                }
            }
            "DailyChallenge" -> {
                DailyChallengeScreen(
                    challenge = selectedChallenge,
                    isCompleted = completedChaptersState["${selectedGrade ?: "8"}-General"]?.contains("Daily Challenge") ?: false,
                    onBackClick = {
                        currentScreen = "Dashboard"
                    },
                    onStartChallengeClick = { questions ->
                        dailyChallengeQuestions = questions
                        selectedSubject = "General"
                        selectedChapter = "Daily Challenge"
                        selectedChapterId = -1
                        currentScreen = "Quiz"
                    }
                )
            }
            "Quiz" -> {
                val gradeKey = selectedGrade ?: "8"
                val isChapterOffline = downloadedChaptersState["$gradeKey-$selectedSubject"]?.contains(selectedChapter) ?: false
                QuizScreen(
                    isOnline = isOnline,
                    showOnlinePill = !isChapterOffline,
                    grade = gradeKey,
                    subject = selectedSubject,
                    chapter = selectedChapter,
                    chapterId = selectedChapterId,
                    studentName = sessionManager.getFullName() ?: "Student",
                    formulas = currentFormulas,
                    onBackClick = {
                        if (selectedSubject == "General" && selectedChapter == "Daily Challenge") {
                            dailyChallengeQuestions = null
                            currentScreen = "DailyChallenge"
                        } else {
                            currentScreen = "SubjectChapters"
                        }
                    },
                    onClaimRewards = { accuracy ->
                        // Determine badge based on accuracy
                        val badge = when {
                            accuracy == 100 -> "Gold"
                            accuracy >= 80 -> "Silver"
                            accuracy >= 60 -> "Bronze"
                            else -> null
                        }
                        
                        if (badge != null) {
                            val currentSubjectBadges = earnedBadgesState[selectedSubject]?.toMutableMap() ?: mutableMapOf()
                            currentSubjectBadges[selectedChapter] = badge
                            earnedBadgesState[selectedSubject] = currentSubjectBadges
                            
                            // Increment achievement counters
                            if (accuracy == 100) perfectQuizzesCount++
                            if (accuracy >= 80) highAccuracyQuizzesCount++
                        }
                        lastEarnedBadge = badge

                        // Store XP and accuracy for PostQuizRewards display
                        val xpEarned = (accuracy * 5 * 20) / 100
                        lastXpEarned = xpEarned
                        lastQuizAccuracy = accuracy

                        // Update completion state
                        val gradePrefixedSubject = "$gradeKey-$selectedSubject"
                        val currentSet = completedChaptersState[gradePrefixedSubject]?.toMutableSet() ?: mutableSetOf()
                        currentSet.add(selectedChapter)
                        completedChaptersState[gradePrefixedSubject] = currentSet

                        // Check for global achievements
                        checkAndAwardAchievements()

                        // ── Save progress to backend ─────────────────────────
                        val userId = sessionManager.getUserId()
                        if (userId.isNotEmpty() && userId != "-1") {
                            scope.launch {
                                try {
                                    val isChapterOffline = downloadedChaptersState["$gradeKey-$selectedSubject"]?.contains(selectedChapter) ?: false
                                    RetrofitClient.instance.saveProgress(
                                        SaveProgressRequest(
                                            userId = userId,
                                            grade = gradeKey,
                                            subject = selectedSubject,
                                            chapter = selectedChapter,
                                            score = accuracy,
                                            badge = badge,
                                            xp = xpEarned,
                                            isOffline = !isOnline || isChapterOffline
                                        )
                                    )
                                    // Update local state from response if needed, 
                                    // or just update local XP/Accuracy based on current quiz
                                    totalXp += xpEarned
                                    sessionManager.addDailyXp(xpEarned)
                                    quizAttemptCount++
                                    totalAccuracySum += accuracy
                                    averageAccuracy = if (quizAttemptCount > 0) totalAccuracySum / quizAttemptCount else accuracy
                                } catch (e: Exception) {
                                    Log.e("MainScreen", "Failed to save progress: ${e.message}")
                                    // Even if network fails, track XP locally for the graph
                                    sessionManager.addDailyXp(xpEarned)
                                    totalXp += xpEarned
                                }
                            }
                        }

                        dailyChallengeQuestions = null
                        currentScreen = "PostQuizRewards"
                    },
                    customQuestions = dailyChallengeQuestions
                )
            }
            "PostQuizRewards" -> {
                PostQuizRewardsScreen(
                    isDarkMode = isDarkMode,
                    badgeName = lastEarnedBadge,
                    onBackClick = {
                        currentScreen = "Quiz"
                    },
                    onContinueClick = {
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onLeaderboardClick = {
                        currentScreen = "Leaderboard"
                    },
                    onHomeClick = {
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onSubjectsClick = {
                        currentScreen = "Subjects"
                    },
                    onRewardsClick = {
                        currentScreen = "Rewards" // Goes to Achievements
                    },
                    onReportsClick = {
                        currentScreen = "Reports"
                    },
                    onProfileClick = {
                        currentScreen = "Profile"
                    },
                    totalXp = totalXp,
                    streakCount = streakCount,
                    xpEarned = lastXpEarned,
                    accuracy = lastQuizAccuracy
                )
            }
            "Rewards" -> {
                    RewardsScreen(
                        isOnline = isOnline,
                        showOnlinePill = true,
                        streakCount = streakCount,
                        unlockedAchievements = unlockedAchievements.toList(),
                        earnedSubjectBadges = earnedBadgesState.toMap(),
                        onBackClick = { 
                            currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                                "faculty", "teacher" -> "TeacherDashboard"
                                "admin", "administrator" -> "AdminDashboard"
                                else -> "Dashboard"
                            }
                        },
                        onHomeClick = { 
                            currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                                "faculty", "teacher" -> "TeacherDashboard"
                                "admin", "administrator" -> "AdminDashboard"
                                else -> "Dashboard"
                            }
                        },
                        onSubjectsClick = { 
                            currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                                "faculty", "teacher" -> "TeacherStudents"
                                "admin", "administrator" -> "ManageUsers"
                                else -> "Subjects"
                            }
                        },
                        onRewardsClick = { 
                            currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                                "faculty", "teacher" -> "TeacherAnalytics"
                                "admin", "administrator" -> "Announcements"
                                else -> "Rewards"
                            }
                        },
                        onReportsClick = { 
                            currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                                "faculty", "teacher" -> "TeacherContent"
                                "admin", "administrator" -> "SystemAnalytics"
                                else -> "Reports"
                            }
                        },
                        onProfileClick = { 
                            currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                                "faculty", "teacher" -> "Profile"
                                "admin", "administrator" -> "Settings"
                                else -> "Profile"
                            }
                        },
                        sessionManager = sessionManager
                    )
            }
            "Profile" -> {
                if (selectedRole.lowercase() in listOf("teacher", "faculty")) {
                    TeacherProfileScreen(
                        isDarkMode = isDarkMode,
                        onDarkModeChange = onDarkModeChange,
                        sessionManager = sessionManager,
                        onBackClick = { currentScreen = "TeacherDashboard" },
                        onHomeClick = { currentScreen = "TeacherDashboard" },
                        onStudentsClick = { currentScreen = "TeacherStudents" },
                        onAnalyticsClick = { currentScreen = "TeacherAnalytics" },
                        onContentClick = { currentScreen = "TeacherContent" },
                        onPrivacyClick = { currentScreen = "PrivacySecurity" },
                        onLogoutClick = {
                            clearUserData()
                            sessionManager.logout()
                            currentUserId = ""
                            currentScreen = "Login"
                        },
                        onDeleteAccountClick = {
                            clearUserData()
                            sessionManager.logout()
                            currentUserId = ""
                            currentScreen = "Login"
                        },
                        isNotificationsEnabled = isNotificationsEnabled,
                        onNotificationsEnabledChange = { 
                            isNotificationsEnabled = it
                            sessionManager.setNotificationsEnabled(it)
                        },
                        isSoundEnabled = isSoundEnabled,
                        onSoundEnabledChange = {
                            isSoundEnabled = it
                            sessionManager.setSoundEnabled(it)
                        }
                    )
                } else {
                    ProfileScreen(
                        isDarkMode = isDarkMode,
                        onDarkModeChange = onDarkModeChange,
                        isOnline = isOnline,
                        showOnlinePill = true,
                        selectedGrade = selectedGrade ?: "8",
                        completedChapters = completedChaptersState,
                        unlockedAchievements = unlockedAchievements.toList(),
                        totalXp = totalXp,
                        streakCount = streakCount,
                        sessionManager = sessionManager,
                        onBackClick = { 
                            currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                                "faculty", "teacher" -> "TeacherDashboard"
                                "admin", "administrator" -> "AdminDashboard"
                                else -> "Dashboard"
                            }
                        },
                        onHomeClick = { 
                            currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                                "faculty", "teacher" -> "TeacherDashboard"
                                "admin", "administrator" -> "AdminDashboard"
                                else -> "Dashboard"
                            }
                        },
                        onSubjectsClick = { currentScreen = "Subjects" },
                        onRewardsClick = { currentScreen = "Rewards" },
                        onReportsClick = { currentScreen = "Reports" },
                        onHelpSupportClick = { currentScreen = "HelpSupport" },
                        onChangePasswordClick = { currentPwd, newPwd ->
                            scope.launch {
                                try {
                                    val email = sessionManager.getEmail() ?: ""
                                    val response = RetrofitClient.instance.changePassword(
                                        com.example.ruralquest.api.ChangePasswordRequest(email, currentPwd, newPwd)
                                    )
                                    if (response.isSuccessful) {
                                        android.widget.Toast.makeText(context, response.body()?.message ?: "Password updated successfully!", android.widget.Toast.LENGTH_SHORT).show()
                                    } else {
                                        val errorBody = response.errorBody()?.string()
                                        val errorMsg = try {
                                            val json = com.google.gson.JsonParser.parseString(errorBody).asJsonObject
                                            json.get("message").asString
                                        } catch (e: Exception) {
                                            null
                                        } ?: "Failed to update password (${response.code()})"
                                        
                                        android.widget.Toast.makeText(context, errorMsg, android.widget.Toast.LENGTH_SHORT).show()
                                    }
                                } catch (e: Exception) {
                                    android.widget.Toast.makeText(context, "Error: ${e.message}", android.widget.Toast.LENGTH_SHORT).show()
                                }
                            }
                        },
                        onLogoutClick = {
                            clearUserData()
                            sessionManager.logout()
                            currentUserId = ""
                            currentScreen = "Login"
                        },
                        isNotificationsEnabled = isNotificationsEnabled,
                        onNotificationsEnabledChange = { 
                            isNotificationsEnabled = it
                            sessionManager.setNotificationsEnabled(it)
                        }
                    )
                }
            }
            "EditProfile" -> {
                EditProfileScreen(
                    sessionManager = sessionManager,
                    onBackClick = { currentScreen = "Profile" },
                    onSaveSuccess = { newName, newSchool, newGrade ->
                        selectedGrade = newGrade // Update local state for immediate reflected changes
                        currentScreen = "Profile"
                    }
                )
            }
            "HelpSupport" -> {
                HelpSupportScreen(
                    onBackClick = { currentScreen = "Profile" },
                    onItemClick = { title ->
                        selectedDetailTitle = title
                        currentScreen = "ProfileDetail"
                    }
                )
            }
            "ProfileDetail" -> {
                ProfileDetailContentScreen(
                    title = selectedDetailTitle,
                    onBackClick = { currentScreen = "Profile" }
                )
            }
            "Reports" -> {
                ReportsScreen(
                    isOnline = isOnline,
                    showOnlinePill = true,
                    selectedGrade = selectedGrade ?: "8",
                    completedChapters = completedChaptersState,
                    onBackClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onHomeClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onSubjectsClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherStudents"
                            "admin", "administrator" -> "ManageUsers"
                            else -> "Subjects"
                        }
                    },
                    onRewardsClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherAnalytics"
                            "admin", "administrator" -> "Announcements"
                            else -> "Rewards"
                        }
                    },
                    onReportsClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherContent"
                            "admin", "administrator" -> "SystemAnalytics"
                            else -> "Reports"
                        }
                    },
                    onProfileClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "Profile"
                            "admin", "administrator" -> "Settings"
                            else -> "Profile"
                        }
                    },
                    sessionManager = sessionManager,
                    weeklyXp = weeklyXp,
                    averageAccuracy = averageAccuracy,
                    totalStudyTime = totalStudyTime,
                    weeklyXpDays = weeklyXpDays
                )
            }
            "Leaderboard" -> {
                LeaderboardScreen(
                    isOnline = isOnline,
                    showOnlinePill = true,
                    onBackClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onHomeClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherDashboard"
                            "admin", "administrator" -> "AdminDashboard"
                            else -> "Dashboard"
                        }
                    },
                    onSubjectsClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherStudents"
                            "admin", "administrator" -> "ManageUsers"
                            else -> "Subjects"
                        }
                    },
                    onRewardsClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherAnalytics"
                            "admin", "administrator" -> "Announcements"
                            else -> "Rewards"
                        }
                    },
                    onReportsClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "TeacherContent"
                            "admin", "administrator" -> "SystemAnalytics"
                            else -> "Reports"
                        }
                    },
                    onProfileClick = { 
                        currentScreen = when (sessionManager.getSavedRole().lowercase()) {
                            "faculty", "teacher" -> "Profile"
                            "admin", "administrator" -> "Settings"
                            else -> "Profile"
                        }
                    },
                    sessionManager = sessionManager,
                    totalXp = totalXp,
                    classRank = run {
                        val userId = sessionManager.getUserId()
                        val idx = leaderboardEntries.indexOfFirst { it.id == userId }
                        if (idx >= 0) idx + 1 else 1
                    },
                    leaderboardData = leaderboardEntries.toList()
                )
            }
        }
    }

    // Achievement Overlay
    newlyUnlockedAchievement?.let { achievement ->
        AchievementUnlockedDialog(
            achievementName = achievement,
            onDismiss = { newlyUnlockedAchievement = null }
        )
    }
}

fun getLessonPages(grade: String, subject: String, chapter: String): List<LessonContent> {
    return LessonProvider.getPages(grade, subject, chapter)
}

@Composable
fun PdfViewerScreen(file: File, onBack: () -> Unit) {
    var errorMsg by remember(file) { mutableStateOf<String?>(null) }
    val renderer = remember(file) {
        try {
            if (file == null || !file.exists()) {
                val msg = if (file == null) "File is null" else "File does not exist at ${file.absolutePath}"
                Log.e("RuralQuestPDF", "Renderer Error: $msg")
                errorMsg = msg
                null
            } else {
                Log.d("RuralQuestPDF", "Opening PDF: ${file.absolutePath}, size: ${file.length()} bytes")
                val pfd = android.os.ParcelFileDescriptor.open(file, android.os.ParcelFileDescriptor.MODE_READ_ONLY)
                PdfRenderer(pfd)
            }
        } catch (e: Exception) {
            val msg = e.message ?: "Unknown error"
            Log.e("RuralQuestPDF", "Renderer Error: $msg", e)
            errorMsg = msg
            null
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_back),
                    contentDescription = "Back",
                    tint = colorResource(id = R.color.blue_primary),
                    modifier = Modifier.size(24.dp)
                )
            }
            Text(
                text = "Study Material",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(id = R.color.blue_primary),
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        if (renderer == null) {
            Box(Modifier.fillMaxSize().padding(16.dp).background(Color(0xFFFFEBEE)), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                    Icon(painter = painterResource(id = R.drawable.ic_offline), contentDescription = null, tint = Color.Red, modifier = Modifier.size(64.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("PDF LOAD FAILED", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.Red)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("The file could not be opened.", fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "ERROR: ${errorMsg ?: "Unknown Renderer Failure"}",
                        fontSize = 14.sp,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.background(Color.White.copy(alpha = 0.5f)).padding(8.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                    ) {
                        Text("TRY GOING BACK", color = Color.White)
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5F5F5)),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(count = renderer.pageCount) { index ->
                    PdfPageItem(renderer, index)
                }
            }
        }
    }
}

@Composable
fun PdfPageItem(renderer: PdfRenderer, index: Int) {
    val bitmap = remember(index) {
        val page = renderer.openPage(index)
        // Adjust bitmap resolution for better quality/performance balance
        val b = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
        b.eraseColor(AndroidColor.WHITE)
        page.render(b, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
        page.close()
        b
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = "PDF Page ${index + 1}",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
    }
}


@Composable
fun NoInternetOverlay(onRetry: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable(enabled = false) {}, // Block clicks to background
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(colorResource(id = R.color.red_primary).copy(alpha = 0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_offline),
                        contentDescription = null,
                        tint = colorResource(id = R.color.red_primary),
                        modifier = Modifier.size(40.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "No Internet Connection",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.red_primary),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "This chapter requires an internet connection to load. Please check your network and try again.",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = onRetry,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(id = R.color.red_primary)
                    )
                ) {
                    Text(
                        text = "Close",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

suspend fun downloadPdf(context: android.content.Context, urlString: String): File? = withContext(Dispatchers.IO) {
    var connection: HttpURLConnection? = null
    try {
        Log.d("RuralQuestPDF", "Target URL: $urlString")
        val url = URL(urlString)
        connection = url.openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        connection.setRequestProperty("Connection", "close")
        connection.connectTimeout = 8000
        connection.readTimeout = 8000
        connection.connect()

        val responseCode = connection.responseCode
        Log.d("RuralQuestPDF", "Server Response Code: $responseCode")
        
        if (responseCode != HttpURLConnection.HTTP_OK) {
            Log.e("RuralQuestPDF", "Server error: $responseCode")
            return@withContext null
        }

        val pdfDir = File(context.cacheDir, "pdfs")
        if (!pdfDir.exists()) {
            pdfDir.mkdirs()
        }

        val fileName = urlString.substringAfterLast("/")
        val file = File(pdfDir, fileName)
        
        connection.inputStream.use { input ->
            FileOutputStream(file).use { output ->
                input.copyTo(output)
            }
        }
        
        Log.d("RuralQuestPDF", "Download complete: ${file.length()} bytes")
        file
    } catch (e: Exception) {
        Log.e("RuralQuestPDF", "Download Failed: ${e.message}", e)
        null
    } finally {
        connection?.disconnect()
    }
}

suspend fun copyAssetToCache(context: android.content.Context, assetName: String): File? = withContext(Dispatchers.IO) {
    try {
        val pdfDir = File(context.cacheDir, "pdfs")
        if (!pdfDir.exists()) pdfDir.mkdirs()

        val file = File(pdfDir, assetName)
        
        // Log info for debugging
        Log.d("RuralQuestPDF", "Attempting to copy asset: $assetName to ${file.absolutePath}")
        
        context.assets.open(assetName).use { input ->
            FileOutputStream(file).use { output ->
                input.copyTo(output)
            }
        }
        
        if (file.exists() && file.length() > 0) {
            Log.d("RuralQuestPDF", "Asset copied successfully. Size: ${file.length()} bytes")
            file
        } else {
            Log.e("RuralQuestPDF", "Asset copy resulted in empty or missing file")
            null
        }
    } catch (e: Exception) {
        Log.e("RuralQuestPDF", "Asset Copy Failed: ${e.message}", e)
        null
    }
}
