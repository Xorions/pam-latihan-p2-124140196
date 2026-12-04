package com.itera.pam.p7.latihanvideo

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import app.cash.sqldelight.db.SqlDriver
import com.itera.pam.p7.db.AppDatabase
import okio.Path.Companion.toPath

fun createDatabase(driver: SqlDriver): AppDatabase = AppDatabase(driver)

fun createDataStore(filePath: String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { filePath.toPath() }
    )
