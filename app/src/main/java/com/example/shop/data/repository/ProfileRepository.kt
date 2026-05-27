package com.example.shop.data.repository

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class ProfileRepository(private val context: Context) {
    private val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
    private val NAME = stringPreferencesKey("name")
    private val EMAIL = stringPreferencesKey("email")
    private val PHONE = stringPreferencesKey("phone")

    val isDarkMode: Flow<Boolean> = context.dataStore.data.map { it[IS_DARK_MODE] ?: false }
    val name: Flow<String> = context.dataStore.data.map { it[NAME] ?: "" }
    val email: Flow<String> = context.dataStore.data.map { it[EMAIL] ?: "" }
    val phone: Flow<String> = context.dataStore.data.map { it[PHONE] ?: "" }

    suspend fun setDarkMode(isDark: Boolean) {
        context.dataStore.edit { it[IS_DARK_MODE] = isDark }
    }

    suspend fun saveProfile(name: String, email: String, phone: String) {
        context.dataStore.edit {
            it[NAME] = name
            it[EMAIL] = email
            it[PHONE] = phone
        }
    }

    suspend fun clearProfile() {
        context.dataStore.edit {
            it.remove(NAME)
            it.remove(EMAIL)
            it.remove(PHONE)
        }
    }
}
