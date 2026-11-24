package com.example.pz7_galli_pr25107.domain.model

/**
 * Назначение: доменная модель учётных данных.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
data class Credentials(val email: String, val password: String)

/**
 * Назначение: доменная модель данных регистрации.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
data class RegistrationData(
    val email: String,
    val password: String,
    val name: String = ""
)

/**
 * Назначение: модель авторизационной сессии.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
data class AuthSession(val token: String, val userId: String)

/**
 * Назначение: бизнес-модель игры.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
data class Game(
    val id: String,
    val title: String,
    val date: String,
    val time: String,
    val format: String,
    val participants: Int = 0
)

/**
 * Назначение: параметры создаваемой игры.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
data class NewGame(
    val title: String,
    val date: String,
    val time: String,
    val format: String
)
