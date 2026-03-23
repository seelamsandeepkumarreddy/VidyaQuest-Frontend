package com.example.ruralquest

import android.content.Context
import android.content.SharedPreferences
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

/**
 * Manages login session using SharedPreferences.
 * - Saves user data after successful login.
 * - Returns the saved session on app launch to skip login.
 * - Clears all data on logout.
 */
class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("ruralquest_session", Context.MODE_PRIVATE)

    init {
        // Streak is calculated dynamically based on activity.
    }

    companion object {
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_USER_ID      = "user_id"
        private const val KEY_FULL_NAME    = "full_name"
        private const val KEY_EMAIL        = "email"
        private const val KEY_ROLE              = "role"
        private const val KEY_GRADE             = "grade"
        private const val KEY_SCHOOL_NAME       = "school_name"
        private const val KEY_SUBJECT_EXPERTISE = "subject_expertise"
        private const val KEY_EXPERIENCE        = "experience"
        private const val KEY_PROGRESS_SHARING  = "progress_sharing"
        private const val KEY_DARK_MODE         = "is_dark_mode"
        private const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
        private const val KEY_SOUND_ENABLED         = "sound_enabled"
    }

    /** Save session after a successful login. */
    fun saveLogin(
        userId: String, 
        fullName: String, 
        email: String, 
        role: String, 
        grade: String? = null,
        schoolName: String? = null,
        subjectExpertise: String? = null,
        experience: String? = null
    ) {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_USER_ID, userId)
            .putString(KEY_FULL_NAME, fullName)
            .putString(KEY_EMAIL, email)
            .putString(KEY_ROLE, role)
            .putString(KEY_GRADE, grade ?: "8")
            .putString(KEY_SCHOOL_NAME, schoolName ?: "")
            .putString(KEY_SUBJECT_EXPERTISE, subjectExpertise ?: "")
            .putString(KEY_EXPERIENCE, experience ?: "")
            .apply()
    }

    /** Saves just the grade. */
    fun saveGrade(grade: String) {
        prefs.edit().putString(KEY_GRADE, grade).apply()
    }

    /** Updates profile details. */
    fun updateProfile(fullName: String, schoolName: String, grade: String) {
        prefs.edit()
            .putString(KEY_FULL_NAME, fullName)
            .putString(KEY_SCHOOL_NAME, schoolName)
            .putString(KEY_GRADE, grade)
            .apply()
    }

    /** Returns true if the user is already logged in. */
    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    /** Returns the saved user ID. Defaults to "" if not set. */
    fun getUserId(): String = prefs.getString(KEY_USER_ID, "") ?: ""

    /** Returns the saved role (e.g. "student", "faculty", "admin"). */
    fun getSavedRole(): String = prefs.getString(KEY_ROLE, "student") ?: "student"

    /** Returns the saved full name. */
    fun getFullName(): String = prefs.getString(KEY_FULL_NAME, "") ?: ""

    /** Returns the saved grade. Defaults to "8". */
    fun getSavedGrade(): String = prefs.getString(KEY_GRADE, "8") ?: "8"

    /** Returns the saved school name. */
    fun getSchoolName(): String = prefs.getString(KEY_SCHOOL_NAME, "") ?: ""

    /** Returns the saved subject expertise. */
    fun getSubjectExpertise(): String = prefs.getString(KEY_SUBJECT_EXPERTISE, "") ?: ""

    /** Returns the saved experience. */
    fun getExperience(): String = prefs.getString(KEY_EXPERIENCE, "") ?: ""

    /** Returns the saved email. */
    fun getEmail(): String = prefs.getString(KEY_EMAIL, "") ?: ""

    /** Save progress sharing preference. */
    fun saveProgressSharing(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_PROGRESS_SHARING, enabled).apply()
    }

    /** Returns whether progress sharing with teacher is enabled. */
    fun isProgressSharingEnabled(): Boolean = prefs.getBoolean(KEY_PROGRESS_SHARING, true)

    /** Returns whether dark mode is enabled. */
    fun isDarkMode(): Boolean = prefs.getBoolean(KEY_DARK_MODE, false)

    /** Save dark mode preference. */
    fun setDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    /** Returns whether notifications are enabled. */
    fun isNotificationsEnabled(): Boolean = prefs.getBoolean(KEY_NOTIFICATIONS_ENABLED, true)

    /** Save notifications preference. */
    fun setNotificationsEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply()
    }

    /** Returns whether sound is enabled. */
    fun isSoundEnabled(): Boolean = prefs.getBoolean(KEY_SOUND_ENABLED, true)

    /** Save sound preference. */
    fun setSoundEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_SOUND_ENABLED, enabled).apply()
    }

    /** Get today's date key for XP tracking. */
    private fun getTodayKey(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return "daily_xp_${sdf.format(Calendar.getInstance().time)}"
    }

    /** Add XP for today (called after completing a quiz etc.). */
    fun addDailyXp(xp: Int) {
        val key = getTodayKey()
        val currentXp = prefs.getInt(key, 0)
        prefs.edit().putInt(key, currentXp + xp).apply()
    }

    /** Record a login - gives base 10 XP for logging in today. */
    fun recordLogin() {
        val loginKey = "login_recorded_${SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Calendar.getInstance().time)}"
        if (!prefs.getBoolean(loginKey, false)) {
            prefs.edit().putBoolean(loginKey, true).apply()
            // Login recorded for streak tracking, no extra XP added.
        }
    }

    /** Get XP for a specific date. */
    fun getXpForDate(date: Calendar): Int {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val key = "daily_xp_${sdf.format(date.time)}"
        return prefs.getInt(key, 0)
    }

    /** Returns a list of 7 XP values for the current week (Mon-Sun). */
    fun getWeeklyXpData(): List<Int> {
        val cal = Calendar.getInstance()
        // Find Monday of the current week
        val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
        val daysFromMonday = if (dayOfWeek == Calendar.SUNDAY) 6 else dayOfWeek - Calendar.MONDAY
        cal.add(Calendar.DAY_OF_YEAR, -daysFromMonday)

        val weekData = mutableListOf<Int>()
        for (i in 0 until 7) {
            weekData.add(getXpForDate(cal.clone() as Calendar))
            cal.add(Calendar.DAY_OF_YEAR, 1)
        }
        return weekData
    }

    /** Calculates the current streak of consecutive active days. */
    fun getStreakCount(): Int {
        val cal = Calendar.getInstance()
        var count = 0
        val tempCal = cal.clone() as Calendar
        
        // If no XP today, check if streak is still alive from yesterday
        if (getXpForDate(tempCal) == 0) {
            tempCal.add(Calendar.DAY_OF_YEAR, -1)
            // If yesterday also no XP, streak is dead
            if (getXpForDate(tempCal) == 0) {
                return 0
            }
        }
        
        // Count backwards as long as there is XP
        while (getXpForDate(tempCal) > 0) {
            count++
            tempCal.add(Calendar.DAY_OF_YEAR, -1)
            if (count > 365) break // Sanity check
        }
        
        return count
    }

    /** Clears all session data (call on logout). */
    fun logout() {
        prefs.edit().clear().apply()
    }
}
