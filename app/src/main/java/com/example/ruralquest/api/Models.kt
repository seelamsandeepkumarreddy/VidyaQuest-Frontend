package com.example.ruralquest.api

import com.google.gson.annotations.SerializedName
import androidx.compose.ui.graphics.Color
import com.example.ruralquest.R

// ─── Request Bodies ───────────────────────────────────────────────────────────

data class RegisterRequest(
    @SerializedName("full_name")         val fullName: String,
    @SerializedName("email")             val email: String,
    @SerializedName("password")          val password: String,
    @SerializedName("role")              val role: String,
    @SerializedName("school_name")       val schoolName: String,
    @SerializedName("grade")             val grade: String? = null,
    @SerializedName("subject_expertise") val subjectExpertise: String? = null,
    @SerializedName("experience")        val experience: String? = null
)

data class LoginRequest(
    @SerializedName("email")    val email: String,
    @SerializedName("password") val password: String
)

data class UpdateUserRequest(
    @SerializedName("full_name") val fullName: String,
    @SerializedName("email")     val email: String,
    @SerializedName("role")      val role: String,
    @SerializedName("details")   val details: String // grade or subject
)

data class ForgotPasswordRequest(
    @SerializedName("email") val email: String
)

data class VerifyOtpRequest(
    @SerializedName("email") val email: String,
    @SerializedName("otp")   val otp: String
)

data class ResetPasswordRequest(
    @SerializedName("email")    val email: String,
    @SerializedName("password") val password: String
)

data class ChangePasswordRequest(
    @SerializedName("email")            val email: String,
    @SerializedName("current_password")  val currentPassword: String,
    @SerializedName("new_password")      val newPassword: String
)

data class ChatRequest(
    @SerializedName("question") val question: String
)

data class ChatResponse(
    @SerializedName("answer") val answer: String
)

// ─── Response Bodies ──────────────────────────────────────────────────────────

data class ApiResponse<T>(
    @SerializedName("status") val status: String,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: T? = null
)

data class AuthResponse(
    @SerializedName("status")  val status: String,
    @SerializedName("message") val message: String,
    @SerializedName("user")    val user: UserData? = null
)

data class UserData(
    @SerializedName("id")                val id: String,
    @SerializedName("full_name")         val fullName: String,
    @SerializedName("email")             val email: String,
    @SerializedName("role")              val role: String,
    @SerializedName("grade")             val grade: String? = null,
    @SerializedName("school_name")       val schoolName: String? = null,
    @SerializedName("subject_expertise") val subjectExpertise: String? = null,
    @SerializedName("experience")        val experience: String? = null,
    @SerializedName("must_change_password") val mustChangePassword: Boolean = false
)

// ─── Progress Models ─────────────────────────────────────────────────────────

data class SaveProgressRequest(
    @SerializedName("user_id") val userId: String,
    @SerializedName("grade") val grade: String,
    @SerializedName("subject") val subject: String,
    @SerializedName("chapter") val chapter: String,
    @SerializedName("score") val score: Int,
    @SerializedName("badge") val badge: String?,
    @SerializedName("xp") val xp: Int,
    @SerializedName("is_offline") val isOffline: Boolean = false
)

data class SaveStudyTimeRequest(
    @SerializedName("user_id") val userId: String,
    val minutes: Int
)

data class ProgressResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: ProgressData? = null,
    @SerializedName("message") val message: String? = null
)

data class ProgressData(
    @SerializedName("total_xp") val totalXp: Int,
    @SerializedName("perfect_quizzes") val perfectQuizzes: Int,
    @SerializedName("high_accuracy_quizzes") val highAccuracyQuizzes: Int,
    @SerializedName("average_accuracy") val averageAccuracy: Int,
    @SerializedName("quiz_count") val quizCount: Int,
    @SerializedName("total_study_time") val totalStudyTime: Int,
    @SerializedName("weekly_xp") val weeklyXp: Int,
    @SerializedName("weekly_xp_days") val weeklyXpDays: List<Int>? = null,
    @SerializedName("completed_chapters") val completedChapters: Map<String, List<String>>, // grade-subject -> List<chapter>
    @SerializedName("earned_badges") val earnedBadges: Map<String, Map<String, String>>, // subject -> chapter -> badge
    @SerializedName("subject_mastery") val subjectMastery: Map<String, Float>? = null
)

data class StudentDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("role") val role: String,
    @SerializedName("grade") val grade: String?,
    @SerializedName("avg_accuracy") val avgAccuracy: Int = 0,
    @SerializedName("progress") val progress: Float = 0.0f
)

data class StudentsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<StudentDto>
)

// ─── Admin Models ────────────────────────────────────────────────────────────

