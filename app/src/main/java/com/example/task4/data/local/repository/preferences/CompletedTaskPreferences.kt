package com.example.task4.data.repository.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "todo_preferences")

class CompletedTaskPreferences(private val context: Context) {

    companion object {
        private val COMPLETED_TASK_COLOR = stringPreferencesKey("completed_task_color")
        private const val DEFAULT_COLOR = "#4CAF50" // Green
    }

    val completedTaskColor: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[COMPLETED_TASK_COLOR] ?: DEFAULT_COLOR
    }

    suspend fun setCompletedTaskColor(color: String) {
        context.dataStore.edit { preferences ->
            preferences[COMPLETED_TASK_COLOR] = color
        }
    }
}