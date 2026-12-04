package com.itera.pam.p6.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

data class LaporanModel(
    val id: Int?,
    val title: String,
    val completed: Boolean,
    val userId: Int
)

fun LaporanDto.keLaporan(): LaporanModel = LaporanModel(
    id = null,
    title = title,
    completed = completed,
    userId = userId
)

fun TaskDto.keLaporan(): LaporanModel = LaporanModel(
    id = id,
    title = title,
    completed = completed,
    userId = userId
)

fun pesanUntuk(error: Throwable): String = when {
    error.message?.contains("timeout", ignoreCase = true) == true ->
        "Koneksi terlalu lama. Periksa jaringanmu lalu coba lagi."
    error.message?.contains("connect", ignoreCase = true) == true ->
        "Tidak dapat terhubung ke jaringan. Periksa koneksi internetmu."
    else -> error.message?.takeIf { it.isNotBlank() } ?: "Terjadi kesalahan. Silakan coba lagi."
}

class SumberLaporanJaringan(private val api: LaporanApi) {
    suspend fun muatDaftar(): List<LaporanModel> =
        api.ambilSemua().map { it.keLaporan() }

    suspend fun kirim(laporan: LaporanDto): String = try {
        api.kirimBaru(laporan)
        "Laporan terkirim"
    } catch (error: Exception) {
        pesanUntuk(error)
    }
}

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val data: List<LaporanModel>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
    data object Kosong : DaftarUiState
}

@Composable
fun LayarDaftarJaringan(sumber: SumberLaporanJaringan) {
    var state by remember { mutableStateOf<DaftarUiState>(DaftarUiState.Memuat) }
    val scope = rememberCoroutineScope()

    suspend fun muat() {
        state = DaftarUiState.Memuat
        state = try {
            val data = sumber.muatDaftar()
            if (data.isEmpty()) DaftarUiState.Kosong else DaftarUiState.Berhasil(data)
        } catch (error: Exception) {
            DaftarUiState.Gagal(pesanUntuk(error))
        }
    }

    LaunchedEffect(sumber) {
        muat()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        when (val currentState = state) {
            DaftarUiState.Memuat -> CircularProgressIndicator()
            DaftarUiState.Kosong -> Text("Belum ada laporan")
            is DaftarUiState.Berhasil -> {
                LazyColumn {
                    items(currentState.data) { laporan ->
                        Column(modifier = Modifier.padding(vertical = 8.dp)) {
                            Text(laporan.title)
                            Text(if (laporan.completed) "Selesai" else "Belum selesai")
                        }
                    }
                }
            }
            is DaftarUiState.Gagal -> {
                Text(currentState.pesan)
                Button(onClick = { scope.launch { muat() } }) {
                    Text("Coba lagi")
                }
            }
        }
    }
}

@Composable
fun FormLaporanJaringan(
    sumber: SumberLaporanJaringan,
    onSelesai: () -> Unit
) {
    var judul by remember { mutableStateOf("") }
    var pesan by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    fun kirim() {
        scope.launch {
            pesan = sumber.kirim(
                LaporanDto(
                    title = judul,
                    completed = false,
                    userId = 1
                )
            )
            if (pesan == "Laporan terkirim") {
                onSelesai()
            }
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul laporan") }
        )
        if (pesan.isNotEmpty()) {
            Text(pesan)
        }
        Button(onClick = { kirim() }, enabled = judul.isNotBlank()) {
            Text("Kirim")
        }
    }
}
