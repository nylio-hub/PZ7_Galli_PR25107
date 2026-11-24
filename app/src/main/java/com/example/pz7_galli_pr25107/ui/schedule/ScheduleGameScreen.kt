package com.example.pz7_galli_pr25107.ui.schedule

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDialog
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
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
import com.example.pz7_galli_pr25107.domain.model.NewGame
import com.example.pz7_galli_pr25107.ui.components.AppTextField
import com.example.pz7_galli_pr25107.ui.components.ErrorNotice
import com.example.pz7_galli_pr25107.ui.components.LoadingOverlay
import com.example.pz7_galli_pr25107.ui.components.PrimaryButton
import com.example.pz7_galli_pr25107.ui.components.ScreenTopBar
import com.example.pz7_galli_pr25107.ui.navigation.Navigator
import com.example.pz7_galli_pr25107.ui.navigation.Screen
import com.example.pz7_galli_pr25107.ui.theme.BrandPrimary
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Назначение: ViewModel экрана Schedule Game — форма и системные пикеры даты/времени.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
class ScheduleGameViewModel(
    private val container: AppContainer,
    private val navigator: Navigator
) : ViewModel() {

    var title by mutableStateOf("")
        private set
    var dateMillis by mutableLongStateOf(System.currentTimeMillis())
        private set
    var hour by mutableIntStateOf(19)
        private set
    var minute by mutableIntStateOf(0)
        private set
    var format by mutableStateOf("Онлайн")
        private set
    var titleError by mutableStateOf<String?>(null)
        private set
    var showDatePicker by mutableStateOf(false)
    var showTimePicker by mutableStateOf(false)
    var serverError by mutableStateOf<AppError?>(null)
    var isLoading by mutableStateOf(false)
        private set

    /** Обрабатывает ввод названия. */
    fun onTitleChange(value: String) {
        title = value
        titleError = null
    }

    /**
     * Устанавливает выбранную дату.
     * @param millis время в миллисекундах.
     */
    fun onDateSelected(millis: Long) {
        dateMillis = millis
        showDatePicker = false
    }

    /**
     * Устанавливает выбранное время.
     * @param newHour час.
     * @param newMinute минута.
     */
    fun onTimeSelected(newHour: Int, newMinute: Int) {
        hour = newHour
        minute = newMinute
        showTimePicker = false
    }

    /** Устанавливает формат игры. */
    fun onFormatChange(value: String) {
        format = value
    }

    /** Закрывает уведомление. */
    fun dismissError() {
        serverError = null
    }

    /**
     * Форматирует дату по макету.
     * @param millis время в миллисекундах.
     * @return строка dd.MM.yyyy.
     */
    fun formattedDate(millis: Long): String {
        val formatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        formatter.timeZone = TimeZone.getTimeZone("UTC")
        return formatter.format(Date(millis))
    }

    /** @return время в формате HH:mm. */
    fun formattedTime(): String = String.format(Locale.getDefault(), "%02d:%02d", hour, minute)

    /** Публикует игру и открывает Success. */
    fun onPublish() {
        if (title.isBlank()) {
            titleError = "Введите название игры"
            return
        }
        viewModelScope.launch {
            isLoading = true
            serverError = null
            val newGame = NewGame(
                title = title.trim(),
                date = formattedDate(dateMillis),
                time = formattedTime(),
                format = format
            )
            when (val result = container.createGameUseCase(newGame)) {
                is AppResult.Success -> navigator.replace(Screen.Success)
                is AppResult.Failure -> serverError = result.error
            }
            isLoading = false
        }
    }
}

/**
 * Назначение: экран Schedule Game с системными DatePicker и TimePicker.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScheduleGameRoute(navigator: Navigator, container: AppContainer) {
    val vm = remember { ScheduleGameViewModel(container, navigator) }

    Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            ScreenTopBar(title = "Создание игры", onBack = { navigator.goBack() })
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Новая игра", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(24.dp))

            AppTextField(
                value = vm.title,
                onValueChange = vm::onTitleChange,
                label = "Название игры",
                error = vm.titleError
            )
            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Дата", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            DateField(text = vm.formattedDate(vm.dateMillis)) { vm.showDatePicker = true }
            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Время", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            DateField(text = vm.formattedTime()) { vm.showTimePicker = true }
            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Формат", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Онлайн", "Офлайн", "Смешанный").forEach { item ->
                    FilterChip(
                        selected = vm.format == item,
                        onClick = { vm.onFormatChange(item) },
                        label = { Text(item) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
            PrimaryButton(text = "Опубликовать", onClick = vm::onPublish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        if (vm.showDatePicker) {
            val state = rememberDatePickerState(initialSelectedDateMillis = vm.dateMillis)
            DatePickerDialog(
                onDismissRequest = { vm.showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = { vm.onDateSelected(state.selectedDateMillis ?: vm.dateMillis) }) {
                        Text("Выбрать")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { vm.showDatePicker = false }) { Text("Отмена") }
                }
            ) {
                Text(text = "Выберите дату", style = MaterialTheme.typography.titleMedium)
                DatePicker(state = state)
            }
        }

        if (vm.showTimePicker) {
            val state = rememberTimePickerState(
                initialHour = vm.hour,
                initialMinute = vm.minute,
                is24Hour = true
            )
            TimePickerDialog(
                onDismissRequest = { vm.showTimePicker = false },
                title = { Text("Выберите время") },
                confirmButton = {
                    TextButton(onClick = { vm.onTimeSelected(state.hour, state.minute) }) { Text("Выбрать") }
                },
                dismissButton = {
                    TextButton(onClick = { vm.showTimePicker = false }) { Text("Отмена") }
                }
            ) {
                TimePicker(state = state)
            }
        }

        if (vm.isLoading) LoadingOverlay()
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            ErrorNotice(error = vm.serverError, onDismiss = vm::dismissError)
        }
    }
}

/** Кнопка-поле для системного средства выбора даты/времени. */
@Composable
private fun DateField(text: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(14.dp)
    ) {
        Text(text = text, style = MaterialTheme.typography.bodyLarge, color = BrandPrimary)
    }
}
