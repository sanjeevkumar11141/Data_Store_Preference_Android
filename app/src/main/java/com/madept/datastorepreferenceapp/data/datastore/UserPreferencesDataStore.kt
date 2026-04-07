package com.madept.datastorepreferenceapp.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

/**
 * A reusable DataStore Preferences helper class.
 * Copy this file to any project and change the package name as needed.
 *
 * Usage:
 * ```
 * val dataStore = PreferencesDataStoreHelper(context)
 *
 * // Save values
 * dataStore.saveString("user_name", "John Doe")
 * dataStore.saveInt("user_id", 123)
 * dataStore.saveBoolean("is_logged_in", true)
 *
 * // Get values as Flow (reactive)
 * dataStore.getString("user_name", "default").collect { name -> }
 *
 * // Get values once (suspend)
 * val name = dataStore.getStringOnce("user_name", "default")
 * ```
 */

// DataStore instance - Change "app_preferences" to your preferred name
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "app_preferences")

class PreferencesDataStoreHelper(private val context: Context) {

    // ========================== STRING ==========================

    suspend fun saveString(key: String, value: String) {
        val prefKey = stringPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = value
        }
    }

    fun getString(key: String, defaultValue: String = ""): Flow<String> {
        val prefKey = stringPreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[prefKey] ?: defaultValue
        }
    }

    suspend fun getStringOnce(key: String, defaultValue: String = ""): String {
        val prefKey = stringPreferencesKey(key)
        return context.dataStore.data.first()[prefKey] ?: defaultValue
    }

    // ========================== INT ==========================

    suspend fun saveInt(key: String, value: Int) {
        val prefKey = intPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = value
        }
    }

    fun getInt(key: String, defaultValue: Int = 0): Flow<Int> {
        val prefKey = intPreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[prefKey] ?: defaultValue
        }
    }

    suspend fun getIntOnce(key: String, defaultValue: Int = 0): Int {
        val prefKey = intPreferencesKey(key)
        return context.dataStore.data.first()[prefKey] ?: defaultValue
    }

    // ========================== LONG ==========================

    suspend fun saveLong(key: String, value: Long) {
        val prefKey = longPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = value
        }
    }

    fun getLong(key: String, defaultValue: Long = 0L): Flow<Long> {
        val prefKey = longPreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[prefKey] ?: defaultValue
        }
    }

    suspend fun getLongOnce(key: String, defaultValue: Long = 0L): Long {
        val prefKey = longPreferencesKey(key)
        return context.dataStore.data.first()[prefKey] ?: defaultValue
    }

    // ========================== FLOAT ==========================

    suspend fun saveFloat(key: String, value: Float) {
        val prefKey = floatPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = value
        }
    }

    fun getFloat(key: String, defaultValue: Float = 0f): Flow<Float> {
        val prefKey = floatPreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[prefKey] ?: defaultValue
        }
    }

    suspend fun getFloatOnce(key: String, defaultValue: Float = 0f): Float {
        val prefKey = floatPreferencesKey(key)
        return context.dataStore.data.first()[prefKey] ?: defaultValue
    }

    // ========================== DOUBLE ==========================

    suspend fun saveDouble(key: String, value: Double) {
        val prefKey = doublePreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = value
        }
    }

    fun getDouble(key: String, defaultValue: Double = 0.0): Flow<Double> {
        val prefKey = doublePreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[prefKey] ?: defaultValue
        }
    }

    suspend fun getDoubleOnce(key: String, defaultValue: Double = 0.0): Double {
        val prefKey = doublePreferencesKey(key)
        return context.dataStore.data.first()[prefKey] ?: defaultValue
    }

    // ========================== BOOLEAN ==========================

    suspend fun saveBoolean(key: String, value: Boolean) {
        val prefKey = booleanPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = value
        }
    }

    fun getBoolean(key: String, defaultValue: Boolean = false): Flow<Boolean> {
        val prefKey = booleanPreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[prefKey] ?: defaultValue
        }
    }

    suspend fun getBooleanOnce(key: String, defaultValue: Boolean = false): Boolean {
        val prefKey = booleanPreferencesKey(key)
        return context.dataStore.data.first()[prefKey] ?: defaultValue
    }

    // ========================== STRING SET ==========================

    suspend fun saveStringSet(key: String, value: Set<String>) {
        val prefKey = stringSetPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = value
        }
    }

    fun getStringSet(key: String, defaultValue: Set<String> = emptySet()): Flow<Set<String>> {
        val prefKey = stringSetPreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[prefKey] ?: defaultValue
        }
    }

    suspend fun getStringSetOnce(key: String, defaultValue: Set<String> = emptySet()): Set<String> {
        val prefKey = stringSetPreferencesKey(key)
        return context.dataStore.data.first()[prefKey] ?: defaultValue
    }

    // ========================== REMOVE / CLEAR ==========================

    suspend fun removeKey(key: String, type: KeyType) {
        context.dataStore.edit { prefs ->
            when (type) {
                KeyType.STRING -> prefs.remove(stringPreferencesKey(key))
                KeyType.INT -> prefs.remove(intPreferencesKey(key))
                KeyType.LONG -> prefs.remove(longPreferencesKey(key))
                KeyType.FLOAT -> prefs.remove(floatPreferencesKey(key))
                KeyType.DOUBLE -> prefs.remove(doublePreferencesKey(key))
                KeyType.BOOLEAN -> prefs.remove(booleanPreferencesKey(key))
                KeyType.STRING_SET -> prefs.remove(stringSetPreferencesKey(key))
            }
        }
    }

    suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }

    // ========================== CHECK IF KEY EXISTS ==========================

    suspend fun containsKey(key: String, type: KeyType): Boolean {
        val prefs = context.dataStore.data.first()
        return when (type) {
            KeyType.STRING -> prefs.contains(stringPreferencesKey(key))
            KeyType.INT -> prefs.contains(intPreferencesKey(key))
            KeyType.LONG -> prefs.contains(longPreferencesKey(key))
            KeyType.FLOAT -> prefs.contains(floatPreferencesKey(key))
            KeyType.DOUBLE -> prefs.contains(doublePreferencesKey(key))
            KeyType.BOOLEAN -> prefs.contains(booleanPreferencesKey(key))
            KeyType.STRING_SET -> prefs.contains(stringSetPreferencesKey(key))
        }
    }

    enum class KeyType {
        STRING, INT, LONG, FLOAT, DOUBLE, BOOLEAN, STRING_SET
    }
}