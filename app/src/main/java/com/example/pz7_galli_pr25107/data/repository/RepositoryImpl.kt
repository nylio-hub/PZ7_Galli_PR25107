package com.example.pz7_galli_pr25107.data.repository

import retrofit2.HttpException
import com.example.pz7_galli_pr25107.common.AppError
import com.example.pz7_galli_pr25107.common.AppResult
import com.example.pz7_galli_pr25107.data.dto.AuthRequest
import com.example.pz7_galli_pr25107.data.mapper.Mappers
import com.example.pz7_galli_pr25107.data.remote.RemoteApi
import com.example.pz7_galli_pr25107.domain.model.AuthSession
import com.example.pz7_galli_pr25107.domain.model.Credentials
import com.example.pz7_galli_pr25107.domain.model.Game
import com.example.pz7_galli_pr25107.domain.model.NewGame
import com.example.pz7_galli_pr25107.domain.model.RegistrationData
import com.example.pz7_galli_pr25107.domain.repository.AuthRepository
import com.example.pz7_galli_pr25107.domain.repository.GamesRepository
import com.example.pz7_galli_pr25107.domain.repository.SessionRepository
import java.io.IOException

/**
 * Назначение: преобразование ошибок сети/сервера в AppError.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
internal fun mapNetworkError(throwable: Throwable): AppError = when (throwable) {
    is HttpException -> AppError.Server(throwable.code(), "Ошибка сервера ${throwable.code()}")
    is IOException -> AppError.Network("Нет соединения с Интернетом")
    else -> AppError.Unknown(throwable.localizedMessage ?: "Неизвестная ошибка")
}

/**
 * Назначение: реализация репозитория аутентификации через RemoteApi.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class AuthRepositoryImpl(private val remoteApi: RemoteApi) : AuthRepository {

    override suspend fun login(credentials: Credentials): AppResult<AuthSession> = try {
        val response = remoteApi.login(AuthRequest(credentials.email, credentials.password))
        AppResult.Success(Mappers.toSession(response))
    } catch (t: Throwable) {
        AppResult.Failure(mapNetworkError(t))
    }

    override suspend fun register(data: RegistrationData): AppResult<AuthSession> = try {
        val response = remoteApi.register(AuthRequest(data.email, data.password, data.name))
        AppResult.Success(Mappers.toSession(response))
    } catch (t: Throwable) {
        AppResult.Failure(mapNetworkError(t))
    }
}

/**
 * Назначение: реализация репозитория игр через RemoteApi.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class GamesRepositoryImpl(
    private val remoteApi: RemoteApi,
    private val sessionRepository: SessionRepository
) : GamesRepository {

    override suspend fun createGame(newGame: NewGame): AppResult<Game> = try {
        val response = remoteApi.createGame(sessionRepository.authToken.orEmpty(), Mappers.toGameRequest(newGame))
        AppResult.Success(Mappers.toGame(response))
    } catch (t: Throwable) {
        AppResult.Failure(mapNetworkError(t))
    }

    override suspend fun getGames(): AppResult<List<Game>> = try {
        val response = remoteApi.getGames(sessionRepository.authToken.orEmpty())
        AppResult.Success(response.map(Mappers::toGame))
    } catch (t: Throwable) {
        AppResult.Failure(mapNetworkError(t))
    }
}
