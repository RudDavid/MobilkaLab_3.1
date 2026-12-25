package com.example.tasks.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

private val Context.tasksDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "tasks_preferences"
)

enum class SortOrder(val label: String) {
    DATE_ASC("По дате и времени (возр.)"),
    DATE_DESC("По дате и времени (убыв.)"),
    TITLE_ASC("По алфавиту (А–Я)")
}

class TasksPreferencesDataStore(
    private val dataStore: DataStore<Preferences>
) {
    constructor(context: Context) : this(context.applicationContext.tasksDataStore)

    private companion object {
        val LAST_SELECTED_EPOCH_DAY = longPreferencesKey("last_selected_epoch_day")
        val SORT_ORDER = stringPreferencesKey("sort_order")
    }

    val selectedDateEpochDay: Flow<Long> = dataStore.data.map { prefs ->
        prefs[LAST_SELECTED_EPOCH_DAY] ?: LocalDate.now().toEpochDay()
    }

    val sortOrder: Flow<SortOrder> = dataStore.data.map { prefs ->
        val raw = prefs[SORT_ORDER]
        SortOrder.entries.firstOrNull { it.name == raw } ?: SortOrder.DATE_ASC
    }

    suspend fun saveSelectedDateEpochDay(epochDay: Long) {
        dataStore.edit { prefs ->
            prefs[LAST_SELECTED_EPOCH_DAY] = epochDay
        }
    }

    suspend fun saveSortOrder(order: SortOrder) {
        dataStore.edit { prefs ->
            prefs[SORT_ORDER] = order.name
        }
    }
}
