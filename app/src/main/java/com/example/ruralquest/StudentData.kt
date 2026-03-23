package com.example.ruralquest

import androidx.compose.ui.graphics.Color

enum class AttendanceStatus { NONE, PRESENT, ABSENT }

data class StudentDetailData(
    val id: String,
    val name: String,
    val lastActive: String,
    val level: String,
    val progress: Float,
    val avatarColor: Color
)

data class StudentAttendance(
    val id: String,
    val name: String,
    val rollNo: String,
    val initials: String,
    val avatarColor: Color,
    val status: AttendanceStatus = AttendanceStatus.NONE
)

object StudentDataProvider {
    fun getStudentsForGrade(grade: String): List<StudentDetailData> {
        return when (grade) {
            "8" -> listOf(
                StudentDetailData("VQ-2026001", "Rahul Kumar", "2 min ago", "High", 0.92f, Color(0xFFEC407A)),
                StudentDetailData("VQ-2026002", "Ananya Singh", "5 min ago", "High", 0.88f, Color(0xFF42A5F5)),
                StudentDetailData("VQ-2026003", "Priya Sharma", "15 min ago", "High", 0.85f, Color(0xFF7E57C2)),
                StudentDetailData("VQ-2026004", "Vikram Patel", "30 min ago", "High", 0.82f, Color(0xFF26A69A)),
                StudentDetailData("VQ-2026005", "Sneha Reddy", "1 hour ago", "Medium", 0.72f, Color(0xFFFF7043)),
                StudentDetailData("VQ-2026006", "Arjun Nair", "2 hours ago", "Medium", 0.68f, Color(0xFF8D6E63)),
                StudentDetailData("VQ-2026007", "Kavya Iyer", "3 hours ago", "Low", 0.45f, Color(0xFF5C6BC0)),
                StudentDetailData("VQ-2026008", "Rohan Das", "1 day ago", "Low", 0.38f, Color(0xFF00C853))
            )
            "9" -> listOf(
                StudentDetailData("VQ-2026009", "Amit Sharma", "10 min ago", "High", 0.95f, Color(0xFF42A5F5)),
                StudentDetailData("VQ-2026010", "Sofia Khan", "20 min ago", "High", 0.91f, Color(0xFFEC407A)),
                StudentDetailData("VQ-2026011", "Rajesh Gupta", "45 min ago", "Medium", 0.78f, Color(0xFF26A69A)),
                StudentDetailData("VQ-2026012", "Meera Rao", "2 hours ago", "Medium", 0.74f, Color(0xFFFF7043)),
                StudentDetailData("VQ-2026013", "Zaid Ahmed", "4 hours ago", "Medium", 0.70f, Color(0xFF7E57C2)),
                StudentDetailData("VQ-2026014", "Isha Verma", "5 hours ago", "Medium", 0.65f, Color(0xFF5C6BC0)),
                StudentDetailData("VQ-2026015", "Kartik Somani", "10 hours ago", "Low", 0.48f, Color(0xFF42A5F5)),
                StudentDetailData("VQ-2026016", "Deepika J.", "12 hours ago", "Low", 0.41f, Color(0xFFEC407A))
            )
            "10" -> listOf(
                StudentDetailData("VQ-2026017", "Sanjay Mehra", "5 min ago", "High", 0.98f, Color(0xFF00C853)),
                StudentDetailData("VQ-2026018", "Anita Desai", "15 min ago", "Medium", 0.76f, Color(0xFFEC407A)),
                StudentDetailData("VQ-2026019", "Pranav Sethi", "1 hour ago", "Medium", 0.72f, Color(0xFF42A5F5)),
                StudentDetailData("VQ-2026020", "Divya Bhat", "3 hours ago", "Medium", 0.68f, Color(0xFFFF7043)),
                StudentDetailData("VQ-2026021", "Sahil Kumar", "6 hours ago", "Low", 0.52f, Color(0xFF7E57C2)),
                StudentDetailData("VQ-2026022", "Tanvi Shah", "8 hours ago", "Low", 0.48f, Color(0xFF5C6BC0)),
                StudentDetailData("VQ-2026023", "Yash Vardhan", "15 hours ago", "Low", 0.42f, Color(0xFF00C853)),
                StudentDetailData("VQ-2026024", "Pooja Nair", "1 day ago", "Low", 0.35f, Color(0xFFEC407A))
            )
            else -> emptyList()
        }
    }

    fun getAttendanceForGrade(grade: String): List<StudentAttendance> {
        val students = getStudentsForGrade(grade)
        return students.mapIndexed { index, student ->
            val rollSuffix = if (index + 1 < 10) "0${index + 1}" else "${index + 1}"
            val names = student.name.split(" ")
            val initials = if (names.size >= 2) "${names[0][0]}${names[1][0]}" else "${names[0][0]}"
            StudentAttendance(
                id = (index + 1).toString(),
                name = student.name,
                rollNo = "Roll No. $rollSuffix",
                initials = initials,
                avatarColor = student.avatarColor
            )
        }
    }
}
