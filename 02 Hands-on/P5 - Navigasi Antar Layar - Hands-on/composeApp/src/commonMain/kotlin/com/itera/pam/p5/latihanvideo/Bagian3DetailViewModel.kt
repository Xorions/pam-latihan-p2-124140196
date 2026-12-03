package com.itera.pam.p5.latihanvideo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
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

    fun cari(id: Int): LaporanDetail? = _daftar.value.find { it.id == id }
}

class DetailViewModel(private val id: Int) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        muatDetail()
    }

    private fun muatDetail() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Memuat
            val laporan = PenyimpananDetailLaporan.cari(id)
            _uiState.value = if (laporan == null) {
                DetailUiState.Gagal("Laporan tidak ditemukan")
            } else {
                DetailUiState.Berhasil(laporan)
            }
        }
    }
}
