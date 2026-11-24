package com.example.pz7_galli_pr25107.data.mapper

import com.example.pz7_galli_pr25107.data.dto.AuthResponse
import com.example.pz7_galli_pr25107.data.dto.GameRequest
import com.example.pz7_galli_pr25107.data.dto.GameResponse
import com.example.pz7_galli_pr25107.domain.model.AuthSession
import com.example.pz7_galli_pr25107.domain.model.Game
import com.example.pz7_galli_pr25107.domain.model.NewGame

/**
 * Назначение: преобразование DTO в доменные модели и обратно.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
object Mappers {

    /**
     * Преобразует ответ сервера в сессию.
     * @param dto ответ сервера.
     * @return доменная сессия.
     */
    fun toSession(dto: AuthResponse): AuthSession = AuthSession(dto.token, dto.userId)

    /**
     * Преобразует доменную модель в DTO запроса.
     * @param model параметры игры.
     * @return DTO для сервера.
     */
    fun toGameRequest(model: NewGame): GameRequest = GameRequest(
        title = model.title,
        date = model.date,
        time = model.time,
        format = model.format
    )

    /**
     * Преобразует DTO игры в доменную модель.
     * @param dto ответ сервера.
     * @return игра.
     */
    fun toGame(dto: GameResponse): Game = Game(
        id = dto.id,
        title = dto.title,
        date = dto.date,
        time = dto.time,
        format = dto.format,
        participants = dto.participants
    )
}
