package com.itera.pam.p7.latihanvideo

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.Laporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow

fun interface PengambilLaporanJaringan {
    suspend fun ambilSemua(): List<Laporan>
}

class SumberLaporanOffline(
    private val database: AppDatabase,
    private val jaringan: PengambilLaporanJaringan
) {
    fun pantauSemua(): Flow<List<Laporan>> = database.laporanQueries
        .semua()
        .asFlow()
        .mapToList(Dispatchers.Default)

    suspend fun segarkan() {
        val laporanTerbaru = jaringan.ambilSemua()
        database.transaction {
            database.laporanQueries.hapusSemua()
            laporanTerbaru.forEach { laporan ->
                database.laporanQueries.simpan(laporan.id, laporan.judul, laporan.isi)
            }
        }
    }
}
