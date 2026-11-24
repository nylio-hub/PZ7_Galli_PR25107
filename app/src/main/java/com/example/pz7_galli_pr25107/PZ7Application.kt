package com.example.pz7_galli_pr25107

import android.app.Application
import com.example.pz7_galli_pr25107.data.di.AppContainer

/**
 * Назначение: точка входа приложения, владеющая контейнером зависимостей.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class PZ7Application : Application() {

    /** Контейнер зависимостей на время жизни процесса. */
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
