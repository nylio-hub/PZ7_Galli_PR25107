package com.example.pz7_galli_pr25107.ui.legal

import android.content.Context
import android.content.Intent
import android.widget.Toast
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.example.pz7_galli_pr25107.common.Constants
import com.example.pz7_galli_pr25107.ui.components.PrimaryButton
import com.example.pz7_galli_pr25107.ui.components.ScreenTopBar
import com.example.pz7_galli_pr25107.ui.navigation.Navigator
import java.io.File
import java.io.FileOutputStream

/**
 * Назначение: открытие PDF из assets через FileProvider и системный просмотрщик.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
private fun openPrivacyPdf(context: Context): Boolean {
    return try {
        val dir = File(context.filesDir, "legal").apply { mkdirs() }
        val file = File(dir, Constants.PRIVACY_PDF_ASSET)
        context.assets.open(Constants.PRIVACY_PDF_ASSET).use { input ->
            FileOutputStream(file).use { output -> input.copyTo(output) }
        }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(intent)
        true
    } catch (e: Exception) {
        Toast.makeText(context, "Не удалось открыть PDF: ${e.message}", Toast.LENGTH_LONG).show()
        false
    }
}

/**
 * Назначение: экран политики конфиденциальности с кнопкой открытия PDF.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun PrivacyPolicyRoute(navigator: Navigator) {
    val context = LocalContext.current
    LaunchedEffect(Unit) { openPrivacyPdf(context) }

    Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(24.dp)) {
        ScreenTopBar(title = "Политика конфиденциальности", onBack = { navigator.goBack() })
        Text(
            text = "Политика конфиденциальности представлена в формате PDF. Документ открывается стандартным средством системы.",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(24.dp))
        PrimaryButton(text = "Открыть PDF", onClick = { openPrivacyPdf(context) })
    }
}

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
