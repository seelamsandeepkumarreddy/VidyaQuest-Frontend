package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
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
import com.example.ruralquest.api.UserDetailDto
import java.util.Locale

data class UserData(
    val id: String,
    val name: String,
    val role: String,
    val details: String,
    val status: String,
    val color: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageUsersScreen(
    users: List<UserData> = emptyList(),
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onAnnounceClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onAddUserClick: () -> Unit = {},
    onCreateUser: (String, String, String, String, String, String) -> Unit = { _, _, _, _, _, _ -> },
    onApproveUser: (String) -> Unit = {},
    onEditUser: (UserData) -> Unit = {},
    onDeleteUser: (UserData) -> Unit = {},
    onUserClick: (UserData) -> Unit = {},
    showDetailDialog: Boolean = false,
    selectedUserDetail: com.example.ruralquest.api.UserDetailDto? = null,
    onDismissDetail: () -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Students", "Teachers")
    val context = androidx.compose.ui.platform.LocalContext.current

    var showDialog by remember { mutableStateOf(false) }
    var editingUser by remember { mutableStateOf<UserData?>(null) }

    if (showDialog) {
        UserFormDialog(
            user = editingUser,
            onDismiss = { 
                showDialog = false
                editingUser = null
            },
            onConfirm = { name, email, password, role, details, grade ->
                if (editingUser != null) {
                    onEditUser(editingUser!!.copy(name = name, role = role, details = details))
                } else {
                    onCreateUser(name, email, password, role, details, grade)
                }
                showDialog = false
                editingUser = null
            }
        )
    }

    if (showDetailDialog && selectedUserDetail != null) {
        UserDetailDialog(
            userDetail = selectedUserDetail!!,
            onDismiss = onDismissDetail
        )
    }

    // Export state setters for external use (MainActivity)
    LaunchedEffect(true) {
        // This is a hacky way but since we are not using a ViewModel here yet, 
        // we'll let MainActivity trigger the detail dialog by passing the data
    }

    // Use the passed users list directly for filtering to ensure reactivity
    val filteredUsers = users.filter { 
        val roleMatches = when (selectedFilter) {
            "All" -> true
            "Students" -> it.role.equals("Student", ignoreCase = true)
            "Teachers" -> it.role.equals("Teacher", ignoreCase = true) || it.role.equals("Faculty", ignoreCase = true)
            else -> it.role.contains(selectedFilter.dropLast(1), ignoreCase = true)
        }
        roleMatches && (it.name.contains(searchQuery, ignoreCase = true) || it.details.contains(searchQuery, ignoreCase = true))
    }

    Scaffold(
        topBar = {
            ManageUsersHeader(onBackClick)
        },
        bottomBar = {
            AdminBottomNavigation(
                currentScreen = "Users",
                onHomeClick = onHomeClick,
                onUsersClick = { },
                onAnnounceClick = onAnnounceClick,
                onAnalyticsClick = onAnalyticsClick,
                onSettingsClick = onSettingsClick
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { 
                    editingUser = null
                    showDialog = true
                    onAddUserClick()
                },
                containerColor = colorResource(id = R.color.green_primary),
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add User")
            }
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
                .padding(horizontal = 24.dp)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                placeholder = { Text("Search users...", color = Color.Gray.copy(alpha = 0.5f)) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray.copy(alpha = 0.5f)) },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedBorderColor = Color.LightGray.copy(alpha = 0.3f),
                    focusedBorderColor = colorResource(id = R.color.green_primary)
                ),
                singleLine = true
            )

            // Filter Tabs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                filters.forEach { filter ->
                    FilterTab(
                        label = filter,
                        isSelected = selectedFilter == filter,
                        onClick = { selectedFilter = filter }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Stats Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                UserStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_graduation_cap,
                    count = users.count { it.role == "Student" }.toString(),
                    label = "Students",
                    iconTint = colorResource(id = R.color.blue_primary),
                    bgColor = colorResource(id = R.color.blue_light_bg)
                )
                UserStatCard(
                    modifier = Modifier.weight(1f),
                    iconRes = R.drawable.ic_teacher_role,
                    count = users.count { it.role == "Teacher" }.toString(),
                    label = "Teachers",
                    iconTint = colorResource(id = R.color.purple_accent),
                    bgColor = colorResource(id = R.color.purple_light_bg)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // User List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(filteredUsers, key = { it.id }) { user ->
                    UserListItem(
                        user = user,
                        onEditClick = { 
                            editingUser = user
                            showDialog = true
                        },
                        onDeleteClick = { 
                            onDeleteUser(user) 
                        },
                        onApproveClick = {
                            onApproveUser(user.id)
                        },
                        onUserClick = {
                            onUserClick(user)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ManageUsersHeader(onBackClick: () -> Unit) {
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
            text = "Manage Users",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f).padding(start = 8.dp)
        )

        // Online Status Pill
        Box(
            modifier = Modifier
                .background(
                    color = colorResource(id = R.color.online_green_bg),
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
                    fontWeight = FontWeight.Medium,
                    color = colorResource(id = R.color.online_green_text)
                )
            }
        }
    }
}

