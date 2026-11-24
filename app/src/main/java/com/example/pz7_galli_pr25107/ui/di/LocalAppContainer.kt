package com.example.pz7_galli_pr25107.ui.di

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.pz7_galli_pr25107.data.di.AppContainer


val LocalAppContainer = staticCompositionLocalOf<AppContainer> {
    error("AppContainer не предоставлен в CompositionLocalProvider")
}
