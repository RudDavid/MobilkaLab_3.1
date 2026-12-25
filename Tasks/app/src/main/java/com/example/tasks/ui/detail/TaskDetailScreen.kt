package com.example.tasks.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tasks.data.TasksRepository
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    taskId: Int,
    repository: TasksRepository,
    onEditClick: (Int) -> Unit,
    onBack: () -> Unit
) {
    val task by repository.observeTaskById(taskId).collectAsState(initial = null)
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали задачи") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    task?.let { current ->
                        IconButton(onClick = { onEditClick(current.id) }) {
                            Icon(Icons.Filled.Edit, contentDescription = "Редактировать")
                        }
                        IconButton(onClick = {
                            scope.launch {
                                repository.deleteTask(current)
                                onBack()
                            }
                        }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Удалить")
                        }
                    }
                }
            )
        }
    ) { padding ->
        val current = task
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (current == null) {
                Text("Задача не найдена")
            } else {
                val dateText = LocalDate.ofEpochDay(current.dateEpochDay)
                    .format(DateTimeFormatter.ISO_LOCAL_DATE)
                val timeText = String.format(
                    "%02d:%02d",
                    current.timeMinutes / 60,
                    current.timeMinutes % 60
                )

                Text(
                    text = current.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text("Дата: $dateText")
                Text("Время: $timeText")
                HorizontalDivider()
                Text(
                    text = current.description.ifBlank { "Без описания" },
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
