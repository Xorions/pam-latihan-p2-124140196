package com.itera.pam.p4.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = ""
) {
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3
}

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(judul: String) {
        _uiState.update { it.copy(judul = judul) }
    }

    fun ubahLokasi(lokasi: String) {
        _uiState.update { it.copy(lokasi = lokasi) }
    }

    fun ubahDeskripsi(deskripsi: String) {
        _uiState.update { it.copy(deskripsi = deskripsi) }
    }
}

@Composable
fun FormLaporanScreen(viewModel: FormLaporanViewModel = viewModel { FormLaporanViewModel() }) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Form laporan")
        OutlinedTextField(
            value = uiState.judul,
            onValueChange = viewModel::ubahJudul,
            label = { Text("Judul") }
        )
        if (uiState.judul.isNotEmpty() && !uiState.bisaKirim) {
            Text("Judul harus memiliki minimal 3 karakter")
        }
        OutlinedTextField(
            value = uiState.lokasi,
            onValueChange = viewModel::ubahLokasi,
            label = { Text("Lokasi") }
        )
        OutlinedTextField(
            value = uiState.deskripsi,
            onValueChange = viewModel::ubahDeskripsi,
            label = { Text("Deskripsi") }
        )
    }
}
