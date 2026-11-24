package com.example.pz7_galli_pr25107.ui.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pz7_galli_pr25107.common.Constants
import com.example.pz7_galli_pr25107.data.di.AppContainer
import com.example.pz7_galli_pr25107.domain.usecase.SessionUseCase
import com.example.pz7_galli_pr25107.ui.components.BrandLogo
import com.example.pz7_galli_pr25107.ui.navigation.Navigator
import com.example.pz7_galli_pr25107.ui.navigation.Screen
import com.example.pz7_galli_pr25107.ui.theme.BrandPrimary
import com.example.pz7_galli_pr25107.ui.theme.BrandText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Назначение: ViewModel SplashScreen — определяет первый экран после задержки.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class SplashViewModel(
    private val navigator: Navigator,
    private val sessionUseCase: SessionUseCase
) : ViewModel() {

    init {
        viewModelScope.launch {
            delay(Constants.SPLASH_DELAY_MS)
            val target = when {
                sessionUseCase.shouldShowOnboarding() -> Screen.Onboarding(0)
                else -> {
                    val saved = sessionUseCase.lastScreen()?.let(Screen::fromKey)
                    when {
                        saved == null || saved is Screen.Splash || saved is Screen.Onboarding || saved is Screen.Success ->
                            if (sessionUseCase.isAuthorized()) Screen.Landing else Screen.Login
                        else -> saved
                    }
                }
            }
            navigator.replace(target)
        }
    }
}

/**
 * Назначение: стартовый экран приложения по макету.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun SplashRoute(navigator: Navigator, container: AppContainer) {
    remember { SplashViewModel(navigator, container.sessionUseCase) }

    Box(modifier = Modifier.fillMaxSize().background(Color.White), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            BrandLogo()
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "IMEC Competition", color = BrandText)
            Spacer(modifier = Modifier.height(32.dp))
            CircularProgressIndicator(color = BrandPrimary)
        }
    }
}
