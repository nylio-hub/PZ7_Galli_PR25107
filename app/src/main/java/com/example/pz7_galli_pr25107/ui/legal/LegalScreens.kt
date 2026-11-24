package com.example.pz7_galli_pr25107.ui.legal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.pz7_galli_pr25107.ui.components.ScreenTopBar
import com.example.pz7_galli_pr25107.ui.navigation.Navigator

/**
 * Назначение: экран пользовательского соглашения с прокручиваемым текстом.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun UserAgreementRoute(navigator: Navigator) {
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        ScreenTopBar(title = "Пользовательское соглашение", onBack = { navigator.goBack() })
        Column(
            modifier = Modifier.fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Text(text = "Пользовательское соглашение", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))
            listOf(
                "1. Настоящее соглашение регулирует использование мобильного приложения IMEC Competition.",
                "2. Пользователь обязуется предоставлять достоверные данные при регистрации.",
                "3. Приложение сохраняет токен авторизации и последний открытый экран на устройстве.",
                "4. Данные об играх передаются на сервер через REST API.",
                "5. Пользователь может прекратить использование приложения в любой момент, удалив его с устройства.",
                "6. Администрация вправе обновлять условия соглашения. Актуальная версия доступна в меню приложения."
            ).forEach {
                Text(text = it, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(bottom = 12.dp))
            }
        }
    }
}
