package com.yan.rubotimer.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val PREFS_NAME = "cube_timer_prefs"
val Context.dataStore by preferencesDataStore(name = PREFS_NAME)

class PreferencesManager(private val context: Context) {

    companion object {
        private val KEY_THEME_MODE = booleanPreferencesKey("is_dark_mode")
        private val KEY_LAST_CUBE_TYPE = stringPreferencesKey("last_cube_type")
        private val KEY_BEST_TIME = longPreferencesKey("best_time_millis")
    }

    // 🔹 Getters
    val isDarkMode: Flow<Boolean> = context.dataStore.data.map {
        it[KEY_THEME_MODE] ?: true
    }

    val lastCubeType: Flow<String> = context.dataStore.data.map {
        it[KEY_LAST_CUBE_TYPE] ?: "3x3"
    }

    val bestTime: Flow<Long> = context.dataStore.data.map {
        it[KEY_BEST_TIME] ?: Long.MAX_VALUE
    }

    // 🔹 Setters
    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[KEY_THEME_MODE] = enabled }
    }

    suspend fun setLastCubeType(cube: String) {
        context.dataStore.edit { it[KEY_LAST_CUBE_TYPE] = cube }
    }

    suspend fun setBestTime(timeMillis: Long) {
        context.dataStore.edit { it[KEY_BEST_TIME] = timeMillis }
    }
}