package com.example.pz7_galli_pr25107.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import com.example.pz7_galli_pr25107.data.dto.AuthRequest
import com.example.pz7_galli_pr25107.data.dto.AuthResponse
import com.example.pz7_galli_pr25107.data.dto.GameRequest
import com.example.pz7_galli_pr25107.data.dto.GameResponse

/**
 * Назначение: абстракция сетевого источника. Реализуется Retrofit и демо-заглушкой,
 * поэтому библиотеку сети можно заменить без изменений домена и UI.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
interface RemoteApi {

    /**
     * Выполняет вход.
     * @param body учётные данные.
     * @return ответ с токеном.
     */
    @POST("auth/login")
    suspend fun login(@Body body: AuthRequest): AuthResponse

    /**
     * Регистрирует пользователя.
     * @param body данные регистрации.
     * @return ответ с токеном.
     */
    @POST("auth/register")
    suspend fun register(@Body body: AuthRequest): AuthResponse

    /**
     * Публикует игру.
     * @param token токен авторизации.
     * @param body параметры игры.
     * @return созданная игра.
     */
    @POST("games")
    suspend fun createGame(@Header("Authorization") token: String, @Body body: GameRequest): GameResponse

    /**
     * Возвращает игры пользователя.
     * @param token токен авторизации.
     * @return список игр.
     */
    @GET("games")
    suspend fun getGames(@Header("Authorization") token: String): List<GameResponse>
}