@Composable
fun FilterTab(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = if (isSelected) colorResource(id = R.color.purple_accent) else MaterialTheme.colorScheme.surface,
        modifier = Modifier.height(40.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                color = if (isSelected) Color.White else Color.Gray,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

@Composable
fun UserStatCard(
    modifier: Modifier = Modifier,
    iconRes: Int,
    count: String,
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
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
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
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = count,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = label,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun UserListItem(
    user: UserData,
    onEditClick: () -> Unit = {},
    onDeleteClick: () -> Unit = {},
    onApproveClick: () -> Unit = {},
    onUserClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onUserClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(user.color, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                val initials = user.name.split(" ").map { it.take(1) }.joinToString("")
                Text(text = initials, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .align(Alignment.CenterVertically)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = user.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f, fill = false),
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    StatusBadge(user.status, user.role)
                }
                Text(
                    text = "${user.role} • ${user.details}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            // Actions
            if (user.status == "pending") {
                Button(
                    onClick = onApproveClick,
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(36.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text("Approve", fontSize = 12.sp, color = Color.White)
                }
                Spacer(modifier = Modifier.width(8.dp))
            }

            IconButton(onClick = onDeleteClick) {
                Icon(painter = painterResource(id = R.drawable.ic_delete), contentDescription = "Delete", tint = Color(0xFFE53935))
            }
        }
    }
}

@Composable
fun StatusBadge(status: String, role: String? = null) {
    val displayStatus = status.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.ROOT) else it.toString() }
    
    val isActive = status.equals("active", ignoreCase = true)
    val bgColor = if (isActive) colorResource(id = R.color.online_green_bg) else Color.LightGray.copy(alpha = 0.2f)
    val textColor = if (isActive) colorResource(id = R.color.online_green_text) else Color.Gray

    Box(
        modifier = Modifier
            .background(bgColor, RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (isActive) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(textColor, CircleShape)
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = displayStatus,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                softWrap = false,
                maxLines = 1
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserFormDialog(
    user: UserData?,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String, String, String) -> Unit
) {
    var name by remember { mutableStateOf(user?.name ?: "") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var role by remember { mutableStateOf(user?.role ?: "Student") }
    var details by remember { mutableStateOf(user?.details ?: "") }
    var grade by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (user == null) "Add New User" else "Edit User") },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                if (user == null) {
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email Address") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password (Optional - Auto-generated)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
                    )
                }
                
                // Role Selection
                Column {
                    Text("Role", fontSize = 14.sp, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        listOf("Student", "Teacher").forEach { r ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.clickable { role = r }
                            ) {
                                RadioButton(selected = (role == r), onClick = { role = r })
                                Text(r)
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = details,
                    onValueChange = { details = it },
                    label = { Text(if (role == "Student") "Grade/Class" else "Subject Expertise") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                if (role == "Teacher") {
                    OutlinedTextField(
                        value = grade,
                        onValueChange = { grade = it },
                        label = { Text("Assigned Grade") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(name.trim(), email.trim(), password.trim(), role, details.trim(), grade.trim()) },
                enabled = name.isNotBlank() && (user != null || email.isNotBlank()) && details.isNotBlank() && (role == "Student" || grade.isNotBlank()),
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary))
            ) {
                Text(if (user == null) "Create" else "Update")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color.Gray)
            }
        },
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.surface
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailDialog(
    userDetail: UserDetailDto,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .wrapContentHeight(),
            shape = RoundedCornerShape(32.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .fillMaxWidth()
            ) {
                // Header: Avatar and Role
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(
                                color = if (userDetail.role.equals("Teacher", true)) colorResource(id = R.color.purple_accent) else colorResource(id = R.color.blue_primary),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = userDetail.name.take(1).uppercase(),
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                    Spacer(modifier = Modifier.width(20.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = userDetail.name,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 26.sp
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            StatusBadge(userDetail.status)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = userDetail.role.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.ROOT) else it.toString() },
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Gray
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // User Info Grid
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    DetailRow(icon = R.drawable.ic_profile, label = "Name", value = userDetail.name)
                    DetailRow(icon = R.drawable.ic_profile, label = "User ID", value = userDetail.id)
                    DetailRow(icon = R.drawable.ic_chat, label = "Email", value = userDetail.email)
                    DetailRow(icon = R.drawable.ic_clock, label = "Joined", value = userDetail.createdAt)
                    
                    if (userDetail.role.equals("Student", true)) {
                        DetailRow(icon = R.drawable.ic_graduation_cap, label = "Grade", value = userDetail.grade ?: "N/A")
                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text("Performance Overview", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatMiniCard(
                                modifier = Modifier.weight(1f),
                                label = "Total XP",
                                value = userDetail.totalXp?.toString() ?: "0",
                                color = Color(0xFFFFB300)
                            )
                            StatMiniCard(
                                modifier = Modifier.weight(1f),
                                label = "Accuracy",
                                value = "${userDetail.highAccuracy ?: 0}%",
                                color = Color(0xFF43A047)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatMiniCard(
                                modifier = Modifier.weight(1f),
                                label = "Quizzes",
                                value = userDetail.quizCount?.toString() ?: "0",
                                color = Color(0xFF1E88E5)
                            )
                            StatMiniCard(
                                modifier = Modifier.weight(1f),
                                label = "Chapters",
                                value = userDetail.chaptersCompleted?.toString() ?: "0",
                                color = Color(0xFF8E24AA)
                            )
                        }
                    } else {
                        DetailRow(icon = R.drawable.ic_book_icon, label = "Subject", value = userDetail.subjectExpertise ?: "N/A")
                        DetailRow(icon = R.drawable.ic_graduation_cap, label = "Assigned Grade", value = userDetail.assignedGrade ?: "N/A")
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.blue_primary))
                ) {
                    Text("Close", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun DetailRow(icon: Int, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = Color.Gray.copy(alpha = 0.6f)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = "$label:", fontSize = 14.sp, color = Color.Gray, modifier = Modifier.width(80.dp))
        Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
fun StatMiniCard(modifier: Modifier = Modifier, label: String, value: String, color: Color) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = color.copy(alpha = 0.1f),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.2f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = label, fontSize = 10.sp, color = color.copy(alpha = 0.8f), fontWeight = FontWeight.Bold)
            Text(text = value, fontSize = 18.sp, color = color, fontWeight = FontWeight.Black)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ManageUsersPreview() {
    RuralQuestTheme {
        ManageUsersScreen()
    }
}
