package com.example.ruralquest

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
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.api.*
import android.util.Log
import androidx.activity.compose.BackHandler

@Composable
fun ProfileScreen(
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    selectedGrade: String = "8",
    completedChapters: Map<String, Set<String>> = emptyMap(),
    onLogoutClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},

    onChangePasswordClick: (String, String) -> Unit = { _, _ -> },
    onHelpSupportClick: () -> Unit = {},
    unlockedAchievements: List<String> = emptyList(),
    totalXp: Int = 0,
    streakCount: Int = 0,
    sessionManager: SessionManager? = null,
    isDarkMode: Boolean = false,
    onDarkModeChange: (Boolean) -> Unit = {},
    isNotificationsEnabled: Boolean = true,
    onNotificationsEnabledChange: (Boolean) -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    val studentName = sessionManager?.getFullName() ?: "Student"
    val schoolName = sessionManager?.getSchoolName() ?: "Rural School"
    val studentGrade = sessionManager?.getSavedGrade() ?: selectedGrade

    var showChangePasswordDialog by remember { mutableStateOf(false) }
    
    // Internal state for live updates
    var completedChaptersState by remember { mutableStateOf(completedChapters) }
    var unlockedAchievementsState by remember { mutableStateOf(unlockedAchievements) }
    var totalXpState by remember { mutableStateOf(totalXp) }
    var isRefreshing by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    LaunchedEffect(isOnline) {
        if (isOnline && sessionManager != null) {
            isRefreshing = true
            try {
                val userId = sessionManager.getUserId() ?: ""
                val response = RetrofitClient.instance.getProgress(userId)
                if (response.isSuccessful) {
                    val progressBody = response.body()
                    progressBody?.data?.let { progressData ->
                        // Convert Map<String, List<String>> to Map<String, Set<String>>
                        val updatedMap = progressData.completedChapters.mapValues { it.value.toSet() }
                        completedChaptersState = updatedMap
                        
                        // Flatten earned badges to List<String>
                        val achievements = mutableListOf<String>()
                        progressData.earnedBadges.values.forEach { chapterMap ->
                            chapterMap.values.forEach { badge ->
                                if (badge.isNotEmpty()) achievements.add(badge)
                            }
                        }
                        unlockedAchievementsState = achievements
                        totalXpState = progressData.totalXp
                    }
                }
            } catch (e: Exception) {
                Log.e("ProfileScreen", "Failed to fetch progress: ${e.message}")
            } finally {
                isRefreshing = false
            }
        }
    }

    Scaffold(
        topBar = {
            ProfileHeader(isOnline, showOnlinePill, onBackClick)
        },
        bottomBar = {
            DashboardBottomNavigation(
                currentScreen = "Profile",
                onHomeClick = onHomeClick,
                onSubjectsClick = onSubjectsClick,
                onRewardsClick = onRewardsClick,
                onReportsClick = onReportsClick,
                onProfileClick = { }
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
                            colorResource(id = R.color.purple_light_bg).copy(alpha = 0.4f)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            // User Info Card
            val studentId = sessionManager?.getUserId() ?: "VQ-2026001"
            UserProfileCard(
                name = studentName,
                userId = studentId,
                school = schoolName,
                selectedGrade = studentGrade,
                completedChapters = completedChaptersState,
                unlockedAchievements = unlockedAchievementsState,
                streakCount = streakCount
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Settings/Actions List
            ProfileActionsList(
                isDarkMode = isDarkMode,
                onDarkModeChange = onDarkModeChange,
                isNotificationsEnabled = isNotificationsEnabled,
                onNotificationsEnabledChange = onNotificationsEnabledChange,
                onChangePasswordClick = { showChangePasswordDialog = true },
                onHelpSupportClick = onHelpSupportClick,
                onLogoutClick = onLogoutClick
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Recent Badges

            
            Spacer(modifier = Modifier.height(32.dp))
        }

        if (showChangePasswordDialog) {
            ProfileChangePasswordDialog(
                onDismiss = { showChangePasswordDialog = false },
                onConfirm = { current: String, new: String ->
                    onChangePasswordClick(current, new)
                    showChangePasswordDialog = false
                }
            )
        }
    }
}

@Composable
fun UserProfileCard(
    name: String,
    userId: String,
    school: String,
    selectedGrade: String,
    completedChapters: Map<String, Set<String>>,
    unlockedAchievements: List<String>,
    streakCount: Int
) {
    val initials = name.split(" ").filter { it.isNotEmpty() }.take(2).map { it.take(1) }.joinToString("")
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Picture
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(colorResource(id = R.color.blue_primary), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initials,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Grade $selectedGrade • $school",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                color = colorResource(id = R.color.blue_primary).copy(alpha = 0.1f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "ID: ${userId.ifBlank { "VQ-2026001" }}",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.blue_primary)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
            Spacer(modifier = Modifier.height(24.dp))

            val totalLessons = completedChapters.entries
                .filter { it.key.startsWith("$selectedGrade-") }
                .sumOf { it.value.size }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                QuickStatItem(R.drawable.ic_fire, Color(0xFFFF9800), streakCount.toString(), "Day Streak")
                if (unlockedAchievements.isNotEmpty()) {
                    QuickStatItem(R.drawable.ic_medal, Color(0xFF9C27B0), unlockedAchievements.size.toString(), "Badges")
                }
                QuickStatItem(R.drawable.ic_book_icon, Color(0xFF2196F3), totalLessons.toString(), "Lessons")
            }
        }
    }
}

