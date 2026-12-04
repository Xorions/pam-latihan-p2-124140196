package com.itera.pam.p7.latihanvideo

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import app.cash.sqldelight.db.SqlDriver
import com.itera.pam.p7.db.AppDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

fun createDatabase(driver: SqlDriver): AppDatabase = AppDatabase(driver)

fun createDataStore(filePath: String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { filePath.toPath() }
    )

class PreferensiAplikasi(private val dataStore: DataStore<Preferences>) {
    val modeTema: Flow<String> = dataStore.data.map { preferences ->
        preferences[MODE_TEMA] ?: "sistem"
    }

    val filterLaporan: Flow<String> = dataStore.data.map { preferences ->
        preferences[FILTER_LAPORAN] ?: "semua"
    }

    suspend fun simpanModeTema(mode: String) {
        dataStore.edit { preferences ->
            preferences[MODE_TEMA] = mode
        }
    }

    suspend fun simpanFilterLaporan(filter: String) {
        dataStore.edit { preferences ->
            preferences[FILTER_LAPORAN] = filter
        }
    }

    private companion object {
        val MODE_TEMA = stringPreferencesKey("mode_tema")
        val FILTER_LAPORAN = stringPreferencesKey("filter_laporan")
    }
}
