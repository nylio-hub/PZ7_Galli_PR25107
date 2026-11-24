package com.example.pz7_galli_pr25107.ui.success

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pz7_galli_pr25107.ui.components.PrimaryButton
import com.example.pz7_galli_pr25107.ui.navigation.Navigator
import com.example.pz7_galli_pr25107.ui.navigation.Screen
import com.example.pz7_galli_pr25107.ui.theme.BrandAccent
import kotlinx.coroutines.delay

/**
 * Назначение: экран Success с автоматическим возвратом на Landing Screen.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun SuccessRoute(navigator: Navigator) {
    LaunchedEffect(Unit) {
        delay(2500)
        navigator.replace(Screen.Landing)
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Color.White).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier.size(120.dp).background(BrandAccent, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "✓", color = Color.White, fontSize = 64.sp)
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Игра опубликована!", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Ваша игра сохранена на сервере",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(48.dp))
        PrimaryButton(text = "На главную", onClick = { navigator.replace(Screen.Landing) })
    }
}
