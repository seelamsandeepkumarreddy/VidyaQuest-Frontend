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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.ui.OnlineStatusPill
import androidx.activity.compose.BackHandler

@Composable
fun LessonScreen(
    isOnline: Boolean = true,
    showOnlinePill: Boolean = true,
    content: LessonContent,
    onBackClick: () -> Unit = {},
    onNextClick: () -> Unit = {},
    onPreviousClick: () -> Unit = {},
    onStartActivityClick: () -> Unit = {},
    onLessonComplete: () -> Unit = {},
    onPdfClick: (String) -> Unit = {},
    isCompleted: Boolean = false
) {
    BackHandler(onBack = onBackClick)
    Scaffold(
        topBar = {
            LessonHeader(
                title = content.lessonTitle,
                isOnline = isOnline,
                showOnlinePill = showOnlinePill,
                isOffline = content.isOffline,
                onBackClick = onBackClick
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
                            colorResource(id = R.color.purple_light_bg).copy(alpha = 0.3f)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {
            // Progress Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Lesson Summary",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
                Text(
                    text = "${content.currentStep} of ${content.totalSteps}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = content.currentStep.toFloat() / content.totalSteps.toFloat(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = colorResource(id = R.color.green_primary),
                trackColor = colorResource(id = R.color.green_primary).copy(alpha = 0.1f),
                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Main Lesson Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = content.topicTitle,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f),
                            maxLines = 2,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            painter = painterResource(id = R.drawable.ic_bookmark),
                            contentDescription = "Bookmark",
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Dynamic Illustration Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .background(colorResource(id = R.color.blue_primary).copy(alpha = 0.05f), RoundedCornerShape(20.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        // If PDF URL is available, show the PDF button centered here
                        if (!content.pdfUrl.isNullOrEmpty()) {
                            PdfPreviewUI(
                                pdfUrl = content.pdfUrl,
                                onClick = { onPdfClick(content.pdfUrl) }
                            )
                        } else {
                            when (content.illustration) {
                                is LessonIllustration.FractionIllustration -> {
                                    DynamicFractionUI(content.illustration as LessonIllustration.FractionIllustration)
                                }
                                is LessonIllustration.IconIllustration -> {
                                    Icon(
                                        painter = painterResource(id = (content.illustration as LessonIllustration.IconIllustration).iconRes),
                                        contentDescription = null,
                                        tint = colorResource(id = R.color.blue_primary),
                                        modifier = Modifier.size(80.dp)
                                    )
                                }
                                is LessonIllustration.PdfIllustration -> {
                                    PdfPreviewUI(
                                        pdfUrl = (content.illustration as LessonIllustration.PdfIllustration).pdfUrl,
                                        onClick = { onPdfClick((content.illustration as LessonIllustration.PdfIllustration).pdfUrl) }
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = content.description,
                        fontSize = 17.sp,
                        lineHeight = 26.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Example Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFCC80))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_lightbulb),
                            contentDescription = null,
                            tint = Color(0xFFFBC02D),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Example",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF795548),
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = content.exampleText,
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5D4037)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Navigation Buttons
            val isLastPage = content.currentStep >= content.totalSteps
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(
                    onClick = onPreviousClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, colorResource(id = R.color.green_primary)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = colorResource(id = R.color.green_primary))
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_chevron_right),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp).rotate(180f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Previous", fontWeight = FontWeight.Bold)
                    }
                }
                
                if (isLastPage) {
                    Button(
                        onClick = onStartActivityClick,
                        enabled = !isCompleted,
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isCompleted) colorResource(id = R.color.online_green_text) else colorResource(id = R.color.green_primary),
                            disabledContainerColor = if (isCompleted) colorResource(id = R.color.online_green_bg) else colorResource(id = R.color.green_primary).copy(alpha = 0.5f)
                        )
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isCompleted) "Completed" else "Take Quiz",
                                fontWeight = FontWeight.Bold,
                                color = if (isCompleted) colorResource(id = R.color.green_primary) else Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                painter = painterResource(id = if (isCompleted) R.drawable.ic_check_circle else R.drawable.ic_book_icon),
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                                tint = if (isCompleted) colorResource(id = R.color.green_primary) else Color.White
                            )
                        }
                    }
                } else {
                    Button(
                        onClick = { onNextClick() },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary))
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "Next", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                painter = painterResource(id = R.drawable.ic_chevron_right),
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        if (!isOnline && !content.isOffline) {
            // Re-use NoInternetOverlay from MainActivity if possible or define a local simplified one.
            // Since it's in a different file, I'll need to pass it or re-implement.
            // I'll assume NoInternetOverlay is available or I'll implement a simple one here.
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f))
                    .clickable(enabled = false) {},
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.padding(32.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_offline),
                            contentDescription = null,
                            tint = colorResource(id = R.color.red_primary),
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Connection Lost",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Please reconnect to continue this online lesson.",
                            textAlign = TextAlign.Center,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }
    }
}



