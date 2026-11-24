package com.example.pz7_galli_pr25107.domain.repository

import com.example.pz7_galli_pr25107.common.AppResult
import com.example.pz7_galli_pr25107.domain.model.AuthSession
import com.example.pz7_galli_pr25107.domain.model.Credentials
import com.example.pz7_galli_pr25107.domain.model.Game
import com.example.pz7_galli_pr25107.domain.model.NewGame
import com.example.pz7_galli_pr25107.domain.model.RegistrationData

/**
 * Назначение: абстракция репозитория аутентификации.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
interface AuthRepository {

    /**
     * Выполняет вход.
     * @param credentials email и пароль.
     * @return сессия или ошибка.
     */
    suspend fun login(credentials: Credentials): AppResult<AuthSession>

    /**
     * Регистрирует пользователя.
     * @param data данные формы регистрации.
     * @return сессия или ошибка.
     */
    suspend fun register(data: RegistrationData): AppResult<AuthSession>
}

/**
 * Назначение: абстракция репозитория игр.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
interface GamesRepository {

    /**
     * Публикует игру на сервере.
     * @param newGame параметры игры.
     * @return созданная игра или ошибка.
     */
    suspend fun createGame(newGame: NewGame): AppResult<Game>

    /** @return список игр или ошибка сервера/сети. */
    suspend fun getGames(): AppResult<List<Game>>
}

/**
 * Назначение: абстракция локального хранилища сессии и состояния.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
interface SessionRepository {

    /** Признак того, что приветствие отображалось. */
    var isOnboardingCompleted: Boolean

    /** Сохранённый токен авторизации. */
    var authToken: String?

    /** Ключ последнего открытого экрана. */
    var lastScreen: String?

    /**
     * Сохраняет токен.
     * @param token токен авторизации.
     */
    fun saveToken(token: String)

    /** Удаляет токен. */
    fun clearToken()
}
