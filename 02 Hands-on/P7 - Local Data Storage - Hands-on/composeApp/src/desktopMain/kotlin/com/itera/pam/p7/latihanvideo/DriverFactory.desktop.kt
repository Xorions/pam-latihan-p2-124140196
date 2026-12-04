package com.itera.pam.p7.latihanvideo

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.itera.pam.p7.db.AppDatabase

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        val driver = JdbcSqliteDriver("jdbc:sqlite:laporan.db")
        AppDatabase.Schema.create(driver)
        return driver
    }
}
