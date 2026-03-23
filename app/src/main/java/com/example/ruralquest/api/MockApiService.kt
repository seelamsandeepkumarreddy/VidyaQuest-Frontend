package com.example.ruralquest.api

import retrofit2.Response
import kotlinx.coroutines.delay
import com.example.ruralquest.api.ApiResponse

/**
 * A Mock implementation of ApiService that runs locally on the phone.
 * No network connection required.
 */
class MockApiService : ApiService {

    override suspend fun register(request: RegisterRequest): Response<AuthResponse> {
        // Return a successful registration response
        val mockId = "VQ-2026${(100..999).random()}"
        val userData = UserData(
            id = mockId,
            fullName = request.fullName,
            email = request.email,
            role = request.role,
            grade = request.grade,
            schoolName = request.schoolName,
            subjectExpertise = request.subjectExpertise,
            experience = request.experience
        )
        return Response.success(AuthResponse("success", "Registration successful (Mock)", userData))
    }

    override suspend fun login(request: LoginRequest): Response<AuthResponse> {
        // Simple mock login: any generic email works
        val userData = UserData(
            id = "VQ-2026001",
            fullName = "Mock User",
            email = request.email,
            role = "student",
            grade = "8",
            schoolName = "Mock School"
        )
        return Response.success(AuthResponse("success", "Login successful (Mock)", userData))
    }

    override suspend fun forgotPassword(request: ForgotPasswordRequest): Response<AuthResponse> {
        return Response.success(AuthResponse("success", "OTP sent to ${request.email} (Mock)"))
    }

    override suspend fun verifyOtp(request: VerifyOtpRequest): Response<AuthResponse> {
        return Response.success(AuthResponse("success", "OTP verified (Mock)"))
    }

    override suspend fun resetPassword(request: ResetPasswordRequest): Response<AuthResponse> {
        return Response.success(AuthResponse("success", "Password reset successful (Mock)"))
    }

    override suspend fun changePassword(request: ChangePasswordRequest): Response<AuthResponse> {
        return Response.success(AuthResponse("success", "Password changed successfully"))
    }

    override suspend fun askChatbot(request: ChatRequest): Response<ChatResponse> {
        // Simple rule-based mock response
        val answer = when {
            request.question.contains("rational numbers", ignoreCase = true) -> 
                "Rational numbers are numbers that can be expressed as a fraction p/q, where p and q are integers and q != 0."
            request.question.contains("photosynthesis", ignoreCase = true) -> 
                "Photosynthesis is the process by which green plants use sunlight to synthesize nutrients from carbon dioxide and water."
            else -> "That's a great question! Let me find the best educational guidance for that."
        }
        return Response.success(ChatResponse(answer))
    }

    override suspend fun saveProgress(request: SaveProgressRequest): Response<ProgressResponse> {
        return Response.success(ProgressResponse("success", message = "Progress saved locally (Mock)"))
    }

    override suspend fun getProgress(userId: String): Response<ProgressResponse> {
        // Return empty progress or some mock data
        val emptyProgress = ProgressData(
            totalXp = 0,
            perfectQuizzes = 0,
            highAccuracyQuizzes = 0,
            averageAccuracy = 0,
            quizCount = 0,
            totalStudyTime = 0,
            weeklyXp = 0,
            completedChapters = emptyMap(),
            earnedBadges = emptyMap()
        )
        return Response.success(ProgressResponse("success", data = emptyProgress))
    }

    override suspend fun saveStudyTime(request: SaveStudyTimeRequest): Response<Void> {
        return Response.success(null)
    }

    override suspend fun getStudentsByGrade(grade: String): Response<StudentsResponse> {
        // Return some dummy mock data
        val mockStudents = listOf(
            StudentDto("VQ-2026001", "Mock Student 1", "student", grade),
            StudentDto("VQ-2026002", "Mock Student 2", "student", grade)
        )
        return Response.success(StudentsResponse("success", mockStudents))
    }

    override suspend fun getAdminStats(): Response<AdminStatsResponse> {
        val mockData = AdminStatsData(
            studentCount = 150,
            teacherCount = 12,
            avgAccuracy = 78,
            recentActivities = listOf(
                ActivityDto("Mock Activity", "Something happened in mock mode", "1 hour ago")
            )
        )
        return Response.success(AdminStatsResponse("success", mockData))
    }

    override suspend fun getAdminUsers(): Response<AdminUsersResponse> {
        val mockUsers = listOf(
            AdminUserDto("1", "Rahul Kumar", "rahul@example.com", "Student", "Grade 5A", "active"),
            AdminUserDto("2", "Mrs. Lakshmi Devi", "lakshmi@example.com", "Teacher", "Mathematics", "active"),
            AdminUserDto("3", "Ananya Singh", "ananya@example.com", "Student", "Grade 5A", "active"),
            AdminUserDto("4", "Mr. Suresh Patel", "suresh@example.com", "Teacher", "Science", "active")
        )
        return Response.success(AdminUsersResponse("success", mockUsers))
    }

