package com.example.tasks.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.tasks.data.SortOrder
import com.example.tasks.data.TaskEntity
import com.example.tasks.data.TasksRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

data class TasksHomeUiState(
    val selectedDate: LocalDate = LocalDate.now(),
    val sortOrder: SortOrder = SortOrder.DATE_ASC,
    val tasks: List<TaskEntity> = emptyList()
)

@OptIn(ExperimentalCoroutinesApi::class)
class TasksViewModel(
    private val repository: TasksRepository
) : ViewModel() {

    private val tasksFlow = repository.selectedDateEpochDay
        .flatMapLatest { epochDay -> repository.observeTasksByDate(epochDay) }

    val uiState: StateFlow<TasksHomeUiState> = combine(
        repository.selectedDateEpochDay,
        repository.sortOrder,
        tasksFlow
    ) { epochDay, sortOrder, tasks ->
        val date = LocalDate.ofEpochDay(epochDay)
        val sorted = when (sortOrder) {
            SortOrder.DATE_ASC -> tasks.sortedWith(
                compareBy<TaskEntity> { it.dateEpochDay }.thenBy { it.timeMinutes }.thenBy { it.title }
            )
            SortOrder.DATE_DESC -> tasks.sortedWith(
                compareByDescending<TaskEntity> { it.dateEpochDay }
                    .thenByDescending { it.timeMinutes }
                    .thenBy { it.title }
            )
            SortOrder.TITLE_ASC -> tasks.sortedBy { it.title.lowercase() }
        }
        TasksHomeUiState(
            selectedDate = date,
            sortOrder = sortOrder,
            tasks = sorted
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TasksHomeUiState()
    )

    fun selectDate(date: LocalDate) {
        val today = LocalDate.now()
        val target = if (date.isBefore(today)) today else date
        viewModelScope.launch {
            repository.setSelectedDateEpochDay(target.toEpochDay())
        }
    }

    fun selectSortOrder(order: SortOrder) {
        viewModelScope.launch {
            repository.setSortOrder(order)
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    companion object {
        fun factory(repository: TasksRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TasksViewModel(repository) as T
                }
            }
    }
}