data class ActivityDto(
    @SerializedName("title") val title: String,
    @SerializedName("desc") val desc: String,
    @SerializedName("time") val time: String
)

data class AttendanceHistoryDto(
    @SerializedName("date_str") val dateStr: String,
    @SerializedName("day_name") val dayName: String,
    @SerializedName("total") val total: Int,
    @SerializedName("present") val present: Int
)

data class AdminStatsData(
    @SerializedName("student_count") val studentCount: Int,
    @SerializedName("teacher_count") val teacherCount: Int,
    @SerializedName("avg_accuracy") val avgAccuracy: Int,
    @SerializedName("school_progress") val schoolProgress: Float = 0f,
    @SerializedName("quiz_completion_rate") val quizCompletionRate: Float = 0f,
    @SerializedName("daily_active_users") val dailyActiveUsers: Float = 0f,
    @SerializedName("recent_activities") val recentActivities: List<ActivityDto>
)

data class AdminStatsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: AdminStatsData? = null,
    @SerializedName("message") val message: String? = null
)

// phase 2 models
data class AdminUserDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("role") val role: String,
    @SerializedName("details") val details: String,
    @SerializedName("status") val status: String
)

data class AdminUsersResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<AdminUserDto>
)

data class UserDetailDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("role") val role: String,
    @SerializedName("email") val email: String,
    @SerializedName("status") val status: String,
    @SerializedName("created_at") val createdAt: String,
    // Student specific
    @SerializedName("grade") val grade: String? = null,
    @SerializedName("school_name") val schoolName: String? = null,
    @SerializedName("total_xp") val totalXp: Int? = null,
    @SerializedName("perfect_quizzes") val perfectQuizzes: Int? = null,
    @SerializedName("high_accuracy") val highAccuracy: Int? = null,
    @SerializedName("quiz_count") val quizCount: Int? = null,
    @SerializedName("chapters_completed") val chaptersCompleted: Int? = null,
    @SerializedName("study_time") val studyTime: Int? = null,
    // Teacher specific
    @SerializedName("assigned_grade") val assignedGrade: String? = null,
    @SerializedName("subject_expertise") val subjectExpertise: String? = null,
    @SerializedName("experience") val experience: String? = null
)

data class UserDetailResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: UserDetailDto? = null,
    @SerializedName("message") val message: String? = null
)

data class RecentContentDto(
    @SerializedName("title") val title: String,
    @SerializedName("subject") val subject: String,
    @SerializedName("type") val type: String,
    @SerializedName("time") val time: String
)

data class RecentContentResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<RecentContentDto>
)

data class MonthlyGrowthDto(
    @SerializedName("month") val month: String,
    @SerializedName("count") val count: Int
)

data class EngagementMetricsDto(
    @SerializedName("retention") val retention: Int,
    @SerializedName("quiz_completion") val quizCompletion: Int,
    @SerializedName("offline_usage") val offlineUsage: Int
)

data class SystemHealthDto(
    @SerializedName("server_status") val serverStatus: String = "Unknown",
    @SerializedName("db_status") val dbStatus: String = "Unknown",
    @SerializedName("storage_pct") val storagePct: Int = 0,
    @SerializedName("total_records") val totalRecords: Int = 0
)

data class DetailedAnalyticsData(
    @SerializedName("total_users") val totalUsers: Int,
    @SerializedName("active_today") val activeToday: Int,
    @SerializedName("lessons_taken") val lessonsTaken: Int,
    @SerializedName("avg_session") val avgSession: Int,
    @SerializedName("growth") val growth: List<MonthlyGrowthDto>,
    @SerializedName("engagement") val engagement: EngagementMetricsDto,
    @SerializedName("system_health") val systemHealth: SystemHealthDto? = null
)

data class DetailedAnalyticsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: DetailedAnalyticsData
)

data class AdminAttendanceSummaryDto(
    @SerializedName("overall_rate") val overallRate: Int
)

data class AdminAttendanceResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: AdminAttendanceSummaryDto
)

data class AdminNotificationDto(
    @SerializedName("type") val type: String,
    @SerializedName("title") val title: String,
    @SerializedName("message") val message: String,
    @SerializedName("time") val time: String
)

data class AdminNotificationsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<AdminNotificationDto>
)

// ─── Course Content Models ───────────────────────────────────────────────────

data class SubjectDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("subtitle") val subtitle: String,
    @SerializedName("icon_res") val iconRes: String,
    @SerializedName("tint_color") val tintColor: String,
    @SerializedName("bg_color") val bgColor: String
)

data class SubjectsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<SubjectDto>
)