    override suspend fun getAdminUserDetail(userId: String): Response<UserDetailResponse> {
        val mockDetail = UserDetailDto(
            id = userId,
            name = "Mock User $userId",
            role = "student",
            email = "mock@example.com",
            status = "active",
            createdAt = "2026-01-01",
            grade = "8",
            schoolName = "Rural Quest Academy",
            totalXp = 1200,
            perfectQuizzes = 5,
            highAccuracy = 85,
            quizCount = 15,
            chaptersCompleted = 4,
            studyTime = 600
        )
        return Response.success(UserDetailResponse("success", mockDetail))
    }

    override suspend fun approveUser(userId: String): Response<ApiResponse<String>> {
        return Response.success(ApiResponse("success", "Mock User Approved", "OK"))
    }

    override suspend fun deleteUser(userId: String): Response<ApiResponse<String>> {
        return Response.success(ApiResponse("success", "Mock User Deleted", "OK"))
    }

    override suspend fun updateUser(userId: String, request: UpdateUserRequest): Response<ApiResponse<String>> {
        return Response.success(ApiResponse("success", "Mock User Updated", "OK"))
    }

    override suspend fun getRecentContent(): Response<RecentContentResponse> {
        val mockContent = listOf(
            RecentContentDto("Fractions Lesson 3", "Mathematics", "Lesson", "2 hours ago"),
            RecentContentDto("Chapter 5 Quiz", "Mathematics", "Quiz", "1 day ago"),
            RecentContentDto("Energy Basics", "Science", "Lesson", "2 days ago")
        )
        return Response.success(RecentContentResponse("success", mockContent))
    }

    override suspend fun getDetailedAnalytics(): Response<DetailedAnalyticsResponse> {
        val mockAnalytics = DetailedAnalyticsData(
            totalUsers = 450,
            activeToday = 385,
            lessonsTaken = 1200,
            avgSession = 25,
            growth = listOf(
                MonthlyGrowthDto("Jan", 320),
                MonthlyGrowthDto("Feb", 350),
                MonthlyGrowthDto("Mar", 380),
                MonthlyGrowthDto("Apr", 410),
                MonthlyGrowthDto("May", 450)
            ),
            engagement = EngagementMetricsDto(78, 65, 42)
        )
        return Response.success(DetailedAnalyticsResponse("success", mockAnalytics))
    }

    override suspend fun getAdminAttendanceSummary(): Response<AdminAttendanceResponse> {
        return Response.success(AdminAttendanceResponse("success", AdminAttendanceSummaryDto(85)))
    }

    override suspend fun getAdminNotifications(): Response<AdminNotificationsResponse> {
        val mockNotifications = listOf(
            AdminNotificationDto("System", "Teacher Joined", "Mrs. Lakshmi Devi joined the platform", "2h ago"),
            AdminNotificationDto("Bulletin", "New Announcement", "School reopens on Monday", "4h ago"),
            AdminNotificationDto("System", "Server Health", "All systems are running optimally", "1d ago")
        )
        return Response.success(AdminNotificationsResponse("success", mockNotifications))
    }

    override suspend fun getSubjects(grade: String): Response<SubjectsResponse> {
        val mockSubjects = listOf(
            SubjectDto(1, "Mathematics", "15 Chapters", "ic_calculator", "#2196F3", "#E3F2FD"),
            SubjectDto(2, "Science", "18 Chapters", "ic_flask", "#4CAF50", "#E8F5E9"),
            SubjectDto(3, "English", "10 Chapters", "ic_book_icon", "#9C27B0", "#F3E5F5")
        )
        return Response.success(SubjectsResponse("success", mockSubjects))
    }

    override suspend fun getChapters(subjectId: Int): Response<ChaptersResponse> {
        val mockChapters = listOf(
            ChapterDto(1, 1, "Mock Chapter 1", "2 Lessons", true, null),
            ChapterDto(2, 2, "Mock Chapter 2", "2 Lessons", false, null)
        )
        return Response.success(ChaptersResponse("success", mockChapters))
    }

    override suspend fun getQuiz(chapterId: Int): Response<QuizQuestionsResponse> {
        val mockQuestions = listOf(
            QuestionDto(1, "What is 2 + 2 in Mock mode?", listOf("3", "4", "5", "6"), 1, "Basic arithmetic.")
        )
        return Response.success(QuizQuestionsResponse("success", mockQuestions))
    }

    override suspend fun getLeaderboard(grade: String): Response<LeaderboardResponse> {
        val mockEntries = listOf(
            LeaderboardEntry("VQ-2026001", "Mock Student A", 500),
            LeaderboardEntry("VQ-2026002", "Mock Student B", 350),
            LeaderboardEntry("VQ-2026003", "Mock Student C", 200)
        )
        return Response.success(LeaderboardResponse("success", mockEntries))
    }

