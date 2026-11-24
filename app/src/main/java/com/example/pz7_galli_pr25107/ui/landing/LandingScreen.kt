package com.example.pz7_galli_pr25107.ui.landing

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pz7_galli_pr25107.common.AppError
import com.example.pz7_galli_pr25107.common.AppResult
import com.example.pz7_galli_pr25107.data.di.AppContainer
import com.example.pz7_galli_pr25107.domain.model.Game
import com.example.pz7_galli_pr25107.ui.components.AppBottomBar
import com.example.pz7_galli_pr25107.ui.components.AppDrawer
import com.example.pz7_galli_pr25107.ui.components.ErrorNotice
import com.example.pz7_galli_pr25107.ui.components.ScreenTopBar
import com.example.pz7_galli_pr25107.ui.navigation.Navigator
import com.example.pz7_galli_pr25107.ui.navigation.Screen
import com.example.pz7_galli_pr25107.ui.theme.BrandPrimary
import com.example.pz7_galli_pr25107.ui.theme.BrandSurface
import kotlinx.coroutines.launch

/**
 * Назначение: ViewModel главного экрана — игры и боковое меню.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class LandingViewModel(
    private val container: AppContainer,
    private val navigator: Navigator
) : ViewModel() {

    var isDrawerOpen by mutableStateOf(false)
        private set
    var games by mutableStateOf<List<Game>>(emptyList())
        private set
    var serverError by mutableStateOf<AppError?>(null)

    init {
        loadGames()
    }

    /** Загружает игры через репозиторий. */
    fun loadGames() {
        viewModelScope.launch {
            when (val result = container.loadGamesUseCase()) {
                is AppResult.Success -> games = result.data
                is AppResult.Failure -> serverError = result.error
            }
        }
    }

    /** Открывает меню. */
    fun openDrawer() {
        isDrawerOpen = true
    }

    /** Закрывает меню. */
    fun closeDrawer() {
        isDrawerOpen = false
    }

    /** Закрывает уведомление. */
    fun dismissError() {
        serverError = null
    }

    /**
     * Обрабатывает выбор пункта меню.
     * @param screen выбранный экран.
     */
    fun onMenuNavigate(screen: Screen) {
        if (screen == Screen.Landing) closeDrawer() else navigator.navigate(screen)
    }

    /** Переход к созданию игры. */
    fun onCreateGame() {
        navigator.navigate(Screen.ScheduleGame)
    }
}

/**
 * Назначение: главный экран Landing Screen с меню и нижней навигацией.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun LandingRoute(navigator: Navigator, container: AppContainer) {
    val vm = remember { LandingViewModel(container, navigator) }

    Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(modifier = Modifier.fillMaxSize()) {
            ScreenTopBar(title = "IMEC", onMenu = vm::openDrawer)
            Column(
                modifier = Modifier.weight(1f).fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
            ) {
                Text(text = "Добро пожаловать!", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Ваши предстоящие игры", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
                Spacer(modifier = Modifier.height(24.dp))

                if (vm.games.isEmpty()) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = BrandSurface),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(text = "Пока нет игр", style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "Нажмите «+», чтобы запланировать первую игру", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                } else {
                    vm.games.forEach { game ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                            colors = CardDefaults.cardColors(containerColor = BrandSurface),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Text(text = game.title, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "${game.date} · ${game.time}", style = MaterialTheme.typography.bodyMedium, color = BrandPrimary)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = game.format, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
            AppBottomBar(
                onHome = vm::closeDrawer,
                onCreateGame = vm::onCreateGame,
                onProfile = vm::openDrawer
            )
        }

        AppDrawer(
            isOpen = vm.isDrawerOpen,
            onClose = vm::closeDrawer,
            onNavigate = vm::onMenuNavigate
        )
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            ErrorNotice(error = vm.serverError, onDismiss = vm::dismissError)
        }
    }
}
