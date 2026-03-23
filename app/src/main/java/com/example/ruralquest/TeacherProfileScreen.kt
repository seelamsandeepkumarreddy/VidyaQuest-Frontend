package com.example.ruralquest

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape

import androidx.compose.foundation.verticalScroll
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

@Composable

fun TeacherProfileScreen(
    isDarkMode: Boolean = false,
    onDarkModeChange: (Boolean) -> Unit = {},
    sessionManager: SessionManager? = null,
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onStudentsClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {},
    onContentClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {},
    onDeleteAccountClick: () -> Unit = {},
    isNotificationsEnabled: Boolean = true,
    onNotificationsEnabledChange: (Boolean) -> Unit = {},
    isSoundEnabled: Boolean = true,
    onSoundEnabledChange: (Boolean) -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    val teacherName = sessionManager?.getFullName() ?: "Teacher"
    val schoolName = sessionManager?.getSchoolName() ?: "Not Set"
    val expertise = sessionManager?.getSubjectExpertise() ?: "Not Set"
    
    

    Scaffold(
        topBar = {
            TeacherProfileHeader(onBackClick)
        },
        bottomBar = {
            TeacherBottomNavigation(
                currentScreen = "Profile",
                onHomeClick = onHomeClick,
                onStudentsClick = onStudentsClick,
                onAnalyticsClick = onAnalyticsClick,
                onContentClick = onContentClick,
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
                            Color(0xFFE8EAF6).copy(alpha = 0.5f) // Light Indigo/Grey
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // ── Profile Card ──────────────────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Initials avatar
                    val initials = teacherName
                        .split(" ")
                        .filter { it.isNotEmpty() }
                        .take(2)
                        .joinToString("") { it.take(1).uppercase() }
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(
                                brush = androidx.compose.ui.graphics.Brush.linearGradient(
                                    listOf(Color(0xFF5C6BC0), Color(0xFF3949AB))
                                ),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = initials,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = teacherName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = expertise,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        color = colorResource(id = R.color.blue_primary).copy(alpha = 0.1f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "ID: ${sessionManager?.getUserId()?.ifBlank { "VQ-T2026-001" } ?: "VQ-T2026-001"}",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(id = R.color.blue_primary)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        color = Color(0xFFE8F5E9),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = schoolName,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colorResource(id = R.color.green_primary),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Account Section ───────────────────────────────────────────
            SettingsSectionLabel("Account")

            Spacer(modifier = Modifier.height(10.dp))

            TeacherSettingsItem(
                iconRes = R.drawable.ic_lock,
                iconBgColor = Color(0xFFE8EAF6),
                iconTint = Color(0xFF5C6BC0),
                label = "Privacy & Security",
                onClick = onPrivacyClick
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ── App Settings Section ──────────────────────────────────────
            SettingsSectionLabel("App Settings")

            Spacer(modifier = Modifier.height(10.dp))

            TeacherSettingsToggleItem(
                iconRes = R.drawable.ic_notification,
                iconBgColor = Color(0xFFE8F5E9),
                iconTint = colorResource(id = R.color.green_primary),
                label = "Notifications",
                checked = isNotificationsEnabled,
                onCheckedChange = onNotificationsEnabledChange
            )

            Spacer(modifier = Modifier.height(8.dp))

            TeacherSettingsToggleItem(
                iconRes = R.drawable.ic_volume_up,
                iconBgColor = Color(0xFFFFF8E1),
                iconTint = Color(0xFFFFB300),
                label = "Sound Effects",
                checked = isSoundEnabled,
                onCheckedChange = onSoundEnabledChange
            )

            Spacer(modifier = Modifier.height(8.dp))

            TeacherSettingsToggleItem(
                iconRes = R.drawable.ic_bookmark,
                iconBgColor = Color(0xFFF3F3F3),
                iconTint = Color(0xFF546E7A),
                label = "Dark Mode",
                checked = isDarkMode,
                onCheckedChange = { onDarkModeChange(it) }
            )

            Spacer(modifier = Modifier.height(28.dp))

            // ── Log Out Button ────────────────────────────────────────────
            OutlinedButton(
                onClick = onLogoutClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.5.dp,
                    Color(0xFFFF4444)
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFFFF4444),
                    containerColor = Color.Transparent
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_back),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = Color(0xFFFF4444)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Log Out",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFF4444)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Version
            Text(
                text = "Version 1.0.0 (Build 2024.05.15)",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.35f),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ── Header ────────────────────────────────────────────────────────────────────
@Composable
fun TeacherProfileHeader(onBackClick: () -> Unit) {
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
                text = "Settings",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onBackground,
                letterSpacing = (-1).sp
            )
        }
        // Online badge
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

// ── Section label ─────────────────────────────────────────────────────────────
@Composable
fun SettingsSectionLabel(text: String) {
    Text(
        text = text,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.45f),
        letterSpacing = 0.5.sp,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}

// ── Settings row (with chevron / trailing text) ───────────────────────────────
@Composable
fun TeacherSettingsItem(
    iconRes: Int,
    iconBgColor: Color,
    iconTint: Color,
    label: String,
    trailingText: String? = null,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(iconBgColor, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = label,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            if (trailingText != null) {
                Text(
                    text = trailingText,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Icon(
                painter = painterResource(id = R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

// ── Settings row with toggle ──────────────────────────────────────────────────
@Composable
fun TeacherSettingsToggleItem(
    iconRes: Int,
    iconBgColor: Color,
    iconTint: Color,
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(iconBgColor, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = label,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = colorResource(id = R.color.green_primary),
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                    uncheckedBorderColor = Color.Transparent
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TeacherProfilePreview() {
    RuralQuestTheme {
        TeacherProfileScreen()
    }
}
