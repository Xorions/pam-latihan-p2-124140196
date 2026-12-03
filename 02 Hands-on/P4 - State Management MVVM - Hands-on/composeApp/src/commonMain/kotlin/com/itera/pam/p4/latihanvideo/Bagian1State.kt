package com.itera.pam.p4.latihanvideo

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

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

