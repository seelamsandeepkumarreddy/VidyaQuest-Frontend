package com.example.ruralquest

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.api.ChangePasswordRequest
import kotlinx.coroutines.launch

@Composable
fun PrivacySecurityScreen(
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    onBackClick: () -> Unit = {},
    onDeleteAccountClick: () -> Unit = {},
    sessionManager: SessionManager? = null,
    role: String = "Student" // Default to Student
) {
    BackHandler(onBack = onBackClick)
    var showChangePasswordDialog by remember { mutableStateOf(false) }
    var twoFactorEnabled by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()
    val userId = sessionManager?.getUserId() ?: ""

    LaunchedEffect(userId) {
        if (userId.isNotEmpty() && userId != "-1") {
            try {
                val response = RetrofitClient.instance.getUserSettings(userId)
                if (response.isSuccessful) {
                    val settings = response.body()?.data
                    twoFactorEnabled = (settings?.get("twoFactorEnabled") as? Boolean) ?: false
                }
            } catch (e: Exception) {
                android.util.Log.e("PrivacySecurityScreen", "Error fetching settings", e)
            }
        }
    }

    Scaffold(
        topBar = {
            PrivacySecurityHeader(isOnline, showOnlinePill, onBackClick)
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
                            colorResource(id = R.color.blue_light_bg).copy(alpha = 0.3f)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {

            // ── Password Section ─────────────────────────────────────────
            PrivacySectionHeader(
                icon = R.drawable.ic_lock,
                title = "Password",
                iconColor = colorResource(id = R.color.blue_primary),
                iconBgColor = Color(0xFFE8EAF6)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showChangePasswordDialog = true },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(Color(0xFFE8EAF6), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_edit),
                            contentDescription = null,
                            tint = colorResource(id = R.color.blue_primary),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Change Password",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Update your account password",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
                    Icon(
                        painter = painterResource(id = R.drawable.ic_chevron_right),
                        contentDescription = null,
                        tint = Color.Gray.copy(alpha = 0.5f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ── Account Security Section ──────────────────────────────────
            PrivacySectionHeader(
                icon = R.drawable.ic_shield,
                title = "Account Security",
                iconColor = Color(0xFF7B1FA2),
                iconBgColor = Color(0xFFF3E5F5)
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Two-Factor Authentication toggle
            PrivacyToggleCard(
                icon = R.drawable.ic_notification,
                title = "Two-Factor Authentication",
                subtitle = "Add an extra layer of sign-in security",
                checked = twoFactorEnabled,
                onCheckedChange = { enabled ->
                    twoFactorEnabled = enabled
                    scope.launch {
                        try {
                            if (userId.isNotEmpty() && userId != "-1") {
                                val currentSettings = mutableMapOf<String, Any>("twoFactorEnabled" to enabled)
                                val response = RetrofitClient.instance.updateUserSettings(
                                    com.example.ruralquest.api.UserSettingsRequest(userId, currentSettings)
                                )
                                if (response.isSuccessful) {
                                    val msg = if (enabled) "2FA Enabled — account is more secure" else "2FA Disabled"
                                    android.widget.Toast.makeText(context, msg, android.widget.Toast.LENGTH_SHORT).show()
                                }
                            }
                        } catch (e: Exception) {
                            android.util.Log.e("PrivacySecurityScreen", "Error updating settings", e)
                        }
                    }
                },
                iconColor = Color(0xFF7B1FA2),
                iconBgColor = Color(0xFFF3E5F5)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Active Sessions
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        android.widget.Toast.makeText(context, "1 active session on this device", android.widget.Toast.LENGTH_SHORT).show()
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(44.dp).background(Color(0xFFF3E5F5), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(painterResource(id = R.drawable.ic_profile), null, tint = Color(0xFF7B1FA2), modifier = Modifier.size(22.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Active Sessions", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                        Text("View all devices currently signed in", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                    }
                    Icon(painterResource(id = R.drawable.ic_chevron_right), null, tint = Color.Gray.copy(alpha = 0.5f))
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ── Admin Security Section ──────────────────────────────────
            if (role == "Admin") {
                PrivacySectionHeader(
                    icon = R.drawable.ic_settings,
                    title = "Admin Security Tools",
                    iconColor = Color(0xFFE65100),
                    iconBgColor = Color(0xFFFFF3E0)
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Security Audit Logs
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            android.widget.Toast.makeText(context, "Opening Security Audit Logs...", android.widget.Toast.LENGTH_SHORT).show()
                        },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(44.dp).background(Color(0xFFFFF3E0), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(painterResource(id = R.drawable.ic_assignment), null, tint = Color(0xFFE65100), modifier = Modifier.size(22.dp))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Security Audit Logs", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text("Track all administrative actions and logins", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                        }
                        Icon(painterResource(id = R.drawable.ic_chevron_right), null, tint = Color.Gray.copy(alpha = 0.5f))
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // System Backup Status
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            android.widget.Toast.makeText(context, "Checking System Backup status...", android.widget.Toast.LENGTH_SHORT).show()
                        },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(44.dp).background(Color(0xFFE3F2FD), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(painterResource(id = R.drawable.ic_wifi_tethering), null, tint = Color(0xFF1976D2), modifier = Modifier.size(22.dp))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("System Backup Status", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text("Last backup: Today, 03:00 AM (Healthy)", fontSize = 12.sp, color = colorResource(id = R.color.online_green_text))
                        }
                        Icon(painterResource(id = R.drawable.ic_cloud_check), null, tint = Color.Gray.copy(alpha = 0.5f))
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))
            }

            // ── Danger Zone Section ──────────────────────────────────────
            PrivacySectionHeader(
                icon = R.drawable.ic_error,
                title = "Danger Zone",
                iconColor = Color(0xFFD32F2F),
                iconBgColor = Color(0xFFFFEBEE)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDeleteDialog = true },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(44.dp).background(Color(0xFFFFCDD2), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(painterResource(id = R.drawable.ic_error), null, tint = Color(0xFFD32F2F), modifier = Modifier.size(22.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Delete Account", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFFD32F2F))
                        Text("Permanently remove your account and all data", fontSize = 12.sp, color = Color(0xFFD32F2F).copy(alpha = 0.6f))
                    }
                    Icon(painterResource(id = R.drawable.ic_chevron_right), null, tint = Color(0xFFD32F2F).copy(alpha = 0.5f))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    // Delete Confirmation Dialog
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            icon = { Icon(painterResource(id = R.drawable.ic_error), null, tint = Color(0xFFD32F2F), modifier = Modifier.size(32.dp)) },
            title = { Text("Delete Account?", fontWeight = FontWeight.Bold) },
            text = { Text("This action is irreversible. All your progress, achievements, and data will be permanently deleted.") },
            confirmButton = {
                TextButton(onClick = { 
                    showDeleteDialog = false 
                    onDeleteAccountClick()
                }) {
                    Text("Delete", color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Change Password Dialog
    if (showChangePasswordDialog) {
        PrivacyChangePasswordDialog(
            onDismiss = { showChangePasswordDialog = false },
            onConfirm = { currentPassword, newPassword ->
                scope.launch {
                    try {
                        val email = sessionManager?.getEmail() ?: ""
                        val response = RetrofitClient.instance.changePassword(
                            ChangePasswordRequest(email, currentPassword, newPassword)
                        )
                        if (response.isSuccessful) {
                            android.widget.Toast.makeText(context, response.body()?.message ?: "Password changed successfully!", android.widget.Toast.LENGTH_SHORT).show()
                        } else {
                            val errorBody = response.errorBody()?.string()
                            val errorMessage = try {
                                val json = com.google.gson.JsonParser.parseString(errorBody).asJsonObject
                                json.get("message").asString
                            } catch (e: Exception) {
                                null
                            } ?: "Failed to change password (${response.code()})"
                            
                            android.widget.Toast.makeText(context, errorMessage, android.widget.Toast.LENGTH_SHORT).show()
                        }
                    } catch (e: Exception) {
                        android.widget.Toast.makeText(context, "Error: ${e.message}", android.widget.Toast.LENGTH_SHORT).show()
                    }
                }
                showChangePasswordDialog = false
            }
        )
    }
}

@Composable
fun PrivacySectionHeader(icon: Int, title: String, iconColor: Color, iconBgColor: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(iconBgColor, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(16.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )
    }
}

@Composable
fun PrivacyToggleCard(
    icon: Int,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    iconColor: Color,
    iconBgColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(iconBgColor, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = colorResource(id = R.color.green_primary),
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color.LightGray.copy(alpha = 0.5f),
                    uncheckedBorderColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
fun PrivacyChangePasswordDialog(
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
                    visualTransformation = if (showCurrentPassword) VisualTransformation.None else PasswordVisualTransformation(),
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
                    visualTransformation = if (showNewPassword) VisualTransformation.None else PasswordVisualTransformation(),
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
                    visualTransformation = PasswordVisualTransformation(),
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
                            android.widget.Toast.makeText(context, "Password changed successfully!", android.widget.Toast.LENGTH_SHORT).show()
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

@Composable
fun PrivacySecurityHeader(isOnline: Boolean, showOnlinePill: Boolean, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 20.dp),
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
            text = "Privacy & Security",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f).padding(start = 8.dp)
        )

        if (showOnlinePill) {
            OnlineStatusPill(isOnline = isOnline)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PrivacySecurityPreview() {
    PrivacySecurityScreen()
}
