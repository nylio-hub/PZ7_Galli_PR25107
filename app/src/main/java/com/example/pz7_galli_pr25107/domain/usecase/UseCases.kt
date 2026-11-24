package com.example.pz7_galli_pr25107.domain.usecase

import com.example.pz7_galli_pr25107.common.AppError
import com.example.pz7_galli_pr25107.common.AppResult
import com.example.pz7_galli_pr25107.common.Constants
import com.example.pz7_galli_pr25107.domain.model.AuthSession
import com.example.pz7_galli_pr25107.domain.model.Credentials
import com.example.pz7_galli_pr25107.domain.model.Game
import com.example.pz7_galli_pr25107.domain.model.NewGame
import com.example.pz7_galli_pr25107.domain.model.RegistrationData
import com.example.pz7_galli_pr25107.domain.repository.AuthRepository
import com.example.pz7_galli_pr25107.domain.repository.GamesRepository
import com.example.pz7_galli_pr25107.domain.repository.SessionRepository

/**
 * Назначение: сценарий валидации email по шаблону name@domenname.ru.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class ValidateEmailUseCase {

    /**
     * Проверяет email.
     * @param email проверяемый адрес.
     * @return null или ошибка валидации.
     */
    operator fun invoke(email: String): AppError.Validation? = when {
        email.isBlank() -> AppError.Validation("Введите email")
        !Constants.EMAIL_PATTERN.matches(email) -> AppError.Validation("Некорректный email: имя и домен — только строчные буквы и цифры, зона .ru")
        else -> null
    }
}

/**
 * Назначение: сценарий валидации пароля.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class ValidatePasswordUseCase {

    /**
     * Проверяет пароль.
     * @param password проверяемый пароль.
     * @return null или ошибка валидации.
     */
    operator fun invoke(password: String): AppError.Validation? = when {
        password.isBlank() -> AppError.Validation("Введите пароль")
        password.length < Constants.MIN_PASSWORD_LENGTH -> AppError.Validation("Пароль должен содержать минимум ${Constants.MIN_PASSWORD_LENGTH} символов")
        else -> null
    }
}

/**
 * Назначение: сценарий входа с сохранением сессии.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class LoginUseCase(
    private val authRepository: AuthRepository,
    private val sessionRepository: SessionRepository
) {

    /**
     * Авторизует пользователя.
     * @param credentials email и пароль.
     * @return сессия или ошибка.
     */
    suspend operator fun invoke(credentials: Credentials): AppResult<AuthSession> {
        val result = authRepository.login(credentials)
        if (result is AppResult.Success) sessionRepository.saveToken(result.data.token)
        return result
    }
}

/**
 * Назначение: сценарий регистрации пользователя.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class RegisterUseCase(
    private val authRepository: AuthRepository,
    private val sessionRepository: SessionRepository
) {

    /**
     * Регистрирует пользователя.
     * @param data данные регистрации.
     * @return сессия или ошибка.
     */
    suspend operator fun invoke(data: RegistrationData): AppResult<AuthSession> {
        val result = authRepository.register(data)
        if (result is AppResult.Success) sessionRepository.saveToken(result.data.token)
        return result
    }
}

/**
 * Назначение: сценарий публикации игры.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class CreateGameUseCase(private val gamesRepository: GamesRepository) {

    /**
     * Создаёт игру.
     * @param newGame параметры формы Schedule Game.
     * @return игра или ошибка.
     */
    suspend operator fun invoke(newGame: NewGame): AppResult<Game> = gamesRepository.createGame(newGame)
}

/**
 * Назначение: сценарий загрузки списка игр.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class LoadGamesUseCase(private val gamesRepository: GamesRepository) {

    /** @return список игр или ошибка. */
    suspend operator fun invoke(): AppResult<List<Game>> = gamesRepository.getGames()
}

/**
 * Назначение: сценарий управления состоянием сессии и приветствий.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class SessionUseCase(private val sessionRepository: SessionRepository) {

    /** @return true, если нужно показать приветствие. */
    fun shouldShowOnboarding(): Boolean = !sessionRepository.isOnboardingCompleted

    /** Отмечает приветствие как просмотренное. */
    fun completeOnboarding() {
        sessionRepository.isOnboardingCompleted = true
    }

    /** @return true, если пользователь авторизован. */
    fun isAuthorized(): Boolean = !sessionRepository.authToken.isNullOrBlank()

    /** @return ключ последнего экрана или null. */
    fun lastScreen(): String? = sessionRepository.lastScreen

    /**
     * Сохраняет последний экран для восстановления после перезапуска.
     * @param screen ключ экрана.
     */
    fun saveLastScreen(screen: String) {
        sessionRepository.lastScreen = screen
    }
}
