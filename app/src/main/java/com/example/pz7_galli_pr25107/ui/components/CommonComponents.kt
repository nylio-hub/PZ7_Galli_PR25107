package com.example.pz7_galli_pr25107.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pz7_galli_pr25107.common.AppError
import com.example.pz7_galli_pr25107.common.Constants
import com.example.pz7_galli_pr25107.ui.navigation.Screen
import com.example.pz7_galli_pr25107.ui.theme.BrandError
import com.example.pz7_galli_pr25107.ui.theme.BrandPrimary
import com.example.pz7_galli_pr25107.ui.theme.BrandSurface
import com.example.pz7_galli_pr25107.ui.theme.BrandText
import com.example.pz7_galli_pr25107.ui.theme.BrandTextMuted
import kotlinx.coroutines.delay

/**
 * Назначение: основная кнопка в фирменном стиле макета.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = BrandPrimary)
    ) {
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}

/**
 * Назначение: поле ввода с ошибкой валидации и переключателем пароля.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
    error: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true
) {
    var passwordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth(),
        singleLine = singleLine,
        isError = error != null,
        supportingText = if (error != null) {
            { Text(text = error, color = BrandError, fontSize = 12.sp) }
        } else null,
        visualTransformation = if (isPassword && !passwordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Text(
                        text = if (passwordVisible) "Скрыть" else "Показать",
                        color = BrandPrimary,
                        fontSize = 12.sp
                    )
                }
            }
        } else null,
        shape = RoundedCornerShape(14.dp)
    )
}

/**
 * Назначение: индикатор загрузки поверх экрана.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun LoadingOverlay() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = BrandPrimary)
    }
}

/**
 * Назначение: уведомление об ошибке сети/сервера на 5 секунд с кнопкой закрытия.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun ErrorNotice(error: AppError?, onDismiss: () -> Unit, modifier: Modifier = Modifier) {
    if (error == null) return

    LaunchedEffect(error) {
        delay(Constants.ERROR_SNACKBAR_MS.toLong())
        onDismiss()
    }

    Snackbar(
        modifier = modifier.padding(16.dp),
        containerColor = BrandError,
        action = {
            TextButton(onClick = onDismiss) { Text("Закрыть", color = Color.White) }
        }
    ) {
        Text(error.message)
    }
}

/**
 * Назначение: логотип приложения.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun BrandLogo(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(84.dp).background(BrandPrimary, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "I", color = Color.White, fontSize = 44.sp)
    }
}

/**
 * Назначение: верхняя панель экрана с кнопками «назад» и меню.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun ScreenTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    onMenu: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Text(text = "‹", fontSize = 30.sp, color = BrandText)
            }
        }
        Text(text = title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
        if (onMenu != null) {
            IconButton(onClick = onMenu) {
                Text(text = "☰", fontSize = 22.sp, color = BrandText)
            }
        }
    }
}

/**
 * Назначение: нижняя навигация с центральной кнопкой создания игры.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun AppBottomBar(onHome: () -> Unit, onCreateGame: () -> Unit, onProfile: () -> Unit) {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            selected = true,
            onClick = onHome,
            icon = { Icon(Icons.Filled.Home, contentDescription = "Главная") },
            label = { Text("Главная") }
        )
        NavigationBarItem(
            selected = false,
            onClick = onCreateGame,
            icon = { Icon(Icons.Filled.Add, contentDescription = "Создать игру") },
            label = { Text("Игра") }
        )
        NavigationBarItem(
            selected = false,
            onClick = onProfile,
            icon = { Icon(Icons.Filled.Person, contentDescription = "Профиль") },
            label = { Text("Профиль") }
        )
    }
}

/**
 * Назначение: боковое меню с анимацией, закрытием свайпом влево и крестиком.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun AppDrawer(
    isOpen: Boolean,
    onClose: () -> Unit,
    onNavigate: (Screen) -> Unit
) {
    AnimatedVisibility(
        visible = isOpen,
        enter = slideInHorizontally(initialOffsetX = { -it }),
        exit = slideOutHorizontally(targetOffsetX = { -it })
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier.fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.45f))
                    .clickable(onClick = onClose)
            )
            Column(
                modifier = Modifier.fillMaxHeight()
                    .width(300.dp)
                    .background(Color.White)
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures { _, dragAmount ->
                            if (dragAmount < -4f) onClose()
                        }
                    }
                    .padding(20.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    IconButton(onClick = onClose) {
                        Icon(Icons.Filled.Close, contentDescription = "Закрыть меню")
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                DrawerItem("Главная") { onNavigate(Screen.Landing); onClose() }
                DrawerItem("Создать игру") { onNavigate(Screen.ScheduleGame); onClose() }
                DrawerItem("Политика конфиденциальности") { onNavigate(Screen.PrivacyPolicy); onClose() }
                DrawerItem("Пользовательское соглашение") { onNavigate(Screen.UserAgreement); onClose() }
            }
        }
    }
}

/** Элемент бокового меню. */
@Composable
private fun DrawerItem(text: String, onClick: () -> Unit) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        color = BrandText,
        modifier = Modifier.fillMaxWidth()
            .clickable(onClick = onClick)
            .background(BrandSurface, RoundedCornerShape(12.dp))
            .padding(16.dp)
    )
}

/**
 * Назначение: индикатор страницы приветствия.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun PageIndicator(current: Int, total: Int) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(total) { index ->
            Box(
                modifier = Modifier.size(if (index == current) 10.dp else 8.dp)
                    .background(
                        if (index == current) BrandPrimary else BrandTextMuted.copy(alpha = 0.4f),
                        CircleShape
                    )
            )
        }
    }
}
