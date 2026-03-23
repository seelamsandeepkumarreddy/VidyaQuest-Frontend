package com.example.ruralquest.api

import retrofit2.Response
import com.google.gson.annotations.SerializedName
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.Path

interface ApiService {
    @POST("api/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("api/forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): Response<AuthResponse>

    @POST("api/verify-otp")
    suspend fun verifyOtp(@Body request: VerifyOtpRequest): Response<AuthResponse>

    @POST("api/reset-password")
    suspend fun resetPassword(@Body request: ResetPasswordRequest): Response<AuthResponse>

    @POST("api/change-password")
    suspend fun changePassword(@Body request: ChangePasswordRequest): Response<AuthResponse>

    @POST("api/chatbot/ask")
    suspend fun askChatbot(@Body request: ChatRequest): Response<ChatResponse>

    @POST("api/progress/save")
    suspend fun saveProgress(@Body request: SaveProgressRequest): Response<ProgressResponse>

    @GET("api/progress/{user_id}")
    suspend fun getProgress(@Path("user_id") userId: String): Response<ProgressResponse>

    @POST("api/study/save")
    suspend fun saveStudyTime(@Body request: SaveStudyTimeRequest): Response<Void>

    @GET("api/students/{grade}")
    suspend fun getStudentsByGrade(@Path("grade") grade: String): Response<StudentsResponse>

    @GET("api/admin/stats")
    suspend fun getAdminStats(): Response<AdminStatsResponse>

    @GET("api/admin/users")
    suspend fun getAdminUsers(): Response<AdminUsersResponse>

    @GET("api/admin/users/{userId}")
    suspend fun getAdminUserDetail(@Path("userId") userId: String): Response<UserDetailResponse>

    @POST("api/admin/approve-user/{userId}")
    suspend fun approveUser(@Path("userId") userId: String): Response<ApiResponse<String>>

    @PUT("api/admin/users/{user_id}")
    suspend fun updateUser(@Path("user_id") userId: String, @Body request: UpdateUserRequest): Response<ApiResponse<String>>

    @DELETE("api/admin/users/{user_id}")
    suspend fun deleteUser(@Path("user_id") userId: String): Response<ApiResponse<String>>

    @GET("api/admin/content/recent")
    suspend fun getRecentContent(): Response<RecentContentResponse>

    @GET("api/admin/analytics/detailed")
    suspend fun getDetailedAnalytics(): Response<DetailedAnalyticsResponse>

    @GET("api/admin/attendance/summary")
    suspend fun getAdminAttendanceSummary(): Response<AdminAttendanceResponse>

    @GET("api/admin/notifications")
    suspend fun getAdminNotifications(): Response<AdminNotificationsResponse>

    @GET("api/courses/subjects/{grade}")
    suspend fun getSubjects(@Path("grade") grade: String): Response<SubjectsResponse>

    @GET("api/courses/chapters/{subject_id}")
    suspend fun getChapters(@Path("subject_id") subjectId: Int): Response<ChaptersResponse>

    @GET("api/courses/quizzes/{chapter_id}")
    suspend fun getQuiz(@Path("chapter_id") chapterId: Int): Response<QuizQuestionsResponse>

    @GET("api/leaderboard/{grade}")
    suspend fun getLeaderboard(@Path("grade") grade: String): Response<LeaderboardResponse>

    @POST("api/courses/challenges")
    suspend fun createDailyChallenge(@Body request: CreateChallengeRequest): Response<Void>

    @GET("api/courses/challenges/{grade}")
    suspend fun getActiveChallenge(@Path("grade") grade: String): Response<DailyChallengeResponse>

    @GET("api/announcements/{grade}")
    suspend fun getNotifications(
        @Path("grade") grade: String,
        @retrofit2.http.Query("role") role: String,
        @retrofit2.http.Query("user_id") userId: String? = null
    ): Response<NotificationsResponse>

    @GET("api/analytics/grade/{grade}")
    suspend fun getGradeAnalytics(@Path("grade") grade: String): Response<GradeAnalyticsResponse>