    override suspend fun createDailyChallenge(request: CreateChallengeRequest): Response<Void> {
        return Response.success(null)
    }

    override suspend fun getActiveChallenge(grade: String): Response<DailyChallengeResponse> {
        val mockChallenge = DailyChallengeDto(
            id = 1,
            title = "Mock Daily Challenge - Grade $grade",
            description = "This is a mock daily challenge description.",
            questions = listOf(
                QuestionDto(1, "Mock Question 1?", listOf("A", "B", "C", "D"), 0, "Reason 1"),
                QuestionDto(2, "Mock Question 2?", listOf("A", "B", "C", "D"), 1, "Reason 2")
            ),
            expiresAt = "2026-12-31T23:59:59Z"

        )
        return Response.success(DailyChallengeResponse("success", mockChallenge))
    }

    override suspend fun getNotifications(
        grade: String,
        role: String,
        userId: String?
    ): Response<NotificationsResponse> {
        delay(600)
        val mockNotifications = listOf(
            NotificationDto(
                id = 1,
                title = "Welcome to RuralQuest",
                message = "Explore your chapters and start learning!",
                type = "system",
                timestamp = System.currentTimeMillis(),
                targetGrade = grade
            ),
            NotificationDto(
                id = 2,
                title = "New Challenge Available",
                message = "A new daily challenge for Grade $grade is ready!",
                type = "challenge",
                timestamp = System.currentTimeMillis() - 3600000,
                targetGrade = grade
            )
        )
        return Response.success(NotificationsResponse("success", mockNotifications))
    }

    override suspend fun getGradeAnalytics(grade: String): Response<GradeAnalyticsResponse> {
        delay(800)
        return Response.success(GradeAnalyticsResponse("success", GradeAnalyticsData(42, 78, 156, 124, 3)))
    }

    override suspend fun getUserSettings(userId: String): Response<UserSettingsResponse> {
        return Response.success(UserSettingsResponse("success", emptyMap()))
    }

    override suspend fun updateUserSettings(request: UserSettingsRequest): Response<UserSettingsResponse> {
        return Response.success(UserSettingsResponse("success", request.settings))
    }

    override suspend fun submitAttendance(request: AttendanceRequest): Response<Void> {
        delay(500)
        return Response.success(null)
    }

    override suspend fun createAssignment(request: AssignmentRequest): Response<Void> {
        delay(500)
        return Response.success(null)
    }

    override suspend fun createAnnouncement(request: AnnouncementRequest): Response<Void> {
        delay(500)
        return Response.success(null)
    }

    override suspend fun getAttendanceHistory(grade: String): Response<AttendanceHistoryResponse> {
        val mockHistory = listOf(
            AttendanceHistoryDto("Mar 01, 10:00 AM", "Monday", 30, 28),
            AttendanceHistoryDto("Mar 02, 10:00 AM", "Tuesday", 30, 29)
        )
        return Response.success(AttendanceHistoryResponse("success", mockHistory))
    }

    override suspend fun getAssignments(grade: String): Response<AssignmentsResponse> {
        val mockAssignments = listOf(
            AssignmentDataDto(1, "VQ-001", "Mock Teacher", "Mathematics", "Solve equations", "Mock desc", "2026-04-01", "2026-03-11")
        )
        return Response.success(AssignmentsResponse("success", mockAssignments))
    }

    override suspend fun createChapter(request: CreateChapterRequest): Response<CreateChapterResponse> {
        return Response.success(CreateChapterResponse("success", "Mock Chapter Created", ChapterIdContainer(1)))
    }

    override suspend fun createQuiz(request: CreateQuizRequest): Response<Void> {
        return Response.success(null)
    }

    override suspend fun uploadPdf(file: okhttp3.MultipartBody.Part): Response<UploadPdfResponse> {
        return Response.success(UploadPdfResponse("success", "mock_pdf_url"))
    }

    override suspend fun uploadLesson(
        subjectId: okhttp3.RequestBody,
        grade: okhttp3.RequestBody,
        chapterNumber: okhttp3.RequestBody,
        title: okhttp3.RequestBody,
        lessonsCount: okhttp3.RequestBody,
        file: okhttp3.MultipartBody.Part
    ): Response<UploadedLessonResponse> {
        return Response.success(UploadedLessonResponse("success", "Mock Title", "Mock Subject", "Mock Grade"))
    }

    override suspend fun uploadQuiz(request: QuizRequest): Response<UploadedQuizResponse> {
        return Response.success(UploadedQuizResponse("success", request.title, "Mock Subject", request.grade))
    }
    override suspend fun adminCreateUser(request: AdminCreateUserRequest): Response<ApiResponse<String>> {
        delay(500)
        return Response.success(ApiResponse("success", "Mock User Created by Admin", "OK"))
    }
}
