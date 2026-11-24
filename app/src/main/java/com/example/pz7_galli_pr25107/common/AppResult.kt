package com.example.pz7_galli_pr25107.common

/**
 * Назначение: универсальный результат операции — успех или типифицированная ошибка.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
sealed class AppResult<out T> {

    /**
     * Успешный результат операции.
     * @param data полезные данные, возвращённые операцией.
     */
    data class Success<T>(val data: T) : AppResult<T>()

    /**
     * Операция завершилась ошибкой.
     * @param error причина ошибки.
     */
    data class Failure(val error: AppError) : AppResult<Nothing>()

    /** Возвращает данные при успехе или null при ошибке. */
    fun getOrNull(): T? = when (this) {
        is Success -> data
        is Failure -> null
    }
}

/**
 * Назначение: ошибки, которые отображаются пользователю.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
sealed class AppError(open val message: String) {

    /** Ошибка валидации формы. */
    data class Validation(override val message: String) : AppError(message)

    /** Нет соединения с сетью Интернет. */
    data class Network(override val message: String) : AppError(message)

    /** Сервер ответил unsuccessful HTTP-кодом. */
    data class Server(val code: Int, override val message: String) : AppError(message)

    /** Непредвиденная ошибка. */
    data class Unknown(override val message: String) : AppError(message)
}