data class ChapterDto(
    @SerializedName("id") val id: Int,
    @SerializedName("number") val number: Int,
    @SerializedName("title") val title: String,
    @SerializedName("lessons") val lessons: String,
    @SerializedName("is_offline") val isOffline: Boolean,
    @SerializedName("pdf_url") val pdfUrl: String?
)

data class ChaptersResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<ChapterDto>
)

data class QuestionDto(
    @SerializedName("id") val id: Int,
    @SerializedName("text") val text: String,
    @SerializedName("options") val options: List<String>,
    @SerializedName("correct_option_index") val correctOptionIndex: Int,
    @SerializedName("review_text") val reviewText: String?
)

data class QuizQuestionsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<QuestionDto>
)

// ─── Course Content Creation Models ──────────────────────────────────────────

data class CreateChapterRequest(
    @SerializedName("subject_id") val subjectId: Int,
    @SerializedName("chapter_number") val chapterNumber: Int,
    @SerializedName("title") val title: String,
    @SerializedName("lessons_count") val lessonsCount: Int = 0
)

data class CreateChapterResponse(
    @SerializedName("status") val status: String,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: ChapterIdContainer? = null
)

data class ChapterIdContainer(
    @SerializedName("id") val id: Int
)

data class CreateQuizRequest(
    @SerializedName("chapter_id") val chapterId: Int,
    @SerializedName("questions") val questions: List<QuestionRequest>
)

data class QuestionRequest(
    @SerializedName("text") val text: String,
    @SerializedName("options") val options: List<String>,
    @SerializedName("correct_option_index") val correctOptionIndex: Int,
    @SerializedName("review_text") val reviewText: String? = null
)

data class UploadPdfResponse(
    @SerializedName("status") val status: String,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: PdfUrlContainer? = null
)

data class PdfUrlContainer(
    @SerializedName("url") val url: String
)

// Leaderboard
data class LeaderboardEntry(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("xp") val xp: Int,
    @SerializedName("streak") val streak: Int = 0
)

data class LeaderboardResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<LeaderboardEntry>
)

// Daily Challenge
data class CreateChallengeRequest(
    @SerializedName("author_id") val authorId: String,
    @SerializedName("grade") val grade: String,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String,
    @SerializedName("questions") val questions: List<QuestionDto>,
    @SerializedName("expires_at") val expiresAt: String? = null
)

data class DailyChallengeDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String,
    @SerializedName("questions") val questions: List<QuestionDto>,
    @SerializedName("expires_at") val expiresAt: String?
)

data class DailyChallengeResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: DailyChallengeDto?
)

// ─── Notification Models ─────────────────────────────────────────────────────

data class NotificationDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("message") val message: String,
    @SerializedName("type") val type: String,
    @SerializedName("timestamp") val timestamp: Long,
    @SerializedName("target_grade") val targetGrade: String,
    @SerializedName("target_user_id") val targetUserId: String? = null,
    @SerializedName("target_role") val targetRole: String? = null
)

data class NotificationsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<NotificationDto>
)

// ─── Analytics Models ──────────────────────────────────────────────────────────

data class GradeAnalyticsData(
    @SerializedName("student_count") val studentCount: Int,
    @SerializedName("average_accuracy") val averageAccuracy: Int,
    @SerializedName("lessons_completed") val lessonsCompleted: Int,
    @SerializedName("total_study_time") val totalStudyTime: Int,
    @SerializedName("low_performers_count") val lowPerformersCount: Int = 0,
    @SerializedName("subject_performance") val subjectPerformance: Map<String, Float> = emptyMap(),
    @SerializedName("performance_distribution") val performanceDistribution: Map<String, Int> = emptyMap()
)

data class GradeAnalyticsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: GradeAnalyticsData? = null
)

// ─── Settings Models ───────────────────────────────────────────────────────────

data class UserSettingsRequest(
    @SerializedName("user_id") val userId: String,
    @SerializedName("settings") val settings: Map<String, Any>
)

data class UserSettingsResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: Map<String, Any>? = null
)
data class ActivityItem(
    val title: String,
    val desc: String,
    val time: String,
    val icon: Int = R.drawable.ic_profile,
    val color: Color = Color(0xFF1565C0)
)

data class AdminStats(
    val studentCount: Int = 0,
    val teacherCount: Int = 0,
    val avgAccuracy: Int = 0,
    val schoolProgress: Float = 0f,
    val quizCompletionRate: Float = 0f,
    val dailyActiveUsers: Float = 0f,
    val recentActivities: List<ActivityItem> = emptyList()
)

data class RecentUpload(
    val title: String,
    val subject: String,
    val type: String,
    val time: String,
    val iconRes: Int,
    val iconColor: Color,
    val bgColor: Color
)
