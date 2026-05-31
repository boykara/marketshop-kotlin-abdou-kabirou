package com.example.marketshop_kotlin_kb.data.local
import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
val Context.dataStore by preferencesDataStore(name = "user_prefs")
object PrefKeys {
    val NAME = stringPreferencesKey("name")
    val EMAIL = stringPreferencesKey("email")
    val PHONE = stringPreferencesKey("phone")
    val DARK_MODE = booleanPreferencesKey("dark_mode")
}
fun Context.userNameFlow() = dataStore.data.map { it[PrefKeys.NAME] ?: "" }
fun Context.userEmailFlow() = dataStore.data.map { it[PrefKeys.EMAIL] ?: "" }
fun Context.userPhoneFlow() = dataStore.data.map { it[PrefKeys.PHONE] ?: "" }
fun Context.darkModeFlow() = dataStore.data.map { it[PrefKeys.DARK_MODE] ?: false }
