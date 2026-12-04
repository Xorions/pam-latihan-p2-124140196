package com.itera.pam.p7.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.Laporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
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

@Composable
fun FormLaporanDenganDraf(database: AppDatabase) {
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }
    var siapDisimpan by remember { mutableStateOf(false) }

    LaunchedEffect(database) {
        val draf = database.drafQueries.ambilDraf().executeAsOneOrNull()
        judul = draf?.judul.orEmpty()
        isi = draf?.isi.orEmpty()
        siapDisimpan = true
    }

    LaunchedEffect(database, judul, isi, siapDisimpan) {
        if (!siapDisimpan) return@LaunchedEffect
        delay(700)
        if (judul.isBlank() && isi.isBlank()) {
            database.drafQueries.hapusDraf()
        } else {
            database.drafQueries.simpanDraf(1L, judul, isi)
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Laporan dengan draf otomatis")
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul laporan") }
        )
        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi laporan") }
        )
        Button(
            onClick = {
                judul = ""
                isi = ""
            },
            enabled = judul.isNotEmpty() || isi.isNotEmpty()
        ) {
            Text("Hapus draf")
        }
    }
}
