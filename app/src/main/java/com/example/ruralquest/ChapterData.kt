package com.example.ruralquest

data class ChapterData(
    val id: Int = -1,
    val number: Int,
    val title: String,
    val lessons: String,
    val progress: Float,
    val isCompleted: Boolean = false,
    val isOffline: Boolean = false,
    val isInProgress: Boolean = false,
    val badge: String? = null
)
