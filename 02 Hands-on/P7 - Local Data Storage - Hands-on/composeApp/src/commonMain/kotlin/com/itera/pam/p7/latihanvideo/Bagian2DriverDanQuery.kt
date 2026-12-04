package com.itera.pam.p7.latihanvideo

import app.cash.sqldelight.db.SqlDriver
import com.itera.pam.p7.db.AppDatabase

expect class DriverFactory {
    fun createDriver(): SqlDriver
}

fun ujiSimpanDanBaca(database: AppDatabase) {
    database.laporanQueries.simpan(999991L, "Laporan uji", "Catatan pertama")
    database.laporanQueries.simpan(999991L, "Laporan uji", "Catatan diperbarui")
    val laporan = database.laporanQueries.semua().executeAsList()
    println(laporan)
}
