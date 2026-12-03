package com.itera.pam.p4.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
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

data class LaporanTersimpan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String
)

object PenyimpananLaporan {
    private val _daftarLaporan = MutableStateFlow<List<LaporanTersimpan>>(emptyList())
    val daftarLaporan: StateFlow<List<LaporanTersimpan>> = _daftarLaporan.asStateFlow()

    fun simpan(form: FormLaporanUiState) {
        _daftarLaporan.update { daftar ->
            val laporan = LaporanTersimpan(
                id = (daftar.maxOfOrNull { it.id } ?: 0) + 1,
                judul = form.judul.trim(),
                lokasi = form.lokasi.trim(),
                deskripsi = form.deskripsi.trim()
            )
            daftar + laporan
        }
    }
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

    fun kirimLaporan(): Boolean {
        val form = _uiState.value
        if (!form.bisaKirim) return false

        PenyimpananLaporan.simpan(form)
        _uiState.value = FormLaporanUiState()
        return true
    }
}

@Composable
fun FormLaporanScreen(
    viewModel: FormLaporanViewModel = viewModel { FormLaporanViewModel() },
    onTerkirim: () -> Unit = {}
) {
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
        Button(
            onClick = { if (viewModel.kirimLaporan()) onTerkirim() },
            enabled = uiState.bisaKirim
        ) {
            Text("Kirim laporan")
        }
    }
}

@Composable
fun DaftarLaporanScreen(onTambah: () -> Unit) {
    val daftar by PenyimpananLaporan.daftarLaporan.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Row {
            Text("Daftar laporan")
            Button(onClick = onTambah) {
                Text("Tambah")
            }
        }
        LazyColumn(modifier = Modifier.heightIn(max = 400.dp)) {
            items(daftar, key = { it.id }) { laporan ->
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    Text(laporan.judul)
                    Text(laporan.lokasi)
                    Text(laporan.deskripsi)
                }
            }
        }
        SimulasiMutableStateFlow()
    }
}

@Composable
fun SimulasiMutableStateFlow() {
    val state = remember { MutableStateFlow(0) }
    val nilai by state.collectAsState()

    LaunchedEffect(Unit) {
        state.value = 1
        delay(100)
        state.value = 2
        delay(100)
        state.value = 2
        delay(100)
        state.value = 3
    }

    Text("Nilai state: $nilai")
}

@Composable
fun AppNavigasiSederhana() {
    var tampilForm by remember { mutableStateOf(false) }

    if (tampilForm) {
        Column {
            Button(onClick = { tampilForm = false }) {
                Text("Kembali ke daftar")
            }
            FormLaporanScreen(onTerkirim = { tampilForm = false })
        }
    } else {
        DaftarLaporanScreen(onTambah = { tampilForm = true })
    }
}
