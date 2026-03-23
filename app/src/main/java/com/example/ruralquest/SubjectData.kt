package com.example.ruralquest

import androidx.compose.ui.graphics.Color

data class SubjectData(
    val title: String,
    val subtitle: String,
    val progress: Float,
    val progressText: String,
    val iconRes: Int,
    val color: Color,
    val bgColor: Color
)
