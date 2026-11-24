package com.example.pz7_galli_pr25107

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import com.example.pz7_galli_pr25107.ui.auth.LoginRoute
import com.example.pz7_galli_pr25107.ui.auth.RegisterRoute
import com.example.pz7_galli_pr25107.ui.di.LocalAppContainer
import com.example.pz7_galli_pr25107.ui.landing.LandingRoute
import com.example.pz7_galli_pr25107.ui.legal.PrivacyPolicyRoute
import com.example.pz7_galli_pr25107.ui.legal.UserAgreementRoute
import com.example.pz7_galli_pr25107.ui.navigation.Navigator
import com.example.pz7_galli_pr25107.ui.navigation.Screen
import com.example.pz7_galli_pr25107.ui.onboarding.OnboardingRoute
import com.example.pz7_galli_pr25107.ui.schedule.ScheduleGameRoute
import com.example.pz7_galli_pr25107.ui.splash.SplashRoute
import com.example.pz7_galli_pr25107.ui.success.SuccessRoute
import com.example.pz7_galli_pr25107.ui.theme.PZ7_Galli_PR25107Theme

/**
 * Назначение: единственная активность, hosting графа экранов Compose.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as PZ7Application).container

        setContent {
            PZ7_Galli_PR25107Theme {
                CompositionLocalProvider(LocalAppContainer provides container) {
                    val navigator = remember { Navigator(container.sessionUseCase) }

                    BackHandler(
                        enabled = navigator.canGoBack() &&
                            navigator.current !is Screen.Splash &&
                            navigator.current !is Screen.Landing &&
                            navigator.current !is Screen.Onboarding
                    ) {
                        navigator.goBack()
                    }

                    when (val screen = navigator.current) {
                        is Screen.Splash -> SplashRoute(navigator, container)
                        is Screen.Onboarding -> OnboardingRoute(navigator, container, screen.page)
                        is Screen.Login -> LoginRoute(navigator, container)
                        is Screen.Register -> RegisterRoute(navigator, container)
                        is Screen.Landing -> LandingRoute(navigator, container)
                        is Screen.ScheduleGame -> ScheduleGameRoute(navigator, container)
                        is Screen.Success -> SuccessRoute(navigator)
                        is Screen.PrivacyPolicy -> PrivacyPolicyRoute(navigator)
                        is Screen.UserAgreement -> UserAgreementRoute(navigator)
                    }
                }
            }
        }
    }
}
