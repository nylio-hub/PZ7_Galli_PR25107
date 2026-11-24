package com.example.pz7_galli_pr25107.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import com.example.pz7_galli_pr25107.common.Constants
import com.example.pz7_galli_pr25107.data.di.AppContainer
import com.example.pz7_galli_pr25107.domain.usecase.SessionUseCase
import com.example.pz7_galli_pr25107.ui.components.BrandLogo
import com.example.pz7_galli_pr25107.ui.components.PageIndicator
import com.example.pz7_galli_pr25107.ui.components.PrimaryButton
import com.example.pz7_galli_pr25107.ui.navigation.Navigator
import com.example.pz7_galli_pr25107.ui.navigation.Screen
import com.example.pz7_galli_pr25107.ui.theme.BrandAccent
import com.example.pz7_galli_pr25107.ui.theme.BrandPrimary
import com.example.pz7_galli_pr25107.ui.theme.BrandText

/** Тексты трёх приветственных экранов. */
private val PAGES = listOf(
    "Планируйте игры" to "Создавайте и публикуйте спортивные события за пару касаний.",
    "Находите соперников" to "Играйте с друзьями и новыми участниками в удобном формате.",
    "Управляйте расписанием" to "Все ваши игры и даты всегда под рукой."
)

/**
 * Назначение: ViewModel приветствия — страницы и завершение онбординга.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class OnboardingViewModel(
    private val navigator: Navigator,
    private val sessionUseCase: SessionUseCase,
    initialPage: Int = 0
) : ViewModel() {

    /** Текущая страница. */
    var page by mutableIntStateOf(initialPage.coerceIn(0, Constants.ONBOARDING_PAGES - 1))
        private set

    /** Следующая страница или завершение. */
    fun onNext() {
        if (page < Constants.ONBOARDING_PAGES - 1) page++ else finish()
    }

    /** Пропустить приветствие. */
    fun onSkip() = finish()

    private fun finish() {
        sessionUseCase.completeOnboarding()
        navigator.replace(if (sessionUseCase.isAuthorized()) Screen.Landing else Screen.Login)
    }
}

/**
 * Назначение: приветственный экран, показываемый только при первом запуске.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun OnboardingRoute(navigator: Navigator, container: AppContainer, initialPage: Int) {
    val vm = remember { OnboardingViewModel(navigator, container.sessionUseCase, initialPage) }
    val page = vm.page

    Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(24.dp)) {
        Box(modifier = Modifier.fillMaxWidth().height(48.dp), contentAlignment = Alignment.CenterEnd) {
            TextButton(onClick = vm::onSkip) { Text("Пропустить") }
        }

        Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .height(260.dp)
                    .fillMaxWidth(0.85f)
                    .background(
                        Brush.verticalGradient(listOf(BrandPrimary, BrandAccent)),
                        RoundedCornerShape(32.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                BrandLogo()
            }
        }

        Text(
            text = PAGES[page].first,
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = PAGES[page].second,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = BrandText.copy(alpha = 0.7f),
            fontSize = 15.sp,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))
        PageIndicator(current = page, total = Constants.ONBOARDING_PAGES)
        Spacer(modifier = Modifier.height(24.dp))
        PrimaryButton(
            text = if (page == Constants.ONBOARDING_PAGES - 1) "Начать" else "Далее",
            onClick = vm::onNext
        )
    }
}
