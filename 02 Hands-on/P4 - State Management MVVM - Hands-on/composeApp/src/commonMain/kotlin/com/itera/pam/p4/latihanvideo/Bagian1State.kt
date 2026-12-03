package com.itera.pam.p4.latihanvideo

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun FormLaporanVariabelBiasa() {
    var judul = ""

    OutlinedTextField(
        value = judul,
        onValueChange = {
            println(it)
            judul = it
        },
        label = { Text("Judul laporan") }
    )
}

@Composable
fun FormLaporanRemember() {
    var judul by remember { mutableStateOf("") }

    OutlinedTextField(
        value = judul,
        onValueChange = { judul = it },
        label = { Text("Judul laporan") }
    )
}

@Composable
fun FormLaporanTanpaRemember() {
    var judul by mutableStateOf("")

    OutlinedTextField(
        value = judul,
        onValueChange = { judul = it },
        label = { Text("Judul laporan") }
    )
}
