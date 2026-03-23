package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.api.RegisterRequest
import com.example.ruralquest.api.RetrofitClient
import com.example.ruralquest.ui.OnlineStatusPill
import com.example.ruralquest.ui.theme.RuralQuestTheme
import kotlinx.coroutines.launch
import androidx.activity.compose.BackHandler

@Composable
fun RegistrationScreen(
    isOnline: Boolean = true,
    role: String = "Student",
    onBackClick: () -> Unit = {},
    onSignInClick: () -> Unit = {},
    onRegisterSuccess: (String) -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var grade by remember { mutableStateOf("8") }
    var subjectExpertise by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var adminRole by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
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
                                contentDescription = stringResource(id = R.string.back),
                                modifier = Modifier.size(24.dp),
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = "$role Registration",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onBackground,
                            letterSpacing = (-1.0).sp,
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    OnlineStatusPill(isOnline = isOnline)
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.background,
                            colorResource(id = R.color.purple_light_bg).copy(alpha = 0.5f)
                        )
                    )
                )
                .padding(innerPadding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Form Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    Text(
                        text = stringResource(id = R.string.create_account),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onSurface,
                        letterSpacing = (-0.5).sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(id = R.string.fill_details),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )

                    // Error banner
                    if (errorMessage != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = errorMessage!!,
                            color = Color.Red,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Full Name
                    LabelText(text = stringResource(id = R.string.full_name), required = true)
                    Spacer(modifier = Modifier.height(8.dp))
                    CustomTextField(value = fullName, onValueChange = { fullName = it }, placeholder = stringResource(id = R.string.full_name_hint))

                    Spacer(modifier = Modifier.height(16.dp))



                    if (role == "Student" || role == "Teacher") {
                        LabelText(text = if (role == "Student") "Select Grade" else "Assigned Grade", required = true)
                        Spacer(modifier = Modifier.height(10.dp))
                        FunctionalDropdown(
                            placeholder = "Choose Grade",
                            value = if (grade.isNotEmpty()) "Grade $grade" else "",
                            options = listOf("Grade 8", "Grade 9", "Grade 10"),
                            onOptionSelected = { selected ->
                                grade = selected.removePrefix("Grade ").trim()
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    if (role == "Teacher") {
                        LabelText(text = "Subject Expertise", required = true)
                        Spacer(modifier = Modifier.height(10.dp))
                        FunctionalDropdown(
                            placeholder = "Choose Subject",
                            value = subjectExpertise,
                            options = listOf("Mathematics", "Science", "English", "Social Studies", "Hindi", "Telugu"),
                            onOptionSelected = { subjectExpertise = it }
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                        LabelText(text = "Experience (Years)", required = false)
                        Spacer(modifier = Modifier.height(8.dp))
                        CustomTextField(value = experience, onValueChange = { experience = it }, placeholder = "e.g., 5")
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    if (role == "Administrator") {
                        LabelText(text = "Admin Role / Access Code", required = true)
                        Spacer(modifier = Modifier.height(8.dp))
                        CustomTextField(value = adminRole, onValueChange = { adminRole = it }, placeholder = "Enter access code")
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    // Email Field
                    Text(
                        text = "Email",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it; errorMessage = null },
                        placeholder = { Text(text = "example@email.com", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                            focusedBorderColor = colorResource(id = R.color.green_primary),
                            cursorColor = colorResource(id = R.color.green_primary),
                            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                            focusedTextColor = MaterialTheme.colorScheme.onSurface
                        ),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Password Field
                    Text(
                        text = stringResource(id = R.string.password),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it; errorMessage = null },
                        placeholder = { Text(text = stringResource(id = R.string.password_hint), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            val image = if (passwordVisible)
                                painterResource(id = R.drawable.ic_visibility)
                            else
                                painterResource(id = R.drawable.ic_visibility_off)
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(painter = image, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                            focusedBorderColor = colorResource(id = R.color.green_primary),
                            cursorColor = colorResource(id = R.color.green_primary),
                            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                            focusedTextColor = MaterialTheme.colorScheme.onSurface
                        ),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Confirm Password Field
                    Text(
                        text = "Confirm Password",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it; errorMessage = null },
                        placeholder = { Text(text = "Re-enter your password", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            val image = if (confirmPasswordVisible)
                                painterResource(id = R.drawable.ic_visibility)
                            else
                                painterResource(id = R.drawable.ic_visibility_off)
                            IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                                Icon(painter = image, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                            focusedBorderColor = colorResource(id = R.color.green_primary),
                            cursorColor = colorResource(id = R.color.green_primary),
                            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                            focusedTextColor = MaterialTheme.colorScheme.onSurface
                        ),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Create Account Button
                    Button(
                        onClick = {
                            if (fullName.isBlank() || email.isBlank() || password.isBlank()) {
                                errorMessage = "Please fill all required fields"
                                return@Button
                            }
                            if (password != confirmPassword) {
                                errorMessage = "Passwords do not match"
                                return@Button
                            }
                            
                            coroutineScope.launch {
                                isLoading = true
                                errorMessage = null
                                try {
                                    val request = RegisterRequest(
                                        fullName         = fullName.trim(),
                                        email            = email.trim(),
                                        password         = password.trim(),
                                        role             = role.trim(),
                                        schoolName       = "",
                                        grade            = grade, // Always send selected grade for Student/Teacher
                                        subjectExpertise = if (role == "Teacher") subjectExpertise.trim() else null,
                                        experience       = if (role == "Teacher") experience.trim() else null
                                    )
                                    val response = RetrofitClient.instance.register(request)
                                    
                                    if (response.isSuccessful && response.body()?.status == "success") {
                                        onRegisterSuccess(grade)
                                    } else {
                                        val errorString = response.errorBody()?.string()
                                        var parsedError = "Registration failed: ${response.code()}"
                                        if (!errorString.isNullOrEmpty()) {
                                            try {
                                                val jsonObj = org.json.JSONObject(errorString)
                                                if (jsonObj.has("message")) {
                                                    parsedError = jsonObj.getString("message")
                                                }
                                            } catch (e: Exception) {
                                                // Failed to parse, use default
                                            }
                                        }
                                        errorMessage = response.body()?.message ?: parsedError
                                    }
                                } catch (e: Exception) {
                                    errorMessage = "Connection Error: ${e.message}"
                                } finally {
                                    isLoading = false
                                }
                            }
                        },
                        enabled = !isLoading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary))
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(color = Color.White, modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                        } else {
                            Text(
                                text = stringResource(id = R.string.btn_create_account),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Footer
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(id = R.string.already_have_account),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = stringResource(id = R.string.sign_in),
                    fontSize = 14.sp,
                    color = colorResource(id = R.color.green_primary),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onSignInClick() }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationPreview() {
    RuralQuestTheme {
        RegistrationScreen()
    }
}

@Composable
fun flow_row_like_subjects(selectedSubject: String, onSubjectSelected: (String) -> Unit) {
    val subjects = listOf("Mathematics", "Science", "English", "Social Studies", "Hindi", "Telugu")
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Simple 2-column grid for subjects
        subjects.chunked(2).forEach { rowSubjects ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowSubjects.forEach { sub ->
                    val isSelected = selectedSubject == sub
                    val chipColor = colorResource(id = R.color.blue_primary)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(42.dp)
                            .background(
                                color = if (isSelected) chipColor else chipColor.copy(alpha = 0.07f),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .border(
                                width = if (isSelected) 0.dp else 1.dp,
                                color = chipColor.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable { onSubjectSelected(sub) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = sub,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else chipColor
                        )
                    }
                }
                // Add spacer if the row only has one item
                if (rowSubjects.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

// ─── Helper Composables ───────────────────────────────────────────────────────

@Composable
fun LabelText(text: String, required: Boolean = false) {
    Row {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        if (required) {
            Text(
                text = " *",
                fontSize = 14.sp,
                color = Color.Red
            )
        }
    }
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isPassword: Boolean = false
) {
    var passwordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
            )
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        visualTransformation = if (isPassword && !passwordVisible)
            androidx.compose.ui.text.input.PasswordVisualTransformation()
        else
            androidx.compose.ui.text.input.VisualTransformation.None,
        trailingIcon = {
            if (isPassword) {
                val image = if (passwordVisible)
                    painterResource(id = R.drawable.ic_visibility)
                else
                    painterResource(id = R.drawable.ic_visibility_off)
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        painter = image,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                    )
                }
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
            focusedBorderColor = colorResource(id = R.color.green_primary),
            cursorColor = colorResource(id = R.color.green_primary),
            unfocusedContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.02f),
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            focusedTextColor = MaterialTheme.colorScheme.onSurface
        ),
        singleLine = true
    )
}

@Composable
fun FunctionalDropdown(
    placeholder: String,
    value: String,
    options: List<String>,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(12.dp)
                )
                .background(
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.02f),
                    shape = RoundedCornerShape(12.dp)
                )
                .clickable { expanded = true }
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (value.isNotEmpty()) value else placeholder,
                    color = if (value.isNotEmpty())
                        MaterialTheme.colorScheme.onSurface
                    else
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                    fontSize = 14.sp,
                    maxLines = 1
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_drop_down),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