    @GET("api/user/settings/{user_id}")
    suspend fun getUserSettings(@Path("user_id") userId: String): Response<UserSettingsResponse>

    @POST("api/user/settings")
    suspend fun updateUserSettings(@Body request: UserSettingsRequest): Response<UserSettingsResponse>

    @POST("api/attendance")
    suspend fun submitAttendance(@Body request: AttendanceRequest): Response<Void>

    @GET("api/attendance/history/{grade}")
    suspend fun getAttendanceHistory(@Path("grade") grade: String): Response<AttendanceHistoryResponse>

    @POST("api/assignments")
    suspend fun createAssignment(@Body request: AssignmentRequest): Response<Void>

    @GET("api/assignments/{grade}")
    suspend fun getAssignments(@Path("grade") grade: String): Response<AssignmentsResponse>


    @POST("api/announcements")
    suspend fun createAnnouncement(@Body request: AnnouncementRequest): Response<Void>

    @POST("api/courses/chapters")
    suspend fun createChapter(@Body request: CreateChapterRequest): Response<CreateChapterResponse>

    @POST("api/courses/quizzes")
    suspend fun createQuiz(@Body request: CreateQuizRequest): Response<Void>

    @retrofit2.http.Multipart
    @POST("api/courses/upload-pdf")
    suspend fun uploadPdf(
        @retrofit2.http.Part file: okhttp3.MultipartBody.Part
    ): Response<UploadPdfResponse>

    @retrofit2.http.Multipart
    @POST("api/courses/upload-lesson")
    suspend fun uploadLesson(
        @retrofit2.http.Part("subject_id") subjectId: okhttp3.RequestBody,
        @retrofit2.http.Part("grade") grade: okhttp3.RequestBody,
        @retrofit2.http.Part("chapter_number") chapterNumber: okhttp3.RequestBody,
        @retrofit2.http.Part("title") title: okhttp3.RequestBody,
        @retrofit2.http.Part("lessons_count") lessonsCount: okhttp3.RequestBody,
        @retrofit2.http.Part file: okhttp3.MultipartBody.Part
    ): Response<UploadedLessonResponse>

    @POST("api/courses/upload-quiz")
    suspend fun uploadQuiz(@Body request: QuizRequest): Response<UploadedQuizResponse>
    @POST("api/admin/create-user")
    suspend fun adminCreateUser(@Body request: AdminCreateUserRequest): Response<ApiResponse<String>>
}

data class AdminCreateUserRequest(
    val full_name: String,
    val email: String,
    val role: String,
    val password: String,
    val grade: String? = null,
    val school_name: String? = null,
    val subject_expertise: String? = null,
    val experience: String? = null
)

data class AttendanceHistoryResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: List<AttendanceHistoryDto>
)

data class AssignmentsResponse(
    val status: String,
    val data: List<AssignmentDataDto>
)

data class AssignmentDataDto(
    val id: Int,
    val author_id: String,
    val author_name: String,
    val subject: String,
    val title: String,
    val description: String?,
    val due_date: String?,
    val created_at: String?
)

data class AttendanceRequest(
    val teacher_id: String,
    val grade: String,
    val date: String? = null,
    val absent_students: List<Pair<String, String>>? = null
)

data class AssignmentRequest(
    val author_id: String,
    val grade: String,
    val subject: String,
    val chapter: String?,
    val title: String,
    val description: String,
    val due_date: String
)

data class AnnouncementRequest(
    val author_id: String? = null,
    val target_grade: String? = null,
    val content: String,
    val target_user_id: String? = null
)

data class QuizRequest(
    val subjectId: Int,
    val grade: String,
    val chapterNumber: String,
    val title: String,
    val questions: List<QuestionRequest>
)

data class UploadedLessonResponse(
    val status: String,
    val title: String,
    val subject: String,
    val grade: String
)

data class UploadedQuizResponse(
    val status: String,
    val title: String,
    val subject: String,
    val grade: String
)
