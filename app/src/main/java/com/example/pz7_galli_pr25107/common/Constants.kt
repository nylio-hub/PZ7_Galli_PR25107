package com.example.pz7_galli_pr25107.common

/**
 * Назначение: константы приложения — валидация, тайминги и настройки спринта.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
object Constants {

    /** Паттерн email по ТЗ: name@domenname.ru, только строчные буквы и цифры. */
    val EMAIL_PATTERN: Regex = Regex("^[a-z0-9]+@[a-z0-9]+\\.ru$")

    /** Минимальная длина пароля. */
    const val MIN_PASSWORD_LENGTH: Int = 6

    /** Задержка SplashScreen. */
    const val SPLASH_DELAY_MS: Long = 1500L

    /** Время показа уведомления об ошибке (5 секунд по ТЗ). */
    const val ERROR_SNACKBAR_MS: Int = 5000

    /** Количество приветственных экранов. */
    const val ONBOARDING_PAGES: Int = 3

    /** Имя PDF-файла в assets. */
    const val PRIVACY_PDF_ASSET: String = "privacy_policy.pdf"
}
