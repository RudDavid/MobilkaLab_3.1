package com.example.tasks.data

import kotlinx.coroutines.flow.Flow

class TasksRepository(
    private val taskDao: TaskDao,
    private val preferencesDataStore: TasksPreferencesDataStore
) {
    val selectedDateEpochDay: Flow<Long> = preferencesDataStore.selectedDateEpochDay
    val sortOrder: Flow<SortOrder> = preferencesDataStore.sortOrder

    fun observeTasksByDate(epochDay: Long): Flow<List<TaskEntity>> =
        taskDao.observeTasksByDate(epochDay)

    fun observeTaskById(id: Int): Flow<TaskEntity?> =
        taskDao.observeTaskById(id)

    suspend fun addTask(task: TaskEntity) {
        taskDao.insert(task.copy(id = 0))
    }

    suspend fun updateTask(task: TaskEntity) {
        taskDao.update(task)
    }

    suspend fun deleteTask(task: TaskEntity) {
        taskDao.delete(task)
    }

    suspend fun setSelectedDateEpochDay(epochDay: Long) {
        preferencesDataStore.saveSelectedDateEpochDay(epochDay)
    }

    suspend fun setSortOrder(order: SortOrder) {
        preferencesDataStore.saveSortOrder(order)
    }
}