@Composable
fun QuickStatItem(iconRes: Int, iconColor: Color, value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Text(
            text = label,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

@Composable
fun LevelProgressCard(selectedGrade: String, completedChapters: Map<String, Set<String>>, totalXp: Int) {
    val maxXp = 3000
    val progress = (totalXp.toFloat() / maxXp).coerceAtMost(1f)
    val level = 1 + (totalXp / 500) // Adjusted level logic

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(colorResource(id = R.color.green_primary), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = level.toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
            
            Spacer(modifier = Modifier.width(20.dp))
            
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Level $level",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${String.format("%,d", totalXp)} / ${String.format("%,d", maxXp)} XP",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = colorResource(id = R.color.green_primary),
                    trackColor = colorResource(id = R.color.green_primary).copy(alpha = 0.1f),
                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                )
                Spacer(modifier = Modifier.height(4.dp))
                val nextLevelXp = (level + 1) * 1000 // Simple approximation
                val xpRemaining = (maxXp - totalXp).coerceAtLeast(0)
                Text(
                    text = "$xpRemaining XP up to Next Milestone",
                    fontSize = 11.sp,
                    color = colorResource(id = R.color.text_grey).copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
fun RecentBadgesSection(unlockedAchievements: List<String>, onViewAllClick: () -> Unit = {}) {
    val achievementMapper = mapOf(
        "Quick Learner" to (R.drawable.ic_star_outline to colorResource(id = R.color.badge_gold_icon)),
        "Quiz Master" to (R.drawable.ic_trophy to colorResource(id = R.color.badge_gold_icon)),
        "Perfect Score" to (R.drawable.ic_target to colorResource(id = R.color.online_green_text)),
        "Bookworm" to (R.drawable.ic_book_icon to Color(0xFF81C784)),
        "7 Day Streak" to (R.drawable.ic_fire to colorResource(id = R.color.streak_fire)),
        "Math Genius" to (R.drawable.ic_brain to Color(0xFFEC407A)),
        "Science Explorer" to (R.drawable.ic_flask to Color(0xFF42A5F5)),
        "Grammar King" to (R.drawable.ic_graduation_cap to Color(0xFF66BB6A)),
        "History Buff" to (R.drawable.ic_globe to Color(0xFF8D6E63))
    )
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Badges",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "View All",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.green_primary),
                    modifier = Modifier.clickable { onViewAllClick() }
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (unlockedAchievements.isEmpty()) {
                    Text(
                        text = "No badges earned yet. Keep learning!",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                } else {
                    unlockedAchievements.take(4).forEach { badge ->
                        val info = achievementMapper[badge] ?: (R.drawable.ic_trophy to Color.Gray)
                        SmallBadgeItem(info.first, info.second, badge, onViewAllClick)
                    }
                }
            }
        }
    }
}

@Composable
fun SmallBadgeItem(iconRes: Int, color: Color, label: String, onClick: () -> Unit = {}) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(color.copy(alpha = 0.1f), CircleShape)
                .border(1.dp, color.copy(alpha = 0.2f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            fontSize = 10.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
            modifier = Modifier.width(60.dp)
        )
    }
}

@Composable
fun ProfileActionsList(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    isNotificationsEnabled: Boolean,
    onNotificationsEnabledChange: (Boolean) -> Unit,
    onChangePasswordClick: () -> Unit,
    onHelpSupportClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Column {
        ProfileActionButton(R.drawable.ic_lock, colorResource(id = R.color.blue_primary), Color(0xFFE8EAF6), "Change Password", onClick = onChangePasswordClick)
        Spacer(modifier = Modifier.height(12.dp))
        
        // Notifications Toggle
        Card(
            modifier = Modifier.fillMaxWidth().height(64.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(40.dp).background(Color(0xFFE1F5FE), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_notification),
                        contentDescription = null,
                        tint = Color(0xFF0288D1),
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "Notifications",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = isNotificationsEnabled,
                    onCheckedChange = onNotificationsEnabledChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = colorResource(id = R.color.green_primary)
                    )
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        
        // Add Dark Mode Toggle here
        Card(
            modifier = Modifier.fillMaxWidth().height(64.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(40.dp).background(Color(0xFFECEFF1), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_moon),
                        contentDescription = null,
                        tint = Color(0xFF455A64),
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "Dark Mode",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = isDarkMode,
                    onCheckedChange = onDarkModeChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = colorResource(id = R.color.green_primary)
                    )
                )
            }
        }
        

        Spacer(modifier = Modifier.height(12.dp))
        ProfileActionButton(
            iconRes = R.drawable.ic_cancel_circle, // Placeholder for logout
            iconTint = Color(0xFFF44336),
            bgColor = Color(0xFFFFEBEE),
            label = "Log Out",
            isLogout = true,
            onClick = onLogoutClick
        )
    }
}

