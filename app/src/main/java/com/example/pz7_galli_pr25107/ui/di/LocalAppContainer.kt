package com.example.pz7_galli_pr25107.ui.di

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.pz7_galli_pr25107.data.di.AppContainer

/**
 * Назначение: передача контейнера зависимостей в composable-дерево.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
val LocalAppContainer = staticCompositionLocalOf<AppContainer> {
    error("AppContainer не предоставлен в CompositionLocalProvider")
}
