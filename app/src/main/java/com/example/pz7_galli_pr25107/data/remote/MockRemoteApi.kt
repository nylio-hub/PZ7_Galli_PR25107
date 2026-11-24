package com.example.pz7_galli_pr25107.data.remote

import kotlinx.coroutines.delay
import com.example.pz7_galli_pr25107.data.dto.AuthRequest
import com.example.pz7_galli_pr25107.data.dto.AuthResponse
import com.example.pz7_galli_pr25107.data.dto.GameRequest
import com.example.pz7_galli_pr25107.data.dto.GameResponse
import java.io.IOException

/**
 * Назначение: демо-реализация API для запуска без сервера. Email, начинающийся с
 * «error», имитирует ошибку — используется для проверки уведомлений модуля В.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class MockRemoteApi : RemoteApi {

    private val games = mutableListOf<GameResponse>()

    override suspend fun login(body: AuthRequest): AuthResponse {
        delay(700)
        if (body.email.startsWith("error")) throw IOException("Сервер временно недоступен (demo)")
        return AuthResponse("demo-token-${body.email.hashCode()}", "demo-user")
    }

    override suspend fun register(body: AuthRequest): AuthResponse {
        delay(700)
        if (body.email.startsWith("error")) throw IOException("Сервер временно недоступен (demo)")
        return AuthResponse("demo-token-${body.email.hashCode()}", "demo-user")
    }

    override suspend fun createGame(token: String, body: GameRequest): GameResponse {
        delay(600)
        if (token.isBlank()) throw IOException("Нет авторизации")
        val game = GameResponse(
            id = "game-${System.currentTimeMillis()}",
            title = body.title,
            date = body.date,
            time = body.time,
            format = body.format,
            participants = 1
        )
        games.add(game)
        return game
    }

    override suspend fun getGames(token: String): List<GameResponse> {
        delay(400)
        return games.toList()
    }
}
