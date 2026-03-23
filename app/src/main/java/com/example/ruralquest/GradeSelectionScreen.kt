package com.example.ruralquest

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.activity.compose.BackHandler
import com.example.ruralquest.ui.theme.RuralQuestTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GradeSelectionScreen(
    selectedRole: String = "Student",
    onGradeSelected: (String) -> Unit,
    onBackClick: () -> Unit = {}
) {
    BackHandler(onBack = onBackClick)
    val isTeacher = selectedRole.lowercase() in listOf("teacher", "faculty")
    val titleText = if (isTeacher) "Select Class to Manage" else "Select Your Grade"
    val subText = if (isTeacher) "Choose the class level you want to view, manage attendance, and create assignments for." 
                  else "Choose your class to see relevant subjects and chapters"

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = titleText,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 30.sp
                ),
                color = Color(0xFF1A237E)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = subText,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray.copy(alpha = 0.8f)
            )
            
            Spacer(modifier = Modifier.height(48.dp))

            GradeCard(
                grade = "8",
                icon = R.drawable.ic_book_icon,
                iconBg = Color(0xFFE8F5E9),
                iconTint = Color(0xFF2E7D32),
                borderColor = Color(0xFF2E7D32).copy(alpha = 0.3f),
                onClick = { onGradeSelected("8") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            GradeCard(
                grade = "9",
                icon = R.drawable.ic_flask,
                iconBg = Color(0xFFE3F2FD),
                iconTint = Color(0xFF1565C0),
                borderColor = Color(0xFF1565C0).copy(alpha = 0.3f),
                onClick = { onGradeSelected("9") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            GradeCard(
                grade = "10",
                icon = R.drawable.ic_graduation_cap,
                iconBg = Color(0xFFF3E5F5),
                iconTint = Color(0xFF7B1FA2),
                borderColor = Color(0xFF7B1FA2).copy(alpha = 0.3f),
                onClick = { onGradeSelected("10") }
            )

            Spacer(modifier = Modifier.height(48.dp))
            
            Text(
                text = "You can change your grade later in Profile settings",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onBackClick() },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_back),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = Color(0xFF1A237E)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Back to Role Selection",
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = Color(0xFF1A237E)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun GradeCard(
    grade: String,
    icon: Int,
    iconBg: Color,
    iconTint: Color,
    borderColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable { onClick() }
            .border(2.dp, borderColor, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(iconBg, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                    tint = iconTint
                )
            }
            
            Spacer(modifier = Modifier.width(20.dp))
            
            Text(
                text = "Grade $grade",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                ),
                color = Color.Black,
                modifier = Modifier.weight(1f)
            )
            
            Icon(
                painter = painterResource(id = R.drawable.ic_chevron_right),
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = Color.LightGray
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GradeSelectionScreenPreview() {
    RuralQuestTheme {
        GradeSelectionScreen(onGradeSelected = {})
    }
}