@Composable
fun PdfPreviewUI(pdfUrl: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .height(140.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 4.dp,
        border = androidx.compose.foundation.BorderStroke(2.dp, colorResource(id = R.color.red_primary).copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(colorResource(id = R.color.red_primary).copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_book_icon),
                    contentDescription = null,
                    tint = colorResource(id = R.color.red_primary),
                    modifier = Modifier.size(32.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "VIEW KEY POINTS & PDF",
                fontSize = 14.sp,
                fontWeight = FontWeight.ExtraBold,
                color = colorResource(id = R.color.red_primary)
            )
            Text(
                text = "Full Chapter Resource",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun DynamicFractionUI(data: LessonIllustration.FractionIllustration) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(colorResource(id = R.color.blue_primary).copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.CenterEnd
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(data.fillRatio)
                        .background(colorResource(id = R.color.blue_primary), RoundedCornerShape(topStart = 0.dp, bottomStart = 0.dp, topEnd = 40.dp, bottomEnd = 40.dp))
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "=",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(id = R.color.blue_primary)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = data.numerator,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.blue_primary)
                )
                Divider(
                    modifier = Modifier.width(40.dp),
                    thickness = 3.dp,
                    color = colorResource(id = R.color.blue_primary)
                )
                Text(
                    text = data.denominator,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.blue_primary)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = data.label,
            color = colorResource(id = R.color.blue_primary),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

sealed class LessonIllustration {
    data class FractionIllustration(
        val numerator: String,
        val denominator: String,
        val fillRatio: Float,
        val label: String
    ) : LessonIllustration()
    data class IconIllustration(val iconRes: Int) : LessonIllustration()
    data class PdfIllustration(val pdfUrl: String) : LessonIllustration()
}

data class LessonContent(
    val lessonTitle: String,
    val topicTitle: String,
    val currentStep: Int,
    val totalSteps: Int,
    val illustration: LessonIllustration,
    val description: androidx.compose.ui.text.AnnotatedString,
    val exampleText: androidx.compose.ui.text.AnnotatedString,
    val isOffline: Boolean = false,
    val formulas: List<String> = emptyList(),
    val pdfUrl: String? = null
)


@Composable
fun LessonHeader(
    title: String,
    isOnline: Boolean,
    showOnlinePill: Boolean = true,
    isOffline: Boolean = false,
    onBackClick: () -> Unit
) {
    val titleParts = title.split(" - ", limit = 2)
    val mainTitle = titleParts.last()
    val subTitle = if (titleParts.size > 1) titleParts.first() else null

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp, end = 8.dp)
        ) {
            if (subTitle != null) {
                Text(
                    text = subTitle,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
            }
            Text(
                text = mainTitle,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
        }

        if (isOffline) {
            Box(
                modifier = Modifier
                    .background(colorResource(id = R.color.online_green_bg), RoundedCornerShape(4.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "Offline",
                    fontSize = 12.sp,
                    color = colorResource(id = R.color.green_primary),
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        if (showOnlinePill) {
            OnlineStatusPill(isOnline = isOnline)
        }
    }
}

@Preview
@Composable
fun LessonScreenPreview() {
    LessonScreen(
        content = LessonContent(
            lessonTitle = "Fractions - Lesson 1",
            topicTitle = "What are Fractions?",
            currentStep = 1,
            totalSteps = 5,
            illustration = LessonIllustration.FractionIllustration("1", "2", 0.5f, "Half of a circle = 1/2"),
            description = buildAnnotatedString { append("A fraction represents a part of a whole.") },
            exampleText = buildAnnotatedString { append("Eating 1 slice of a 4-slice pizza is 1/4.") }
        )
    )
}
