package com.example.pz7_galli_pr25107.data.di

import android.content.Context
import com.example.pz7_galli_pr25107.BuildConfig
import com.example.pz7_galli_pr25107.data.local.SessionStorage
import com.example.pz7_galli_pr25107.data.remote.ApiFactory
import com.example.pz7_galli_pr25107.data.repository.AuthRepositoryImpl
import com.example.pz7_galli_pr25107.data.repository.GamesRepositoryImpl
import com.example.pz7_galli_pr25107.domain.repository.SessionRepository
import com.example.pz7_galli_pr25107.domain.usecase.CreateGameUseCase
import com.example.pz7_galli_pr25107.domain.usecase.LoadGamesUseCase
import com.example.pz7_galli_pr25107.domain.usecase.LoginUseCase
import com.example.pz7_galli_pr25107.domain.usecase.RegisterUseCase
import com.example.pz7_galli_pr25107.domain.usecase.SessionUseCase
import com.example.pz7_galli_pr25107.domain.usecase.ValidateEmailUseCase
import com.example.pz7_galli_pr25107.domain.usecase.ValidatePasswordUseCase

/**
 * Назначение: контейнер зависимостей (ручной DI). Разделяет слои и позволяет
 * подменить реализацию репозитория без изменений интерфейсов.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class AppContainer(context: Context) {

    private val sessionRepository: SessionRepository = SessionStorage(context)
    private val remoteApi = ApiFactory.create(BuildConfig.API_BASE_URL)
    private val authRepository = AuthRepositoryImpl(remoteApi)
    private val gamesRepository = GamesRepositoryImpl(remoteApi, sessionRepository)

    /** Сценарии использования, доступные UI. */
    val loginUseCase = LoginUseCase(authRepository, sessionRepository)
    val registerUseCase = RegisterUseCase(authRepository, sessionRepository)
    val createGameUseCase = CreateGameUseCase(gamesRepository)
    val loadGamesUseCase = LoadGamesUseCase(gamesRepository)
    val sessionUseCase = SessionUseCase(sessionRepository)
    val validateEmailUseCase = ValidateEmailUseCase()
    val validatePasswordUseCase = ValidatePasswordUseCase()
}
