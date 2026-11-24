package com.example.pz7_galli_pr25107.domain.exception

/**
 * Назначение: базовый класс бизнес-ошибок предметной области.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
open class DomainException(message: String) : Exception(message)

/**
 * Назначение: ошибка нарушения правил валидации доменных моделей.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class ValidationException(message: String) : DomainException(message)

/**
 * Назначение: ошибка отсутствия авторизационной сессии.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class UnauthorizedException(message: String = "Пользователь не авторизован") : DomainException(message)
