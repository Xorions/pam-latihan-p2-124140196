package com.itera.pam.p4.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun KolomTeks(label: String, nilai: String, onUbah: (String) -> Unit) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onUbah,
        label = { Text(label) }
    )
}

@Composable
fun FormLaporanHoisted(
    judul: String,
    lokasi: String,
    deskripsi: String,
    onJudulUbah: (String) -> Unit,
    onLokasiUbah: (String) -> Unit,
    onDeskripsiUbah: (String) -> Unit,
    onKosongkan: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Form laporan")
        KolomTeks("Judul", judul, onJudulUbah)
        KolomTeks("Lokasi", lokasi, onLokasiUbah)
        KolomTeks("Deskripsi", deskripsi, onDeskripsiUbah)
        Button(onClick = onKosongkan) {
            Text("Kosongkan")
        }
    }
}

@Composable
fun LayarFormLaporan() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    FormLaporanHoisted(
        judul = judul,
        lokasi = lokasi,
        deskripsi = deskripsi,
        onJudulUbah = { judul = it },
        onLokasiUbah = { lokasi = it },
        onDeskripsiUbah = { deskripsi = it },
        onKosongkan = {
            judul = ""
            lokasi = ""
            deskripsi = ""
        }
    )
}