@Composable
fun ProfileActionButton(iconRes: Int, iconTint: Color, bgColor: Color, label: String, isLogout: Boolean = false, onClick: () -> Unit = {}) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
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
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = label,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = if (isLogout) Color(0xFFD32F2F) else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = Color.LightGray,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun ProfileHeader(isOnline: Boolean, showOnlinePill: Boolean, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onSurface
            )
        }

        Text(
            text = "Profile",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f).padding(start = 4.dp)
        )

        if (showOnlinePill) {
            OnlineStatusPill(isOnline = isOnline)
            Spacer(modifier = Modifier.width(8.dp))
        }
    }
}

@Preview
@Composable
fun ProfilePreview() {
    ProfileScreen()
}

@Composable
fun ProfileChangePasswordDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var currentPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showCurrentPassword by remember { mutableStateOf(false) }
    var showNewPassword by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val context = androidx.compose.ui.platform.LocalContext.current

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(Color(0xFFE8EAF6), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_lock),
                        contentDescription = null,
                        tint = colorResource(id = R.color.blue_primary),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Change Password",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(
                    value = currentPassword,
                    onValueChange = { currentPassword = it; errorMessage = null },
                    label = { Text("Current Password") },
                    singleLine = true,
                    visualTransformation = if (showCurrentPassword) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { showCurrentPassword = !showCurrentPassword }) {
                            Icon(
                                painter = painterResource(
                                    id = if (showCurrentPassword) R.drawable.ic_visibility_off else R.drawable.ic_visibility
                                ),
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = newPassword,
                    onValueChange = { newPassword = it; errorMessage = null },
                    label = { Text("New Password") },
                    singleLine = true,
                    visualTransformation = if (showNewPassword) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { showNewPassword = !showNewPassword }) {
                            Icon(
                                painter = painterResource(
                                    id = if (showNewPassword) R.drawable.ic_visibility_off else R.drawable.ic_visibility
                                ),
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it; errorMessage = null },
                    label = { Text("Confirm New Password") },
                    singleLine = true,
                    visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = Color.Red,
                        fontSize = 12.sp
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    when {
                        currentPassword.isBlank() -> errorMessage = "Enter current password"
                        newPassword.length < 6 -> errorMessage = "Password must be at least 6 characters"
                        newPassword != confirmPassword -> errorMessage = "Passwords don't match"
                        else -> {
                            onConfirm(currentPassword, newPassword)
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.green_primary)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Update", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color.Gray)
            }
        }
    )
}
