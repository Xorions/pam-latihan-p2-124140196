package com.itera.pam.p10.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

interface AsistenLaporan {
    suspend fun beriSaran(judulTugas: String, deskripsiTugas: String): Result<SaranLaporan>
}

sealed interface AsistenUiState {
    data object Awal : AsistenUiState
    data object Memuat : AsistenUiState
    data class Berhasil(val saran: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun beriSaran(
        judulTugas: String,
        deskripsiTugas: String
    ): Result<SaranLaporan> = Result.success(
        SaranLaporan(
            kategori = "Tugas kuliah",
            urgensi = "Sedang",
            ringkasanTindakan = "Buat langkah pengerjaan untuk $judulTugas berdasarkan deskripsi tugas."
        )
    )
}

@Composable
fun LayarAsisten(
    state: AsistenUiState,
    onMintaSaran: () -> Unit = {},
    onCobaLagi: () -> Unit = onMintaSaran
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Asisten Laporan Tugas")
        when (val currentState = state) {
            AsistenUiState.Awal -> {
                Text("Masukkan tugas untuk mendapatkan saran pengerjaan.")
                Button(onClick = onMintaSaran) {
                    Text("Minta Saran")
                }
            }
            AsistenUiState.Memuat -> {
                CircularProgressIndicator()
                Text("Asisten sedang menyiapkan saran...")
            }
            is AsistenUiState.Berhasil -> {
                Text("Kategori: ${currentState.saran.kategori}")
                Text("Urgensi: ${currentState.saran.urgensi}")
                Text(currentState.saran.ringkasanTindakan)
            }
            is AsistenUiState.Gagal -> {
                Text(currentState.pesan)
                Button(onClick = onCobaLagi) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
