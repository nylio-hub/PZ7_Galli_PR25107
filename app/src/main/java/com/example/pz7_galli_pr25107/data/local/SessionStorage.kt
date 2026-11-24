package com.example.pz7_galli_pr25107.data.local

import android.content.Context
import android.content.SharedPreferences
import com.example.pz7_galli_pr25107.domain.repository.SessionRepository

/**
 * Назначение: реализация хранилища сессии на SharedPreferences.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class SessionStorage(context: Context) : SessionRepository {

    private val prefs: SharedPreferences = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override var isOnboardingCompleted: Boolean
        get() = prefs.getBoolean(KEY_ONBOARDING, false)
        set(value) = prefs.edit().putBoolean(KEY_ONBOARDING, value).apply()

    override var authToken: String?
        get() = prefs.getString(KEY_TOKEN, null)
        set(value) = prefs.edit().putString(KEY_TOKEN, value).apply()

    override var lastScreen: String?
        get() = prefs.getString(KEY_LAST_SCREEN, null)
        set(value) = prefs.edit().putString(KEY_LAST_SCREEN, value).apply()

    /** Сохраняет токен. */
    override fun saveToken(token: String) {
        authToken = token
    }

    /** Удаляет токен. */
    override fun clearToken() {
        authToken = null
    }

    private companion object {
        const val PREFS_NAME = "pz7_session"
        const val KEY_ONBOARDING = "onboarding_completed"
        const val KEY_TOKEN = "auth_token"
        const val KEY_LAST_SCREEN = "last_screen"
    }
}
