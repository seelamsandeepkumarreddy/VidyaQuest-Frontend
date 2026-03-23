package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.activity.compose.BackHandler

@Composable
fun RegistrationChoiceScreen(onChoiceSelected: (String) -> Unit = {}, onBackClick: () -> Unit = {}) {
    BackHandler(onBack = onBackClick)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        colorResource(id = R.color.green_light_bg).copy(alpha = 0.3f)
                    )
                )
            )
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            
            // Back Button
            Row(modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_back),
                        contentDescription = "Back"
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Header
            Text(
                text = "Join RuralQuest",
                fontSize = 32.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
                letterSpacing = (-1).sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Subheader
            Text(
                text = "Choose how you want to register",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Choice Cards
            RoleCard(
                title = "I'm a Student",
                description = "Learn, play quizzes, and earn rewards while mastering your subjects.",
                iconRes = R.drawable.ic_student_role,
                backgroundColor = colorResource(id = R.color.green_light_bg),
                iconTint = colorResource(id = R.color.green_primary),
                onClick = { onChoiceSelected("Student") }
            )

            Spacer(modifier = Modifier.height(20.dp))

            RoleCard(
                title = "I'm a Teacher",
                description = "Create challenges, track students, and manage your classroom effectively.",
                iconRes = R.drawable.ic_teacher_role,
                backgroundColor = colorResource(id = R.color.blue_light_bg),
                iconTint = colorResource(id = R.color.blue_primary),
                onClick = { onChoiceSelected("Teacher") }
            )

            Spacer(modifier = Modifier.height(48.dp))
            
            Text(
                text = "Unlock your full potential with VidyaQuest",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}
