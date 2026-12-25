package com.example.tasks

import android.app.Application
import com.example.tasks.data.TasksDatabase
import com.example.tasks.data.TasksPreferencesDataStore
import com.example.tasks.data.TasksRepository

class TasksApplication : Application() {
    val preferencesDataStore: TasksPreferencesDataStore by lazy {
        TasksPreferencesDataStore(this)
    }

    val repository: TasksRepository by lazy {
        val db = TasksDatabase.getDatabase(this)
        TasksRepository(
            taskDao = db.taskDao(),
            preferencesDataStore = preferencesDataStore
        )
    }
}


