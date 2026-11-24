package com.example.pz7_galli_pr25107.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pz7_galli_pr25107.common.AppError
import com.example.pz7_galli_pr25107.common.AppResult
import com.example.pz7_galli_pr25107.data.di.AppContainer
import com.example.pz7_galli_pr25107.domain.model.RegistrationData
import com.example.pz7_galli_pr25107.ui.components.AppTextField
import com.example.pz7_galli_pr25107.ui.components.BrandLogo
import com.example.pz7_galli_pr25107.ui.components.ErrorNotice
import com.example.pz7_galli_pr25107.ui.components.LoadingOverlay
import com.example.pz7_galli_pr25107.ui.components.PrimaryButton
import com.example.pz7_galli_pr25107.ui.components.ScreenTopBar
import com.example.pz7_galli_pr25107.ui.navigation.Navigator
import com.example.pz7_galli_pr25107.ui.navigation.Screen
import com.example.pz7_galli_pr25107.ui.theme.BrandPrimary
import kotlinx.coroutines.launch

/**
 * Назначение: ViewModel регистрации — валидация полей и запрос на сервер.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class RegisterViewModel(
    private val container: AppContainer,
    private val navigator: Navigator
) : ViewModel() {

    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var emailError by mutableStateOf<String?>(null)
        private set
    var passwordError by mutableStateOf<String?>(null)
        private set
    var serverError by mutableStateOf<AppError?>(null)
    var isLoading by mutableStateOf(false)
        private set

    /** Обрабатывает ввод email. */
    fun onEmailChange(value: String) {
        email = value
        emailError = null
    }

    /** Обрабатывает ввод пароля. */
    fun onPasswordChange(value: String) {
        password = value
        passwordError = null
    }

    /** Закрывает уведомление об ошибке. */
    fun dismissError() {
        serverError = null
    }

    /** Проверяет форму и регистрирует пользователя. */
    fun onSubmit() {
        emailError = container.validateEmailUseCase(email)?.message
        passwordError = container.validatePasswordUseCase(password)?.message
        if (emailError != null || passwordError != null) return

        viewModelScope.launch {
            isLoading = true
            serverError = null
            when (val result = container.registerUseCase(RegistrationData(email = email, password = password))) {
                is AppResult.Success -> navigator.replace(Screen.Login)
                is AppResult.Failure -> serverError = result.error
            }
            isLoading = false
        }
    }

    /** Переход на экран входа. */
    fun goToLogin() {
        navigator.navigate(Screen.Login)
    }
}

/**
 * Назначение: экран регистрации — Create Account зафиксирован, контент скроллится.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@Composable
fun RegisterRoute(navigator: Navigator, container: AppContainer) {
    val vm = remember { RegisterViewModel(container, navigator) }

    Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(modifier = Modifier.fillMaxSize()) {
            ScreenTopBar(title = "Регистрация", onBack = { navigator.goBack() })
            Text(
                text = "Create Account",
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.weight(1f).fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                BrandLogo()
                Spacer(modifier = Modifier.height(24.dp))
                AppTextField(
                    value = vm.email,
                    onValueChange = vm::onEmailChange,
                    label = "Email",
                    error = vm.emailError,
                    keyboardType = KeyboardType.Email
                )
                Spacer(modifier = Modifier.height(16.dp))
                AppTextField(
                    value = vm.password,
                    onValueChange = vm::onPasswordChange,
                    label = "Пароль",
                    isPassword = true,
                    error = vm.passwordError,
                    keyboardType = KeyboardType.Password
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)) {
                PrimaryButton(text = "Create Account", onClick = vm::onSubmit)
                TextButton(onClick = vm::goToLogin, modifier = Modifier.fillMaxWidth()) {
                    Text("Уже есть аккаунт? Войти", color = BrandPrimary)
                }
            }
        }

        if (vm.isLoading) LoadingOverlay()
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            ErrorNotice(error = vm.serverError, onDismiss = vm::dismissError)
        }
    }
}
