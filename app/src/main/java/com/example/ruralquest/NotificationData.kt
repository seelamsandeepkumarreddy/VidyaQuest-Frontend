package com.example.ruralquest

import androidx.compose.ui.graphics.Color

enum class NotificationType {
    Assignment,
    Announcement,
    Attendance,
    Quiz,
    Content
}

data class NotificationData(
    val id: Int,
    val title: String,
    val message: String,
    val type: NotificationType,
    val timestamp: Long,
    val targetGrade: String,
    val targetUserId: String? = null,
    val targetRole: String? = null,
    val isRead: Boolean = false
)

fun getNotificationIcon(type: NotificationType): Int {
    return when (type) {
        NotificationType.Assignment -> R.drawable.ic_assignment
        NotificationType.Announcement -> R.drawable.ic_announcement
        NotificationType.Attendance -> R.drawable.ic_profile
        NotificationType.Quiz -> R.drawable.ic_calculator
        NotificationType.Content -> R.drawable.ic_book_icon
    }
}

fun getNotificationColor(type: NotificationType): Color {
    return when (type) {
        NotificationType.Assignment -> Color(0xFF673AB7) // Purple
        NotificationType.Announcement -> Color(0xFF2196F3) // Blue
        NotificationType.Attendance -> Color(0xFF4CAF50) // Green
        NotificationType.Quiz -> Color(0xFFFF9800) // Orange
        NotificationType.Content -> Color(0xFFE91E63) // Pink
    }
}
