package com.example.tasks.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val dateEpochDay: Long,
    val timeMinutes: Int // минуты от начала суток, например 9 * 60 + 30 = 570
)
