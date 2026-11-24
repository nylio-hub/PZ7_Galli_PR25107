package com.example.pz7_galli_pr25107.ui.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.pz7_galli_pr25107.domain.usecase.SessionUseCase

/**
 * Назначение: экраны приложения и их ключи для сохранения состояния.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
sealed class Screen(val key: String) {

    /** Стартовый экран. */
    data object Splash : Screen("splash")

    /** Приветственный экран с номером страницы. */
    data class Onboarding(val page: Int) : Screen("onboarding_$page")

    /** Вход. */
    data object Login : Screen("login")

    /** Регистрация. */
    data object Register : Screen("register")

    /** Главный экран. */
    data object Landing : Screen("landing")

    /** Создание игры. */
    data object ScheduleGame : Screen("schedule")

    /** Успешная публикация. */
    data object Success : Screen("success")

    /** Политика конфиденциальности (PDF). */
    data object PrivacyPolicy : Screen("privacy")

    /** Пользовательское соглашение. */
    data object UserAgreement : Screen("agreement")

    companion object {

        /**
         * Восстанавливает экран по сохранённому ключу.
         * @param key ключ из хранилища.
         * @return экран или null.
         */
        fun fromKey(key: String): Screen? = when {
            key == Splash.key -> Splash
            key == Login.key -> Login
            key == Register.key -> Register
            key == Landing.key -> Landing
            key == ScheduleGame.key -> ScheduleGame
            key == Success.key -> Success
            key == PrivacyPolicy.key -> PrivacyPolicy
            key == UserAgreement.key -> UserAgreement
            key.startsWith("onboarding_") -> key.removePrefix("onboarding_").toIntOrNull()?.let(::Onboarding)
            else -> null
        }
    }
}

/**
 * Назначение: стек экранов и сохранение последнего экрана (модуль Г).
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class Navigator(private val sessionUseCase: SessionUseCase) {

    /** Текущий экран. */
    var current: Screen by mutableStateOf(Screen.Splash)
        private set

    private val backStack = ArrayDeque<Screen>()

    /**
     * Переход с добавлением в стек.
     * @param screen целевой экран.
     */
    fun navigate(screen: Screen) {
        if (screen.key == current.key) return
        backStack.addLast(current)
        applyScreen(screen)
    }

    /**
     * Замена экрана без добавления в стек.
     * @param screen целевой экран.
     */
    fun replace(screen: Screen) {
        backStack.clear()
        applyScreen(screen)
    }

    /**
     * Возврат на предыдущий экран.
     * @return true, если переход выполнен.
     */
    fun goBack(): Boolean {
        val previous = backStack.removeLastOrNull() ?: return false
        applyScreen(previous)
        return true
    }

    /** @return true, если стек не пуст. */
    fun canGoBack(): Boolean = backStack.isNotEmpty()

    private fun applyScreen(screen: Screen) {
        current = screen
        sessionUseCase.saveLastScreen(screen.key)
    }
}
