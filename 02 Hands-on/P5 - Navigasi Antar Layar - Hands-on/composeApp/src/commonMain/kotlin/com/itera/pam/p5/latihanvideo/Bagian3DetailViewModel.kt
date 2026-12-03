package com.itera.pam.p5.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LaporanDetail(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String
)

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Berhasil(val laporan: LaporanDetail) : DetailUiState
    data class Gagal(val pesan: String) : DetailUiState
}

object PenyimpananDetailLaporan {
    private val _daftar = MutableStateFlow(
        listOf(
            LaporanDetail(1, "Jalan rusak", "Jalan Merdeka", "Menunggu"),
            LaporanDetail(2, "Lampu mati", "Jalan Sudirman", "Diproses")
        )
    )
    val daftar: StateFlow<List<LaporanDetail>> = _daftar.asStateFlow()

    fun ubahStatus(id: Int, status: String) {
        _daftar.update { daftar ->
            daftar.map { laporan ->
                if (laporan.id == id) laporan.copy(status = status) else laporan
            }
        }
    }
}

class DetailViewModel(private val id: Int) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            PenyimpananDetailLaporan.daftar.collect { daftar ->
                val laporan = daftar.find { it.id == id }
                _uiState.value = if (laporan == null) {
                    DetailUiState.Gagal("Laporan tidak ditemukan")
                } else {
                    DetailUiState.Berhasil(laporan)
                }
            }
        }
    }

    fun ubahStatus(status: String) {
        PenyimpananDetailLaporan.ubahStatus(id, status)
    }
}

@Composable
fun LayarDetail(viewModel: DetailViewModel) {
    val state by viewModel.uiState.collectAsState()

    when (state) {
        DetailUiState.Memuat -> CircularProgressIndicator()
        is DetailUiState.Berhasil -> {
            val laporan = (state as DetailUiState.Berhasil).laporan
            Column(modifier = Modifier.padding(16.dp)) {
                Text(laporan.judul)
                Text(laporan.lokasi)
                Text("Status: ${laporan.status}")
                Button(
                    onClick = {
                        val statusBerikutnya = when (laporan.status) {
                            "Menunggu" -> "Diproses"
                            "Diproses" -> "Selesai"
                            else -> "Menunggu"
                        }
                        viewModel.ubahStatus(statusBerikutnya)
                    }
                ) {
                    Text("Ubah status")
                }
            }
        }
        is DetailUiState.Gagal -> Text((state as DetailUiState.Gagal).pesan)
    }
}
