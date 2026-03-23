# Tasks

- [x] Backend: Unified ID Generation (`VQ-2026XXX`) and String `User.id`
- [x] Android: Refactor DTOs and API Service for String User IDs
- [x] Android: Unified Login Screen & Navigation Refactor
- [x] Android: Dashboard & Feature Module Updates (Attendance, Assignments, Notifications)
- [x] Final Verification & Scan for ID Type Consistency
# Task: Fix XP Mismatch and Badge Logic
- [ ] Backend: Update `get_user_progress` in `models.py` to return `weekly_xp_days` (Mon-Sun).
- [ ] Android: Add `weeklyXpDays` to `ProgressData` in `ApiService.kt`.
- [ ] Android: Update Dashboard `badgeCount` in `MainActivity.kt` to include quiz medals.
- [ ] Android: Pass `weeklyXpDays` to `ReportsScreen` and use it for the chart.
- [ ] Verification: Confirm Dashboard and Reports show consistent XP and Badge data.

# Task: Database Content & Quiz Enhancement
- [ ] Audit: Check `questions` count per chapter and offline status.
- [ ] Cleanup: Remove redundant Grade 8 chapters from Grade 9/10 English.
- [ ] Offline: Set `is_offline=1` for first 5 chapters of all subjects.
- [ ] Quizzes: Use Gemini to generate missing questions to ensure 10 per chapter.
- [ ] Verification: Confirm 5 offline chapters and 10 questions for ALL subjects/grades.
- [x] Align ports between app and backend (Standardized to 5001)
- [x] force kill ghost processes on 5001/5002
- [x] Identify missing adb in PATH
- [x] Switch back to localhost and use full adb path
- [x] Fix text entry issue in Daily Challenge screen
- [x] Verify UI changes with build check
